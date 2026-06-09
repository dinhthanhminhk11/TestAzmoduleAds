package com.ads.control.helper.adnative

import android.app.Activity
import android.view.View
import android.widget.FrameLayout
import android.widget.Toast
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleOwner
import androidx.lifecycle.lifecycleScope
import com.ads.control.ads.AzAdCallback
import com.ads.control.ads.AzAds
import com.ads.control.ads.wrapper.ApAdError
import com.ads.control.ads.wrapper.ApNativeAd
import com.ads.control.helper.AdOptionVisibility
import com.ads.control.helper.AdsHelper
import com.ads.control.helper.adnative.callback.NativeAdCallback
import com.ads.control.helper.adnative.params.AdNativeState
import com.ads.control.helper.adnative.params.NativeAdParam
import com.ads.control.helper.adnative.preload.NativeAdPreload
import com.ads.control.helper.adnative.preload.NativeAdPreloadClientOption
import com.ads.control.util.AppLogger
import com.facebook.shimmer.ShimmerFrameLayout
import java.util.concurrent.atomic.AtomicInteger
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class NativeAdHelper(
    private val activity: Activity,
    private val lifecycleOwner: LifecycleOwner,
    private val config: NativeAdConfig
) : AdsHelper<NativeAdConfig, NativeAdParam>(activity, lifecycleOwner, config) {

    private val nativeAdCallback = NativeAdCallback()

    private val preload: NativeAdPreload = NativeAdPreload.getInstance()

    private val adNativeState: MutableStateFlow<AdNativeState> =
        MutableStateFlow(if (canRequestAds()) AdNativeState.None else AdNativeState.Fail)

    private val resumeCount = AtomicInteger(0)

    private var shimmerLayoutView: ShimmerFrameLayout? = null

    private var nativeContentView: FrameLayout? = null

    private val lifecycleNativeCallback: AzAdCallback = nativeAdCallback.invokeListenerAdCallback()

    private var onCustomShowView: ((ApNativeAd) -> Unit)? = null

    var adVisibility: AdOptionVisibility = AdOptionVisibility.GONE

    var nativeAd: ApNativeAd? = null
        private set

    var isEnablePreload: Boolean = false
        private set

    var preloadClientOption: NativeAdPreloadClientOption = NativeAdPreloadClientOption()
        private set

    var isEnableListNative: Boolean = false
        private set

    init {
        lifecycleEventState
            .onEach { event ->
                when (event) {
                    Lifecycle.Event.ON_START -> {
                        if (isEnableListNative) {
                            preload.getNativeAdCallback(config.listId, config.layoutId)
                                ?.registerAdListener(lifecycleNativeCallback)
                        } else {
                            preload.getNativeAdCallback(config.idAds, config.layoutId)
                                ?.registerAdListener(lifecycleNativeCallback)
                        }
                    }

                    Lifecycle.Event.ON_STOP -> {
                        if (isEnableListNative) {
                            preload.getNativeAdCallback(config.listId, config.layoutId)
                                ?.unregisterAdListener(lifecycleNativeCallback)
                        } else {
                            preload.getNativeAdCallback(config.idAds, config.layoutId)
                                ?.unregisterAdListener(lifecycleNativeCallback)
                        }
                    }

                    else -> {}
                }
                if (event == Lifecycle.Event.ON_CREATE && !canRequestAds()) {
                    nativeContentView?.checkAdVisibility(false)
                    shimmerLayoutView?.checkAdVisibility(false)
                }
                if (event == Lifecycle.Event.ON_RESUME && !canShowAds() && isActiveState()) {
                    cancel()
                }
            }
            .launchIn(lifecycleOwner.lifecycleScope)

        lifecycleEventState
            .debounce(300L)
            .onEach { event ->
                if (event == Lifecycle.Event.ON_RESUME) {
                    resumeCount.incrementAndGet()
                    logZ("Resume repeat ${resumeCount.get()} times")
                }
                if (event == Lifecycle.Event.ON_RESUME &&
                    resumeCount.get() > 1 &&
                    nativeAd != null &&
                    canRequestAds() &&
                    canReloadAd() &&
                    isActiveState()
                ) {
                    requestAds(NativeAdParam.Request.ResumeRequest)
                }
            }
            .launchIn(lifecycleOwner.lifecycleScope)

        adNativeState
            .onEach { logZ("adNativeState(${it.javaClass.simpleName})") }
            .launchIn(lifecycleOwner.lifecycleScope)

        adNativeState
            .onEach { handleShowAds(it) }
            .launchIn(lifecycleOwner.lifecycleScope)
    }

    fun setShimmerLayoutView(shimmerLayoutView: ShimmerFrameLayout): NativeAdHelper = apply {
        runCatching {
            this.shimmerLayoutView = shimmerLayoutView
            val currentState = lifecycleOwner.lifecycle.currentState
            if (currentState >= Lifecycle.State.CREATED &&
                currentState <= Lifecycle.State.RESUMED &&
                !canRequestAds()
            ) {
                shimmerLayoutView.checkAdVisibility(false)
            }
        }
    }

    fun setNativeContentView(nativeContentView: FrameLayout): NativeAdHelper = apply {
        runCatching {
            this.nativeContentView = nativeContentView
            val currentState = lifecycleOwner.lifecycle.currentState
            if (currentState >= Lifecycle.State.CREATED &&
                currentState <= Lifecycle.State.RESUMED &&
                !canRequestAds()
            ) {
                nativeContentView.checkAdVisibility(false)
            }
        }
    }

    fun setEnablePreload(isEnable: Boolean): NativeAdHelper = apply {
        this.isEnablePreload = isEnable
    }

    fun setEnableListNative(isEnable: Boolean): NativeAdHelper = apply {
        this.isEnableListNative = isEnable
    }

    fun setPreloadAdOption(option: NativeAdPreloadClientOption): NativeAdHelper = apply {
        this.preloadClientOption = option
    }

    fun setCustomContentView(onCustom: (ApNativeAd) -> Unit) {
        this.onCustomShowView = onCustom
    }

    private fun handleShowAds(adsParam: AdNativeState) {
        nativeContentView?.checkAdVisibility(adsParam !is AdNativeState.Cancel && canShowAds())
        shimmerLayoutView?.checkAdVisibility(adsParam is AdNativeState.Loading && nativeAd == null)
        if (adsParam is AdNativeState.Loaded) {
            val content = nativeContentView
            val shimmer = shimmerLayoutView
            if (content != null && shimmer != null) {
                val custom = onCustomShowView
                if (custom != null) {
                    custom(adsParam.adNative)
                } else {
                    AzAds.getInstance().populateNativeAdView(activity, adsParam.adNative, content, shimmer)
                }
                if (AzAds.getInstance().isShowMessageTester()) {
                    activity.runOnUiThread {
                        Toast.makeText(activity, "Show native : ${config.idAds}", Toast.LENGTH_LONG)
                            .show()
                    }
                }
            }
            ensureEnablePreload { option ->
                if (option.preloadAfterShow) {
                    if (isEnableListNative) {
                        if (preload.getNativeAdBuffer(config.listId, config.layoutId).isEmpty()) {
                            preload.preload(activity, config.listId, config.layoutId, option.preloadBuffer)
                        }
                    } else if (preload.getNativeAdBuffer(config.idAds, config.layoutId).isEmpty()) {
                        preload.preload(activity, config.idAds, config.layoutId, option.preloadBuffer)
                    }
                }
            }
        }
    }

    private fun ensureEnablePreload(block: (NativeAdPreloadClientOption) -> Unit) {
        if (isEnablePreload) {
            block(preloadClientOption)
        }
    }

    @Deprecated("Using cancel()")
    fun resetState() {
        logZ("resetState()")
        cancel()
    }

    fun getAdNativeState(): StateFlow<AdNativeState> = adNativeState.asStateFlow()

    fun getNativeAdConfig(): NativeAdConfig = config

    private fun createNativeAds(activity: Activity) {
        if (canRequestAds()) {
            adNativeState.update { AdNativeState.Loading }
            lifecycleOwner.lifecycleScope.launch {
                if (isEnableListNative) {
                    if (config.listTimeout.isNotEmpty()) {
                        AzAds.getInstance().loadNativeListTimeOut(
                            activity,
                            config.listId,
                            config.listTimeout,
                            config.layoutId,
                            nativeAdCallback.invokeListenerAdCallback(getDefaultCallback())
                        )
                        logZ("createNativeAds List Timeout")
                    } else {
                        AzAds.getInstance().loadNativeList(
                            activity,
                            config.listId,
                            config.layoutId,
                            nativeAdCallback.invokeListenerAdCallback(getDefaultCallback())
                        )
                        logZ("createNativeAds List")
                    }
                } else {
                    AzAds.getInstance().loadNativeAdResultCallback(
                        activity,
                        config.idAds,
                        config.layoutId,
                        nativeAdCallback.invokeListenerAdCallback(getDefaultCallback())
                    )
                    logZ("createNativeAds")
                }
            }
        }
    }

    private fun createOrGetAdPreload(activity: Activity) {
        if (!canRequestAds()) {
            return
        }
        if (!isEnablePreload) {
            createNativeAds(activity)
            return
        }
        if (isEnableListNative) {
            if (preload.isPreloadAvailable(config.listId, config.layoutId)) {
                preload.getNativeAdCallback(config.listId, config.layoutId)?.let { cb ->
                    cb.unregisterAdListener(lifecycleNativeCallback)
                    cb.registerAdListener(lifecycleNativeCallback)
                }
                lifecycleOwner.lifecycleScope.launch {
                    val nativeAd = preload.pollOrAwaitAdNativeList(config.listId, config.layoutId)
                    if (nativeAd == null) {
                        createNativeAds(activity)
                    } else {
                        logZ("pollOrAwaitAdNativeList")
                        if (preload.getNativeAdBuffer(config.listId, config.layoutId).isEmpty()) {
                            adNativeState.update { AdNativeState.Loading }
                        }
                        setAndUpdateNativeLoaded(nativeAd)
                    }
                }
            } else {
                createNativeAds(activity)
            }
        } else {
            if (preload.isPreloadAvailable(config.idAds, config.layoutId)) {
                preload.getNativeAdCallback(config.idAds, config.layoutId)?.let { cb ->
                    cb.unregisterAdListener(lifecycleNativeCallback)
                    cb.registerAdListener(lifecycleNativeCallback)
                }
                lifecycleOwner.lifecycleScope.launch {
                    val nativeAd = preload.pollOrAwaitAdNative(config.idAds, config.layoutId)
                    if (nativeAd == null) {
                        createNativeAds(activity)
                    } else {
                        logZ("pollOrAwaitAdNative")
                        if (preload.getNativeAdBuffer(config.idAds, config.layoutId).isEmpty()) {
                            adNativeState.update { AdNativeState.Loading }
                        }
                        setAndUpdateNativeLoaded(nativeAd)
                    }
                }
            } else {
                createNativeAds(activity)
            }
        }
    }

    private fun setAndUpdateNativeLoaded(nativeAd: ApNativeAd) {
        nativeAd.setLayoutCustomNative(config.getLayoutIdByMediationNativeAd(nativeAd.getAdmobNativeAd()))
        this.nativeAd = nativeAd
        lifecycleOwner.lifecycleScope.launch {
            adNativeState.emit(AdNativeState.Loaded(nativeAd))
        }
    }

    private fun getDefaultCallback(): AzAdCallback = object : AzAdCallback() {
        override fun onNativeAdLoaded(nativeAd: ApNativeAd) {
            super.onNativeAdLoaded(nativeAd)
            if (isActiveState()) {
                setAndUpdateNativeLoaded(nativeAd)
                logZ("onNativeAdLoaded")
            } else {
                logInterruptExecute("onNativeAdLoaded")
            }
        }

        override fun onAdFailedToLoad(adError: ApAdError?) {
            super.onAdFailedToLoad(adError)
            if (AzAds.getInstance().isShowMessageTester()) {
                activity.runOnUiThread {
                    Toast.makeText(activity, "Load native fail : ${config.idAds}", Toast.LENGTH_LONG)
                        .show()
                }
            }
            AppLogger.v(TAG, "onAdFailedToLoad : ${config.idAds}")
            if (isActiveState()) {
                if (nativeAd == null) {
                    lifecycleOwner.lifecycleScope.launch {
                        adNativeState.emit(AdNativeState.Fail)
                    }
                }
                logZ("onAdFailedToLoad")
            } else {
                logInterruptExecute("onAdFailedToLoad")
            }
        }

        override fun onAdImpression() {
            super.onAdImpression()
            AppLogger.v(TAG, "onAdImpression : ${config.idAds}")
        }
    }

    override fun requestAds(param: NativeAdParam) {
        lifecycleOwner.lifecycleScope.launch {
            if (canRequestAds()) {
                logZ("requestAds($param)")
                when (param) {
                    is NativeAdParam.Request -> {
                        flagActive.compareAndSet(false, true)
                        when (param) {
                            is NativeAdParam.Request.CreateRequest -> createOrGetAdPreload(activity)
                            is NativeAdParam.Request.ResumeRequest -> {
                                if (!isEnablePreload || !preloadClientOption.preloadOnResume) {
                                    createNativeAds(activity)
                                } else {
                                    createOrGetAdPreload(activity)
                                }
                            }
                        }
                    }

                    is NativeAdParam.Ready -> {
                        flagActive.compareAndSet(false, true)
                        adNativeState.update { AdNativeState.Loading }
                        setAndUpdateNativeLoaded(param.nativeAd)
                    }
                }
            } else if (!isOnline() && nativeAd == null) {
                cancel()
            }
        }
    }

    override fun cancel() {
        logZ("cancel() called")
        flagActive.compareAndSet(true, false)
        lifecycleOwner.lifecycleScope.launch {
            adNativeState.emit(AdNativeState.Cancel)
        }
    }

    fun registerAdListener(adCallback: AzAdCallback) {
        nativeAdCallback.registerAdListener(adCallback)
    }

    fun unregisterAdListener(adCallback: AzAdCallback) {
        nativeAdCallback.unregisterAdListener(adCallback)
    }

    fun unregisterAllAdListener() {
        nativeAdCallback.unregisterAllAdListener()
    }

    private fun View.checkAdVisibility(isVisible: Boolean) {
        visibility = if (isVisible) {
            View.VISIBLE
        } else {
            when (adVisibility) {
                AdOptionVisibility.GONE -> View.GONE
                AdOptionVisibility.INVISIBLE -> View.INVISIBLE
            }
        }
    }

    companion object {
        const val TAG = "NativeAdHelper"
    }
}
