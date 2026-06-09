package com.ads.control.helper.adnative.preload

import android.app.Activity
import android.content.Context
import android.net.ConnectivityManager
import androidx.annotation.LayoutRes
import com.ads.control.admob.AdsConsentManager
import com.ads.control.ads.AzAdCallback
import com.ads.control.ads.wrapper.ApNativeAd
import com.ads.control.billing.AppPurchase
import com.ads.control.helper.adnative.callback.NativeAdCallback
import com.ads.control.util.AppLogger
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class NativeAdPreload private constructor() {

    interface IKeyPreload {
        val layoutId: Int
    }

    data class KeyPreload(
        val adId: String,
        override val layoutId: Int
    ) : IKeyPreload

    data class KeyPreloadList(
        val listId: List<String>,
        override val layoutId: Int
    ) : IKeyPreload

    private val executors = HashMap<IKeyPreload, NativeAdPreloadTemplate>()

    fun preload(activity: Activity, adId: String, @LayoutRes layoutId: Int, buffer: Int) {
        if (!canRequestLoad(activity)) {
            AppLogger.d("NativeAdPreload", "Do not preload because canRequestLoad = false")
            return
        }
        val keyPreload = KeyPreload(adId, layoutId)
        val executor = executors[keyPreload]
            ?: NativeAdPreloadExecutor(SingleNativeAdPreloadParam(adId, layoutId))
        executePreload(keyPreload, executor, activity, buffer)
    }

    fun preload(activity: Activity, listId: List<String>, @LayoutRes layoutId: Int, buffer: Int) {
        if (!canRequestLoad(activity)) {
            AppLogger.d("NativeAdPreload", "Do not preload because canRequestLoad = false")
            return
        }
        val keyPreloadList = KeyPreloadList(listId, layoutId)
        val executor = executors[keyPreloadList]
            ?: NativeAdPreloadListExecutor(NativeAdPreloadParamList(listId, layoutId))
        executePreload(keyPreloadList, executor, activity, buffer)
    }

    fun preload(
        activity: Activity,
        listId: List<String>,
        listTimeout: List<Long>,
        @LayoutRes layoutId: Int,
        buffer: Int
    ) {
        if (!canRequestLoad(activity)) {
            AppLogger.d("NativeAdPreload", "Do not preload because canRequestLoad = false")
            return
        }
        val keyPreloadList = KeyPreloadList(listId, layoutId)
        val executor = executors[keyPreloadList]
            ?: NativeAdPreloadListTimeOutExecutor(
                NativeAdPreloadParamListTimeOut(listId, listTimeout, layoutId)
            )
        executePreload(keyPreloadList, executor, activity, buffer)
    }

    private fun executePreload(
        keyPreload: IKeyPreload,
        executor: NativeAdPreloadTemplate,
        activity: Activity,
        buffer: Int
    ) {
        executors[keyPreload] = executor
        executor.execute(activity, buffer)
    }

    fun canRequestLoad(context: Context): Boolean {
        return !AppPurchase.getInstance().isPurchased() &&
            AdsConsentManager.getConsentResult(context) &&
            isOnline(context)
    }

    fun preload(activity: Activity, adId: String, @LayoutRes layoutId: Int) {
        preload(activity, adId, layoutId, 1)
    }

    fun preload(activity: Activity, listId: List<String>, @LayoutRes layoutId: Int) {
        preload(activity, listId, layoutId, 1)
    }

    fun getAdPreloadState(adId: String, @LayoutRes layoutId: Int): StateFlow<NativePreloadState> {
        return executors[KeyPreload(adId, layoutId)]?.getAdPreloadState()
            ?: MutableStateFlow(NativePreloadState.None)
    }

    fun getAdPreloadState(
        listId: List<String>,
        @LayoutRes layoutId: Int
    ): StateFlow<NativePreloadState> {
        return executors[KeyPreloadList(listId, layoutId)]?.getAdPreloadState()
            ?: MutableStateFlow(NativePreloadState.None)
    }

    fun pollAdNative(adId: String, @LayoutRes layoutId: Int): ApNativeAd? {
        return executors[KeyPreload(adId, layoutId)]?.pollAdNative()
    }

    fun pollAdNative(listId: List<String>, @LayoutRes layoutId: Int): ApNativeAd? {
        return executors[KeyPreloadList(listId, layoutId)]?.pollAdNative()
    }

    suspend fun pollOrAwaitAdNative(adId: String, @LayoutRes layoutId: Int): ApNativeAd? {
        return executors[KeyPreload(adId, layoutId)]?.pollOrAwaitAdNative()
    }

    suspend fun pollOrAwaitAdNativeList(listId: List<String>, @LayoutRes layoutId: Int): ApNativeAd? {
        return executors[KeyPreloadList(listId, layoutId)]?.pollOrAwaitAdNative()
    }

    fun getAdNative(adId: String, @LayoutRes layoutId: Int): ApNativeAd? {
        return executors[KeyPreload(adId, layoutId)]?.getAdNative()
    }

    fun getAdNative(listId: List<String>, @LayoutRes layoutId: Int): ApNativeAd? {
        return executors[KeyPreloadList(listId, layoutId)]?.getAdNative()
    }

    suspend fun getOrAwaitAdNative(adId: String, @LayoutRes layoutId: Int): ApNativeAd? {
        return executors[KeyPreload(adId, layoutId)]?.getOrAwaitAdNative()
    }

    suspend fun getOrAwaitAdNative(listId: List<String>, @LayoutRes layoutId: Int): ApNativeAd? {
        return executors[KeyPreloadList(listId, layoutId)]?.getOrAwaitAdNative()
    }

    fun isPreloadAvailable(adId: String, @LayoutRes layoutId: Int): Boolean {
        return executors[KeyPreload(adId, layoutId)]?.isPreloadAvailable() == true
    }

    fun isPreloadAvailable(listId: List<String>, @LayoutRes layoutId: Int): Boolean {
        return executors[KeyPreloadList(listId, layoutId)]?.isPreloadAvailable() == true
    }

    fun isPreloadInProcess(adId: String, @LayoutRes layoutId: Int): Boolean {
        return executors[KeyPreload(adId, layoutId)]?.isInProgress() == true
    }

    fun isPreloadInProcess(listId: List<String>, @LayoutRes layoutId: Int): Boolean {
        return executors[KeyPreloadList(listId, layoutId)]?.isInProgress() == true
    }

    fun getNativeAdBuffer(adId: String, @LayoutRes layoutId: Int): List<ApNativeAd> {
        return executors[KeyPreload(adId, layoutId)]?.getNativeAdBuffer() ?: emptyList()
    }

    fun getNativeAdBuffer(listId: List<String>, @LayoutRes layoutId: Int): List<ApNativeAd> {
        return executors[KeyPreloadList(listId, layoutId)]?.getNativeAdBuffer() ?: emptyList()
    }

    fun registerAdCallback(adId: String, @LayoutRes layoutId: Int, adCallback: AzAdCallback) {
        executors[KeyPreload(adId, layoutId)]?.registerAdCallback(adCallback)
    }

    fun registerAdCallBack(listId: List<String>, @LayoutRes layoutId: Int, adCallback: AzAdCallback) {
        executors[KeyPreloadList(listId, layoutId)]?.registerAdCallback(adCallback)
    }

    fun unRegisterAdCallback(adId: String, @LayoutRes layoutId: Int, adCallback: AzAdCallback) {
        executors[KeyPreload(adId, layoutId)]?.unregisterAdCallback(adCallback)
    }

    fun unRegisterAdCallback(listId: List<String>, @LayoutRes layoutId: Int, adCallback: AzAdCallback) {
        executors[KeyPreloadList(listId, layoutId)]?.unregisterAdCallback(adCallback)
    }

    internal fun getNativeAdCallback(adId: String, @LayoutRes layoutId: Int): NativeAdCallback? {
        return executors[KeyPreload(adId, layoutId)]?.getNativeAdCallback()
    }

    internal fun getNativeAdCallback(listId: List<String>, @LayoutRes layoutId: Int): NativeAdCallback? {
        return executors[KeyPreloadList(listId, layoutId)]?.getNativeAdCallback()
    }

    private fun isOnline(context: Context): Boolean {
        val netInfo = runCatching {
            (context.getSystemService(Context.CONNECTIVITY_SERVICE) as ConnectivityManager)
                .activeNetworkInfo
        }.getOrNull()
        return netInfo != null && netInfo.isConnected
    }

    companion object {
        @Volatile
        private var _instance: NativeAdPreload? = null

        @JvmStatic
        @Synchronized
        fun getInstance(): NativeAdPreload {
            return _instance ?: NativeAdPreload().also { _instance = it }
        }
    }
}
