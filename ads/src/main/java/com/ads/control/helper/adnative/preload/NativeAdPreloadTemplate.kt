package com.ads.control.helper.adnative.preload

import android.app.Activity
import androidx.annotation.MainThread
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import com.ads.control.ads.AzAdCallback
import com.ads.control.ads.wrapper.ApAdError
import com.ads.control.ads.wrapper.ApNativeAd
import com.ads.control.helper.adnative.callback.NativeAdCallback
import com.ads.control.util.AppLogger
import java.util.concurrent.atomic.AtomicBoolean
import java.util.concurrent.atomic.AtomicInteger
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.firstOrNull
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.update

abstract class NativeAdPreloadTemplate {

    private val tag: String = "NativeAdPreload"

    private val nativeAdCallback = NativeAdCallback()

    private val adPreloadState: MutableStateFlow<NativePreloadState> =
        MutableStateFlow(NativePreloadState.None)

    private val adPreloadLiveData = MutableLiveData<NativePreloadState>(NativePreloadState.None)

    private val queueNativeAd = ArrayDeque<ApNativeAd>()

    protected val inProgress = AtomicBoolean(false)

    protected val coroutineScope: CoroutineScope = CoroutineScope(Dispatchers.Main)

    private val counter = AtomicInteger(0)

    protected var action: (NativePreloadState) -> Unit = {}

    protected val totalBuffer = AtomicInteger(0)

    protected open var priorityOrder: List<String>? = null

    protected abstract fun requestAd(activity: Activity, buffer: Int)

    protected open fun getTAG(): String = tag

    @MainThread
    protected fun debugPrintQueue(label: String = "") {
        if (queueNativeAd.isEmpty()) {
            AppLogger.d(getTAG(), messageLog("[$label] Queue: (empty)"))
            return
        }
        val items = queueNativeAd.mapIndexed { idx, ad ->
            val id = AdUnitTagger.idOf(ad) ?: "?"
            val hex = Integer.toString(System.identityHashCode(ad), 16)
            "$idx:$id#$hex"
        }.joinToString(" → ")
        AppLogger.d(getTAG(), messageLog("[$label] Queue(size=${queueNativeAd.size}): $items"))
    }

    @MainThread
    protected fun debugPrintQueueCounts(label: String = "") {
        val counts = queueNativeAd
            .map { AdUnitTagger.idOf(it) ?: "?" }
            .groupingBy { it }
            .eachCount()
            .toList()
            .sortedBy { (id, _) ->
                val order = priorityOrder ?: emptyList()
                val idx = order.indexOf(id)
                if (idx >= 0) idx else Int.MAX_VALUE
            }
            .joinToString(", ") { (id, c) -> "$id:$c" }
        AppLogger.d(
            getTAG(),
            messageLog("[$label] QueueCounts: {$counts} (total=${queueNativeAd.size})")
        )
    }

    fun pollAdNative(): ApNativeAd? {
        val it = queueNativeAd.removeFirstOrNull()
        logD("POLL => $it")
        logSizeQueue()
        return it
    }

    fun getAdNative(): ApNativeAd? {
        val it = queueNativeAd.firstOrNull()
        logD("GET => $it")
        logSizeQueue()
        return it
    }

    suspend fun pollOrAwaitAdNative(): ApNativeAd? {
        return if (queueNativeAd.isEmpty()) {
            if (isInProgress()) {
                val state = adPreloadState.firstOrNull { it is NativePreloadState.Complete }
                AppLogger.i(getTAG(), "isInProgress pollOrAwaitAdNative: $state")
                pollAdNative()
            } else {
                null
            }
        } else {
            pollAdNative()
        }
    }

    suspend fun getOrAwaitAdNative(): ApNativeAd? {
        return if (queueNativeAd.isEmpty()) {
            if (isInProgress()) {
                adPreloadState
                    .map { state ->
                        when (state) {
                            is NativePreloadState.Consume -> state.apNativeAd
                            else -> getAdNative()
                        }
                    }
                    .firstOrNull()
            } else {
                null
            }
        } else {
            getAdNative()
        }
    }

    fun isInProgress(): Boolean = inProgress.get()

    fun isPreloadAvailable(): Boolean = isInProgress() || queueNativeAd.isNotEmpty()

    fun getNativeAdBuffer(): List<ApNativeAd> = queueNativeAd.toList()

    fun registerAdCallback(adCallback: AzAdCallback) {
        nativeAdCallback.registerAdListener(adCallback)
    }

    fun unregisterAdCallback(adCallback: AzAdCallback) {
        nativeAdCallback.unregisterAdListener(adCallback)
    }

    fun getNativeAdCallback(): NativeAdCallback = nativeAdCallback

    protected fun getDefaultNativeCallback(): AzAdCallback = object : AzAdCallback() {
        override fun onNativeAdLoaded(nativeAd: ApNativeAd) {
            super.onNativeAdLoaded(nativeAd)
            if (counter.get() <= totalBuffer.get()) {
                queueNativeAd.addLast(nativeAd)
                priorityOrder?.let { resortQueueByPriority(it) }
                logSizeQueue()
                action(NativePreloadState.Consume(nativeAd))
                if (counter.incrementAndGet() == totalBuffer.get()) {
                    action(NativePreloadState.Complete)
                    inProgress.set(false)
                }
            }
        }

        override fun onAdFailedToLoad(adError: ApAdError?) {
            super.onAdFailedToLoad(adError)
            if (counter.get() <= totalBuffer.get() &&
                counter.incrementAndGet() == totalBuffer.get()
            ) {
                action(NativePreloadState.Complete)
                inProgress.set(false)
            }
        }
    }

    private fun resortQueueByPriority(list: List<String>) {
        if (queueNativeAd.isEmpty()) {
            return
        }
        val snapshot = queueNativeAd.toList()
        val originalIndex = snapshot.withIndex().associate { it.value to it.index }
        val priorityIndex = list.withIndex().associate { it.value to it.index }

        fun rank(ad: ApNativeAd): Int {
            val id = AdUnitTagger.idOf(ad) ?: return Int.MAX_VALUE
            return priorityIndex[id] ?: Int.MAX_VALUE
        }

        val sorted = snapshot.sortedWith(
            compareBy<ApNativeAd> { rank(it) }
                .thenBy { originalIndex[it] ?: Int.MAX_VALUE }
        )
        queueNativeAd.clear()
        queueNativeAd.addAll(sorted)
    }

    fun execute(activity: Activity, buffer: Int) {
        action = { state ->
            AppLogger.d("${getTAG()}_STATE", "state execute =>> $state")
            adPreloadLiveData.postValue(state)
            adPreloadState.update { state }
        }
        requestAd(activity, buffer)
    }

    fun getAdPreloadState(): StateFlow<NativePreloadState> = adPreloadState.asStateFlow()

    fun getAdPreloadLiveData(): LiveData<NativePreloadState> = adPreloadLiveData

    fun release() {
        queueNativeAd.clear()
        adPreloadState.update { NativePreloadState.None }
        adPreloadLiveData.postValue(NativePreloadState.None)
    }

    protected fun logD(message: String) {
        AppLogger.d("${getTAG()}_INFO", messageLog(message))
    }

    private fun logSizeQueue() {
        logD("size of queue: ${queueNativeAd.size}")
        debugPrintQueue("after-resort")
        debugPrintQueueCounts("after-resort")
    }

    protected open fun messageLog(message: String): String = "[INFO] $message"
}
