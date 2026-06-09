package com.ads.control.helper.banner

import android.app.Activity
import android.graphics.Color
import android.view.View
import android.view.ViewGroup
import android.widget.FrameLayout
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleOwner
import androidx.lifecycle.lifecycleScope
import com.ads.control.R
import com.ads.control.ads.AzAds
import com.ads.control.funtion.AdCallback
import com.ads.control.helper.AdsHelper
import com.ads.control.helper.banner.params.AdBannerState
import com.ads.control.helper.banner.params.BannerAdParam
import com.facebook.shimmer.ShimmerFrameLayout
import com.google.android.gms.ads.AdError
import com.google.android.gms.ads.AdView
import com.google.android.gms.ads.LoadAdError
import com.google.android.gms.ads.interstitial.InterstitialAd
import com.google.android.gms.ads.nativead.NativeAd
import com.google.android.gms.ads.rewarded.RewardedAd
import com.google.android.gms.ads.rewardedinterstitial.RewardedInterstitialAd
import java.util.concurrent.CopyOnWriteArrayList
import java.util.concurrent.atomic.AtomicInteger
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

open class BannerAdHelper(
    private val activity: Activity,
    private val lifecycleOwner: LifecycleOwner,
    private val config: BannerAdConfig
) : AdsHelper<BannerAdConfig, BannerAdParam>(activity, lifecycleOwner, config) {

    protected val adBannerState: MutableStateFlow<AdBannerState> =
        MutableStateFlow(if (canRequestAds()) AdBannerState.None else AdBannerState.Fail)

    protected var timeShowAdImpression: Long = 0L

    private val listAdCallback = CopyOnWriteArrayList<AdCallback>()

    private val resumeCount = AtomicInteger(0)

    private var shimmerLayoutView: ShimmerFrameLayout? = null

    private var bannerContentView: FrameLayout? = null

    var bannerAdView: AdView? = null

    var isEnableListBanner: Boolean = false
        private set

    init {
        registerAdListener(getDefaultCallback())

        lifecycleEventState
            .onEach { event ->
                if (event == Lifecycle.Event.ON_CREATE && !canRequestAds()) {
                    bannerContentView?.visibility = View.GONE
                    shimmerLayoutView?.visibility = View.GONE
                }
                if (event == Lifecycle.Event.ON_RESUME && !canShowAds() && isActiveState()) {
                    cancel()
                }
                if (event == Lifecycle.Event.ON_STOP) {
                    runCatching {
                        bannerAdView?.let { adView ->
                            (adView.parent as? ViewGroup)?.removeView(adView)
                        }
                    }
                }
                if (event == Lifecycle.Event.ON_START) {
                    val content = bannerContentView
                    val adView = bannerAdView
                    if (canShowAds() && content != null && adView != null) {
                        showAd(content, adView)
                    }
                }
            }
            .launchIn(lifecycleOwner.lifecycleScope)

        lifecycleEventState
            .debounce(300L)
            .onEach { event ->
                if (event == Lifecycle.Event.ON_RESUME) {
                    resumeCount.incrementAndGet()
                    logZ("Resume repeat ${resumeCount.get()} times")
                    if (!isActiveState()) {
                        logInterruptExecute("Request when resume")
                    }
                }
                if (event == Lifecycle.Event.ON_RESUME &&
                    resumeCount.get() > 1 &&
                    bannerAdView != null &&
                    canRequestAds() &&
                    canReloadAd() &&
                    isActiveState()
                ) {
                    logZ("requestAds on resume")
                    requestAds(BannerAdParam.Request)
                }
            }
            .launchIn(lifecycleOwner.lifecycleScope)

        adBannerState
            .onEach { logZ("adBannerState(${it.javaClass.simpleName})") }
            .launchIn(lifecycleOwner.lifecycleScope)

        adBannerState
            .onEach { handleShowAds(it) }
            .launchIn(lifecycleOwner.lifecycleScope)
    }

    fun getBannerState(): StateFlow<AdBannerState> = adBannerState.asStateFlow()

    fun getBannerAdConfig(): BannerAdConfig = config

    private fun handleShowAds(adsParam: AdBannerState) {
        bannerContentView?.visibility =
            if (adsParam is AdBannerState.Cancel || !canShowAds()) View.GONE else View.VISIBLE
        shimmerLayoutView?.visibility =
            if (adsParam is AdBannerState.Loading && bannerAdView == null) View.VISIBLE else View.GONE
        if (adsParam is AdBannerState.Loaded) {
            bannerContentView?.let { showAd(it, adsParam.adBanner) }
        }
    }

    private fun showAd(bannerContentView: FrameLayout, adView: AdView) {
        if (bannerContentView.indexOfChild(adView) != -1) {
            logZ("bannerContentView has contains adView")
            return
        }
        bannerContentView.setBackgroundColor(Color.WHITE)
        val divider = View(bannerContentView.context)
        val view = View(bannerContentView.context)
        divider.setBackgroundColor(-1973791)
        val oldHeight = adView.height
        removeBannerCollapseIfNeed(bannerContentView)
        val heightDivider =
            bannerContentView.context.resources.getDimensionPixelOffset(R.dimen._1sdp)
        bannerContentView.removeAllViews()
        bannerContentView.addView(view, 0, oldHeight)
        (adView.parent as? ViewGroup)?.removeView(adView)
        bannerContentView.addView(adView, -1, -2)
        val params = adView.layoutParams as FrameLayout.LayoutParams
        params.setMargins(0, heightDivider, 0, 0)
        params.gravity = 81
        adView.layoutParams = params
        bannerContentView.addView(divider, -1, heightDivider)
    }

    override fun requestAds(param: BannerAdParam) {
        logZ("requestAds with param:${param.javaClass.simpleName}")
        if (canRequestAds()) {
            lifecycleOwner.lifecycleScope.launch {
                when (param) {
                    is BannerAdParam.Request -> {
                        flagActive.compareAndSet(false, true)
                        loadBannerAd()
                    }

                    is BannerAdParam.Ready -> {
                        flagActive.compareAndSet(false, true)
                        bannerAdView = param.bannerAds
                        adBannerState.emit(AdBannerState.Loaded(param.bannerAds))
                    }

                    is BannerAdParam.Clickable -> {
                        if (!isActiveState() ||
                            !canRequestAds() ||
                            !canReloadAd() ||
                            adBannerState.value == AdBannerState.Loading
                        ) {
                            logInterruptExecute("requestAds Clickable")
                        } else if (timeShowAdImpression + param.minimumTimeKeepAdsDisplay < System.currentTimeMillis()) {
                            loadBannerAd()
                        }
                    }
                }
            }
        } else if (!isOnline() && bannerAdView == null) {
            cancel()
        }
    }

    override fun cancel() {
        logZ("cancel() called")
        flagActive.compareAndSet(true, false)
        bannerAdView = null
        lifecycleOwner.lifecycleScope.launch {
            adBannerState.emit(AdBannerState.Cancel)
        }
    }

    protected open fun loadBannerAd() {
        if (canRequestAds()) {
            adBannerState.update { AdBannerState.Loading }
            if (isEnableListBanner) {
                logZ("loadBannerAd List")
                AzAds.getInstance().loadBannerList(
                    activity,
                    config.listId,
                    config.collapsibleGravity,
                    config.usingInlineBanner,
                    config.maxHeight,
                    config.usingLargeAnchoredBanner,
                    invokeListenerAdCallback()
                )
            } else {
                logZ("loadBannerAd")
                AzAds.getInstance().requestLoadBanner(
                    activity,
                    config.idAds,
                    getBannerAdConfig().collapsibleGravity,
                    config.usingInlineBanner,
                    config.maxHeight,
                    config.usingLargeAnchoredBanner,
                    invokeListenerAdCallback()
                )
            }
        }
    }

    fun setShimmerLayoutView(shimmerLayoutView: ShimmerFrameLayout): BannerAdHelper = apply {
        runCatching {
            this.shimmerLayoutView = shimmerLayoutView
            val currentState = lifecycleOwner.lifecycle.currentState
            if (currentState >= Lifecycle.State.CREATED &&
                currentState <= Lifecycle.State.RESUMED &&
                !canRequestAds()
            ) {
                shimmerLayoutView.visibility = View.GONE
            }
        }
    }

    fun setEnableListBanner(isEnable: Boolean): BannerAdHelper = apply {
        this.isEnableListBanner = isEnable
    }

    fun setBannerContentView(nativeContentView: FrameLayout): BannerAdHelper = apply {
        runCatching {
            bannerContentView = nativeContentView
            shimmerLayoutView = nativeContentView.findViewById(R.id.shimmer_container_banner)
            val currentState = lifecycleOwner.lifecycle.currentState
            if (currentState >= Lifecycle.State.CREATED && currentState <= Lifecycle.State.RESUMED) {
                if (!canRequestAds()) {
                    nativeContentView.visibility = View.GONE
                    shimmerLayoutView?.visibility = View.GONE
                }
                val bannerAd = bannerAdView
                if (canShowAds() && bannerAd != null) {
                    showAd(nativeContentView, bannerAd)
                }
            }
        }
    }

    protected open fun getDefaultCallback(): AdCallback = object : AdCallback() {
        override fun onAdImpression() {
            super.onAdImpression()
            timeShowAdImpression = System.currentTimeMillis()
            logZ("timeShowAdImpression:$timeShowAdImpression")
        }

        override fun onBannerLoaded(adView: AdView) {
            super.onBannerLoaded(adView)
            if (isActiveState()) {
                lifecycleOwner.lifecycleScope.launch {
                    bannerAdView = adView
                    adBannerState.emit(AdBannerState.Loaded(adView))
                }
                logZ("onBannerLoaded()")
            } else {
                logInterruptExecute("onBannerLoaded")
            }
        }

        override fun onAdFailedToLoad(i: LoadAdError?) {
            super.onAdFailedToLoad(i)
            if (isActiveState()) {
                lifecycleOwner.lifecycleScope.launch {
                    adBannerState.emit(AdBannerState.Fail)
                }
                logZ("onAdFailedToLoad()")
            } else {
                logInterruptExecute("onAdFailedToLoad")
            }
        }
    }

    fun registerAdListener(adCallback: AdCallback) {
        listAdCallback.add(adCallback)
    }

    fun unregisterAdListener(adCallback: AdCallback) {
        listAdCallback.remove(adCallback)
    }

    fun unregisterAllAdListener() {
        listAdCallback.clear()
    }

    protected fun invokeListenerAdCallback(): AdCallback = object : AdCallback() {
        override fun onNextAction() {
            super.onNextAction()
            invokeAdListener { it.onNextAction() }
        }

        override fun onAdClosed() {
            super.onAdClosed()
            invokeAdListener { it.onAdClosed() }
        }

        override fun onAdFailedToLoad(i: LoadAdError?) {
            super.onAdFailedToLoad(i)
            invokeAdListener { it.onAdFailedToLoad(i) }
        }

        override fun onAdFailedToShow(adError: AdError?) {
            super.onAdFailedToShow(adError)
            invokeAdListener { it.onAdFailedToShow(adError) }
        }

        override fun onAdLoaded() {
            super.onAdLoaded()
            invokeAdListener { it.onAdLoaded() }
        }

        override fun onAdSplashReady() {
            super.onAdSplashReady()
            invokeAdListener { it.onAdSplashReady() }
        }

        override fun onInterstitialLoad(interstitialAd: InterstitialAd?) {
            super.onInterstitialLoad(interstitialAd)
            invokeAdListener { it.onInterstitialLoad(interstitialAd) }
        }

        override fun onAdClicked() {
            super.onAdClicked()
            invokeAdListener { it.onAdClicked() }
        }

        override fun onAdImpression() {
            super.onAdImpression()
            invokeAdListener { it.onAdImpression() }
        }

        override fun onRewardAdLoaded(rewardedAd: RewardedAd) {
            super.onRewardAdLoaded(rewardedAd)
            invokeAdListener { it.onRewardAdLoaded(rewardedAd) }
        }

        override fun onRewardAdLoaded(rewardedAd: RewardedInterstitialAd) {
            super.onRewardAdLoaded(rewardedAd)
            invokeAdListener { it.onRewardAdLoaded(rewardedAd) }
        }

        override fun onUnifiedNativeAdLoaded(unifiedNativeAd: NativeAd) {
            super.onUnifiedNativeAdLoaded(unifiedNativeAd)
            invokeAdListener { it.onUnifiedNativeAdLoaded(unifiedNativeAd) }
        }

        override fun onInterstitialShow() {
            super.onInterstitialShow()
            invokeAdListener { it.onInterstitialShow() }
        }

        override fun onBannerLoaded(adView: AdView) {
            super.onBannerLoaded(adView)
            invokeAdListener { it.onBannerLoaded(adView) }
        }
    }

    private fun invokeAdListener(action: (AdCallback) -> Unit) {
        listAdCallback.forEach(action)
    }

    private fun removeBannerCollapseIfNeed(layout: ViewGroup) {
        val collapsibleGravity = config.collapsibleGravity
        if (!collapsibleGravity.isNullOrEmpty()) {
            val childCount = layout.childCount
            for (i in 0 until childCount) {
                val childAt = layout.getChildAt(i)
                if (childAt is AdView) {
                    childAt.destroy()
                    childAt.visibility = View.GONE
                    layout.removeView(childAt)
                    return
                }
            }
        }
    }
}
