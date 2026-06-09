package com.ads.control.ads

import android.app.Activity
import android.app.Application
import android.content.Context
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.os.SystemClock
import android.view.LayoutInflater
import android.view.View
import android.widget.FrameLayout
import com.adjust.sdk.Adjust
import com.adjust.sdk.AdjustConfig
import com.adjust.sdk.LogLevel
import com.ads.control.R
import com.ads.control.admob.Admob
import com.ads.control.admob.AppOpenManager
import com.ads.control.ads.wrapper.ApAdError
import com.ads.control.ads.wrapper.ApInterstitialAd
import com.ads.control.ads.wrapper.ApNativeAd
import com.ads.control.ads.wrapper.ApRewardAd
import com.ads.control.ads.wrapper.ApRewardItem
import com.ads.control.billing.AppPurchase
import com.ads.control.config.AzAdCode
import com.ads.control.config.AzAdConfig
import com.ads.control.config.TaichiConfig
import com.ads.control.event.AzAppsflyer
import com.ads.control.event.AzTaichi
import com.ads.control.funtion.AdCallback
import com.ads.control.funtion.RewardCallback
import com.ads.control.helper.adnative.preload.AdUnitTagger
import com.ads.control.util.AppLogger
import com.ads.control.util.AppUtil
import com.ads.control.util.SharePreferenceUtils
import com.facebook.shimmer.ShimmerFrameLayout
import com.google.android.gms.ads.AdError
import com.google.android.gms.ads.AdView
import com.google.android.gms.ads.LoadAdError
import com.google.android.gms.ads.ResponseInfo
import com.google.android.gms.ads.interstitial.InterstitialAd
import com.google.android.gms.ads.nativead.NativeAd
import com.google.android.gms.ads.nativead.NativeAdView
import com.google.android.gms.ads.rewarded.RewardItem
import com.google.android.gms.ads.rewarded.RewardedAd
import com.google.android.gms.ads.rewardedinterstitial.RewardedInterstitialAd
import java.util.concurrent.atomic.AtomicBoolean

class AzAds {
    private var adConfig: AzAdConfig? = null
    private var initCallback: AzInitCallback? = null
    private var application: Application? = null
    private var initAdSuccess = false
    private var showMessageForTester = false
    private val isMobileAdsInitializeCalled = AtomicBoolean(false)

    fun init(application: Application, adConfig: AzAdConfig?) {
        if (adConfig == null) {
            throw RuntimeException("cant not set AzAdConfig null")
        }
        this.application = application
        this.adConfig = adConfig
        AppUtil.VARIANT_DEV = adConfig.isVariantDev()
        AppLogger.i(TAG, "Config variant dev: " + AppUtil.VARIANT_DEV)
        setupAppsflyer(application)
        setupAdjust(adConfig.isVariantDev(), adConfig.adjustConfig?.adjustToken, adConfig.adjustConfig?.fbAppId)
        setupTaichi(adConfig.taichiConfig)
    }

    private fun setupTaichi(taichiConfig: TaichiConfig?) {
        if (taichiConfig == null) {
            return
        }
        AzTaichi.configure(taichiConfig.isEnableTaichi, taichiConfig.day2ImpressionThreshold, taichiConfig.revenueThresholdUsd)
        AppLogger.i(TAG, "setupTaichi: enabled=" + taichiConfig.isEnableTaichi + ", day2Threshold=" + taichiConfig.day2ImpressionThreshold)
    }

    fun initAdsNetwork() {
        if (isMobileAdsInitializeCalled.getAndSet(true)) {
            return
        }
        AppLogger.d(TAG, "initAdsNetwork")
        Admob.getInstance().init(application!!, adConfig!!.listDeviceTest)
        if (adConfig!!.isEnableAdResume()) {
            if (adConfig!!.listIdAdResume != null && !adConfig!!.listIdAdResume!!.isEmpty()) {
                AppOpenManager.getInstance().init(adConfig!!.application, adConfig!!.listIdAdResume!!)
            } else if (adConfig!!.idAdResume != null && !adConfig!!.idAdResume!!.isEmpty()) {
                AppOpenManager.getInstance().init(adConfig!!.application, adConfig!!.idAdResume!!)
            }
        }
        initAdSuccess = true
        initCallback?.initAdSuccess()
    }

    private fun setupAppsflyer(context: Application) {
        if (adConfig!!.isEnableAppsflyer()) {
            AppLogger.i(TAG, "init appsflyer: ")
            AzAppsflyer.enableAppsflyer = true
            AzAppsflyer.getInstance().init(context, adConfig!!.appsflyerConfig!!.appsflyerToken!!, adConfig!!.isVariantDev())
        }
    }

    fun setInitCallback(initCallback: AzInitCallback) {
        this.initCallback = initCallback
        if (initAdSuccess) {
            initCallback.initAdSuccess()
        }
    }

    private fun setupAdjust(buildDebug: Boolean, adjustToken: String?, fbAppId: String?) {
        val adjConfig = adConfig!!.adjustConfig
        if (adjConfig == null || adjConfig.enableAdjust != true) {
            return
        }
        val environment = if (buildDebug) "sandbox" else AzAdConfig.ENVIRONMENT_PRODUCTION
        AppLogger.i(TAG_ADJUST, "setupAdjust: $environment")
        val config = AdjustConfig(adConfig!!.application, adjustToken, environment)
        config.setLogLevel(LogLevel.VERBOSE)
        config.setOnAttributionChangedListener { attribution ->
            AppLogger.d(TAG_ADJUST, "Attribution callback called!")
            AppLogger.d(TAG_ADJUST, "Attribution: $attribution")
        }
        // Adjust v5 manages sessions automatically and removed the per-event/session
        // tracking debug listeners that the original module attached here.
        config.enableSendingInBackground()
        config.setFbAppId(fbAppId)
        Adjust.initSdk(config)
        adConfig!!.application.registerActivityLifecycleCallbacks(AdjustLifecycleCallbacks())
    }

    private class AdjustLifecycleCallbacks : Application.ActivityLifecycleCallbacks {
        override fun onActivityResumed(activity: Activity) {
            // Adjust v5 tracks sessions automatically.
        }

        override fun onActivityPaused(activity: Activity) {
            // Adjust v5 tracks sessions automatically.
        }

        override fun onActivityStopped(activity: Activity) {}

        override fun onActivitySaveInstanceState(activity: Activity, outState: Bundle) {}

        override fun onActivityDestroyed(activity: Activity) {}

        override fun onActivityCreated(activity: Activity, savedInstanceState: Bundle?) {}

        override fun onActivityStarted(activity: Activity) {}
    }

    fun getAdConfig(): AzAdConfig? = adConfig

    fun loadBanner(mActivity: Activity, id: String) {
        Admob.getInstance().loadBanner(mActivity, id)
    }

    fun loadBanner(mActivity: Activity, id: String, adCallback: AzAdCallback) {
        Admob.getInstance().loadBanner(mActivity, id, object : AdCallback() {
            override fun onAdLoaded() {
                super.onAdLoaded()
                adCallback.onAdLoaded()
            }

            override fun onAdClicked() {
                super.onAdClicked()
                adCallback.onAdClicked()
            }

            override fun onAdFailedToLoad(i: LoadAdError?) {
                super.onAdFailedToLoad(i)
                adCallback.onAdFailedToLoad(ApAdError(i))
            }

            override fun onAdImpression() {
                super.onAdImpression()
                adCallback.onAdImpression()
            }
        })
    }

    fun loadCollapsibleBanner(activity: Activity, id: String, gravity: String, adCallback: AdCallback) {
        Admob.getInstance().loadCollapsibleBanner(activity, id, gravity, adCallback)
    }

    fun loadBannerFragment(mActivity: Activity, id: String, rootView: View) {
        Admob.getInstance().loadBannerFragment(mActivity, id, rootView)
    }

    fun loadBannerFragment(mActivity: Activity, id: String, rootView: View, adCallback: AdCallback) {
        Admob.getInstance().loadBannerFragment(mActivity, id, rootView, adCallback)
    }

    fun requestLoadBanner(activity: Activity, idBannerAd: String, collapsibleGravity: String?, adCallback: AdCallback) {
        Admob.getInstance().requestLoadBanner(activity, idBannerAd, collapsibleGravity, adCallback, false)
    }

    fun requestLoadBanner(activity: Activity, idBannerAd: String, collapsibleGravity: String?, useInlineAdaptive: Boolean, maxHeight: Int, adCallback: AdCallback) {
        Admob.getInstance().requestLoadBanner(activity, idBannerAd, collapsibleGravity, useInlineAdaptive, maxHeight, adCallback)
    }

    fun requestLoadBanner(activity: Activity, idBannerAd: String, collapsibleGravity: String?, useInlineAdaptive: Boolean, maxHeight: Int, useLargeAnchored: Boolean, adCallback: AdCallback) {
        Admob.getInstance().requestLoadBanner(activity, idBannerAd, collapsibleGravity, useInlineAdaptive, maxHeight, useLargeAnchored, adCallback)
    }

    fun loadBannerList(activity: Activity, listId: List<String>?, collapsibleGravity: String?, adCallback: AdCallback) {
        if (listId == null || listId.isEmpty()) {
            adCallback.onAdFailedToLoad(LoadAdError(AzAdCode.LOAD_FAIL, "list id is null or empty", "", null, null))
            return
        }
        val index = intArrayOf(0)
        val callback: AdCallback = object : AdCallback() {
            override fun onAdFailedToLoad(loadAdError: LoadAdError?) {
                super.onAdFailedToLoad(loadAdError)
                AppLogger.e(TAG, "onAdFailedToLoad id=" + listId[index[0]] + " msg=" + (loadAdError?.message ?: "null"))
                if (activity.isFinishing || activity.isDestroyed) {
                    adCallback.onAdFailedToLoad(loadAdError)
                } else if (index[0] < listId.size - 1) {
                    index[0] = index[0] + 1
                    AppLogger.d(TAG, "loadBannerList index=" + index[0] + " id=" + listId[index[0]])
                    Admob.getInstance().requestLoadBanner(activity, listId[index[0]], collapsibleGravity, this, false)
                } else {
                    adCallback.onAdFailedToLoad(loadAdError)
                }
            }

            override fun onBannerLoaded(adView: AdView) {
                super.onBannerLoaded(adView)
                adCallback.onBannerLoaded(adView)
            }

            override fun onAdClicked() {
                super.onAdClicked()
                adCallback.onAdClicked()
            }

            override fun onAdImpression() {
                super.onAdImpression()
                adCallback.onAdImpression()
            }
        }
        AppLogger.d(TAG, "loadBannerList index=0 id=" + listId[0])
        Admob.getInstance().requestLoadBanner(activity, listId[index[0]], collapsibleGravity, callback, false)
    }

    fun loadBannerList(activity: Activity, listId: List<String>?, collapsibleGravity: String?, useInlineAdaptive: Boolean, maxHeight: Int, adCallback: AdCallback) {
        loadBannerList(activity, listId, collapsibleGravity, useInlineAdaptive, maxHeight, true, adCallback)
    }

    fun loadBannerList(activity: Activity, listId: List<String>?, collapsibleGravity: String?, useInlineAdaptive: Boolean, maxHeight: Int, useLargeAnchored: Boolean, adCallback: AdCallback) {
        if (listId == null || listId.isEmpty()) {
            adCallback.onAdFailedToLoad(LoadAdError(AzAdCode.LOAD_FAIL, "list id is null or empty", "", null, null))
            return
        }
        val index = intArrayOf(0)
        val callback: AdCallback = object : AdCallback() {
            override fun onAdFailedToLoad(loadAdError: LoadAdError?) {
                super.onAdFailedToLoad(loadAdError)
                AppLogger.e(TAG, "onAdFailedToLoad id=" + listId[index[0]] + " msg=" + (loadAdError?.message ?: "null"))
                if (activity.isFinishing || activity.isDestroyed) {
                    adCallback.onAdFailedToLoad(loadAdError)
                } else if (index[0] < listId.size - 1) {
                    index[0] = index[0] + 1
                    AppLogger.d(TAG, "loadBannerList index=" + index[0] + " id=" + listId[index[0]])
                    Admob.getInstance().requestLoadBanner(activity, listId[index[0]], collapsibleGravity, useInlineAdaptive, maxHeight, useLargeAnchored, this)
                } else {
                    adCallback.onAdFailedToLoad(loadAdError)
                }
            }

            override fun onBannerLoaded(adView: AdView) {
                super.onBannerLoaded(adView)
                adCallback.onBannerLoaded(adView)
            }

            override fun onAdClicked() {
                super.onAdClicked()
                adCallback.onAdClicked()
            }

            override fun onAdImpression() {
                super.onAdImpression()
                adCallback.onAdImpression()
            }
        }
        AppLogger.d(TAG, "loadBannerList index=0 id=" + listId[0])
        Admob.getInstance().requestLoadBanner(activity, listId[index[0]], collapsibleGravity, useInlineAdaptive, maxHeight, useLargeAnchored, callback)
    }

    fun populateUnifiedBannerAdView(mActivity: Activity, adView: AdView, adContainer: FrameLayout) {
        Admob.getInstance().populateUnifiedBannerAdView(mActivity, adView, adContainer)
    }

    fun loadCollapsibleBannerFragment(mActivity: Activity, id: String, rootView: View, gravity: String, adCallback: AdCallback) {
        Admob.getInstance().loadCollapsibleBannerFragment(mActivity, id, rootView, gravity, adCallback)
    }

    fun loadSplashInterstitialAds(context: Context, id: String, timeOut: Long, timeDelay: Long, adListener: AzAdCallback) {
        Admob.getInstance().loadSplashInterstitialAds(context, id, timeOut, timeDelay, object : AdCallback() {
            override fun onAdClosed() {
                super.onAdClosed()
                adListener.onAdClosed()
            }

            override fun onNextAction() {
                super.onNextAction()
                adListener.onNextAction()
            }

            override fun onAdFailedToLoad(i: LoadAdError?) {
                super.onAdFailedToLoad(i)
                adListener.onAdFailedToLoad(ApAdError(i))
            }

            override fun onAdFailedToShow(adError: AdError?) {
                super.onAdFailedToShow(adError)
                adListener.onAdFailedToShow(ApAdError(adError))
            }

            override fun onAdLoaded() {
                super.onAdLoaded()
                adListener.onAdLoaded()
            }

            override fun onAdSplashReady() {
                super.onAdSplashReady()
                adListener.onAdSplashReady()
            }

            override fun onAdClicked() {
                super.onAdClicked()
                adListener.onAdClicked()
            }
        })
    }

    fun loadSplashListAds(context: Context, listId: List<String>, timeOut: Long, timeDelay: Long, adListener: AzAdCallback) {
        Admob.getInstance().loadSplashListAds(context, listId, timeOut, timeDelay, adListener)
    }

    fun loadNativeList(context: Context, listId: List<String>?, layoutCustomNative: Int, adCallback: AzAdCallback) {
        if (listId == null || listId.isEmpty()) {
            adCallback.onAdFailedToLoad(ApAdError("list id is null or empty"))
            return
        }
        val appCtx = context.applicationContext
        val done = AtomicBoolean(false)
        AppLogger.d(TAG, "loadNativeList start id=" + listId[0])
        loadNativeNextAd(appCtx, listId, 0, layoutCustomNative, adCallback, done)
    }

    private fun loadNativeNextAd(context: Context, listId: List<String>, pos: Int, layoutCustomNative: Int, finalCallback: AzAdCallback, done: AtomicBoolean) {
        val adUnit = listId[pos]
        loadNativeAdResultCallback(context, adUnit, layoutCustomNative, object : AzAdCallback() {
            override fun onNativeAdLoaded(nativeAd: ApNativeAd) {
                super.onNativeAdLoaded(nativeAd)
                if (done.get()) {
                    return
                }
                try {
                    AdUnitTagger.tag(nativeAd, adUnit)
                } catch (t: Throwable) {
                    AppLogger.w(TAG, "loadNativeList Tag fail: " + t.message)
                }
                AppLogger.d(TAG, "loadNativeList onNativeAdLoaded id=$adUnit")
                finalCallback.onNativeAdLoaded(nativeAd)
                done.set(true)
            }

            override fun onAdFailedToLoad(adError: ApAdError?) {
                super.onAdFailedToLoad(adError)
                if (done.get()) {
                    return
                }
                AppLogger.e(TAG, "loadNativeList onAdFailedToLoad id=" + adUnit + " err=" + (adError?.getMessage() ?: "null"))
                val next = pos + 1
                if (next < listId.size) {
                    AppLogger.d(TAG, "loadNativeList try next id=" + listId[next])
                    loadNativeNextAd(context, listId, next, layoutCustomNative, finalCallback, done)
                } else {
                    if (done.getAndSet(true)) {
                        return
                    }
                    finalCallback.onAdFailedToLoad(adError)
                }
            }

            override fun onAdImpression() {
                super.onAdImpression()
                finalCallback.onAdImpression()
            }

            override fun onAdClicked() {
                super.onAdClicked()
                finalCallback.onAdClicked()
            }
        })
    }

    fun loadNativeListTimeOut(context: Context, listId: List<String>?, timeOutPerId: List<Long>?, layoutCustomNative: Int, adCallback: AzAdCallback) {
        if (listId == null || listId.isEmpty()) {
            adCallback.onAdFailedToLoad(ApAdError("list id is null or empty"))
            return
        }
        val safeIds = ArrayList(listId)
        val appCtx = context.applicationContext
        val done = AtomicBoolean(false)
        if (timeOutPerId != null && timeOutPerId.size != safeIds.size) {
            AppLogger.w(TAG, "loadNativeListTimeOut timeOut size != listId size. Will apply timeOut[0] for overflow indices.")
        }
        AppLogger.d(TAG, "loadNativeListTimeOut start id=" + safeIds[0])
        loadNativeNextAd(appCtx, safeIds, timeOutPerId, 0, layoutCustomNative, adCallback, done)
    }

    private fun loadNativeNextAd(context: Context, listId: List<String>, timeOutPerId: List<Long>?, pos: Int, layoutCustomNative: Int, finalCallback: AzAdCallback, done: AtomicBoolean) {
        if (done.get()) {
            return
        }
        val adUnit = listId[pos]
        val perAttemptTimeout = resolveTimeoutMs(timeOutPerId, pos)
        val startMs = SystemClock.uptimeMillis()
        val abandoned = AtomicBoolean(false)
        val timeoutTask = Runnable {
            if (done.get() || abandoned.get()) {
                return@Runnable
            }
            abandoned.set(true)
            val elapsed = SystemClock.uptimeMillis() - startMs
            AppLogger.e(TAG, "loadNativeListTimeOut TIMEOUT id=" + adUnit + " after " + elapsed + "ms (limit=" + perAttemptTimeout + "ms)")
            val next = pos + 1
            if (next < listId.size) {
                AppLogger.d(TAG, "loadNativeListTimeOut try next (timeout) id=" + listId[next])
                loadNativeNextAd(context, listId, timeOutPerId, next, layoutCustomNative, finalCallback, done)
            } else {
                if (done.getAndSet(true)) {
                    return@Runnable
                }
                finalCallback.onAdFailedToLoad(ApAdError("timeout on last id after " + elapsed + "ms"))
            }
        }
        MAIN.postDelayed(timeoutTask, perAttemptTimeout)
        loadNativeAdResultCallback(context, adUnit, layoutCustomNative, object : AzAdCallback() {
            override fun onNativeAdLoaded(nativeAd: ApNativeAd) {
                super.onNativeAdLoaded(nativeAd)
                if (done.get() || abandoned.get()) {
                    return
                }
                MAIN.removeCallbacks(timeoutTask)
                try {
                    AdUnitTagger.tag(nativeAd, adUnit)
                } catch (t: Throwable) {
                    AppLogger.w(TAG, "loadNativeListTimeOut Tag fail: " + t.message)
                }
                val elapsed = SystemClock.uptimeMillis() - startMs
                AppLogger.d(TAG, "loadNativeListTimeOut onNativeAdLoaded id=" + adUnit + " in " + elapsed + "ms")
                finalCallback.onNativeAdLoaded(nativeAd)
                done.set(true)
            }

            override fun onAdFailedToLoad(adError: ApAdError?) {
                super.onAdFailedToLoad(adError)
                if (done.get() || abandoned.get()) {
                    return
                }
                MAIN.removeCallbacks(timeoutTask)
                val elapsed = SystemClock.uptimeMillis() - startMs
                AppLogger.e(TAG, "loadNativeListTimeOut onAdFailedToLoad id=" + adUnit + " err=" + (adError?.getMessage() ?: "null") + " in " + elapsed + "ms")
                val next = pos + 1
                if (next < listId.size) {
                    AppLogger.d(TAG, "loadNativeListTimeOut try next id=" + listId[next])
                    loadNativeNextAd(context, listId, timeOutPerId, next, layoutCustomNative, finalCallback, done)
                } else {
                    if (done.getAndSet(true)) {
                        return
                    }
                    finalCallback.onAdFailedToLoad(adError)
                }
            }

            override fun onAdImpression() {
                super.onAdImpression()
                if (!abandoned.get()) {
                    finalCallback.onAdImpression()
                }
            }

            override fun onAdClicked() {
                super.onAdClicked()
                if (!abandoned.get()) {
                    finalCallback.onAdClicked()
                }
            }
        })
    }

    private fun resolveTimeoutMs(timeOutPerId: List<Long>?, pos: Int): Long {
        if (timeOutPerId == null || timeOutPerId.isEmpty()) {
            return 5000L
        }
        val t = if (pos < timeOutPerId.size) timeOutPerId[pos] else timeOutPerId[0]
        if (t <= 0) {
            return 5000L
        }
        return t
    }

    fun onShowSplash(activity: Activity, adListener: AzAdCallback) {
        Admob.getInstance().onShowSplash(activity, object : AdCallback() {
            override fun onAdFailedToShow(adError: AdError?) {
                super.onAdFailedToShow(adError)
                adListener.onAdFailedToShow(ApAdError(adError))
            }

            override fun onAdClosed() {
                super.onAdClosed()
                adListener.onAdClosed()
            }

            override fun onNextAction() {
                super.onNextAction()
                adListener.onNextAction()
            }

            override fun onAdImpression() {
                super.onAdImpression()
                adListener.onAdImpression()
            }

            override fun onAdClicked() {
                super.onAdClicked()
                adListener.onAdClicked()
            }
        })
    }

    fun onCheckShowSplashWhenFail(activity: Activity, callback: AzAdCallback, timeDelay: Int) {
        Admob.getInstance().onCheckShowSplashWhenFail(activity, object : AdCallback() {
            override fun onNextAction() {
                super.onAdClosed()
                callback.onNextAction()
            }

            override fun onAdFailedToShow(adError: AdError?) {
                super.onAdFailedToShow(adError)
                callback.onAdFailedToShow(ApAdError(adError))
            }

            override fun onAdClosed() {
                super.onAdClosed()
                callback.onAdClosed()
            }

            override fun onAdImpression() {
                super.onAdImpression()
                callback.onAdImpression()
            }
        }, timeDelay)
    }

    fun getInterstitialAds(context: Context, id: String, adListener: AzAdCallback) {
        Admob.getInstance().getInterstitialAds(context, id, object : AdCallback() {
            override fun onInterstitialLoad(interstitialAd: InterstitialAd?) {
                super.onInterstitialLoad(interstitialAd)
                AppLogger.d(TAG, "Admob onInterstitialLoad")
                adListener.onInterstitialLoad(ApInterstitialAd(interstitialAd))
            }

            override fun onAdFailedToLoad(i: LoadAdError?) {
                super.onAdFailedToLoad(i)
                adListener.onAdFailedToLoad(ApAdError(i))
            }

            override fun onAdFailedToShow(adError: AdError?) {
                super.onAdFailedToShow(adError)
                adListener.onAdFailedToShow(ApAdError(adError))
            }
        })
    }

    fun getInterstitialAdsList(context: Context, listId: List<String>?, adListener: AzAdCallback) {
        if (listId == null || listId.isEmpty()) {
            adListener.onAdFailedToLoad(ApAdError("list id is null or empty"))
            return
        }
        val index = intArrayOf(0)
        val adCallback: AdCallback = object : AdCallback() {
            override fun onInterstitialLoad(interstitialAd: InterstitialAd?) {
                super.onInterstitialLoad(interstitialAd)
                AppLogger.d(TAG, "loadInterstitialList onInterstitialLoad: ")
                adListener.onInterstitialLoad(ApInterstitialAd(interstitialAd))
            }

            override fun onAdFailedToLoad(loadAdError: LoadAdError?) {
                super.onAdFailedToLoad(loadAdError)
                AppLogger.e(TAG, "loadInterstitialList onAdFailedToLoad: " + (loadAdError?.message))
                if (index[0] < listId.size - 1) {
                    index[0] = index[0] + 1
                    AppLogger.d(TAG, "loadInterstitialList: " + index[0] + " id: " + listId[index[0]])
                    Admob.getInstance().getInterstitialAds(context, listId[index[0]], this)
                } else {
                    adListener.onAdFailedToLoad(ApAdError(loadAdError))
                }
            }
        }
        AppLogger.d(TAG, "loadInterstitialList: " + index[0] + " id: " + listId[index[0]])
        Admob.getInstance().getInterstitialAds(context, listId[index[0]], adCallback)
    }

    fun forceShowInterstitial(activity: Activity, mInterstitialAd: ApInterstitialAd?, callback: AzAdCallback) {
        forceShowInterstitial(activity, mInterstitialAd, callback, false)
    }

    fun forceShowInterstitial(activity: Activity, mInterstitialAd: ApInterstitialAd?, callback: AzAdCallback, shouldReloadAds: Boolean) {
        if (System.currentTimeMillis() - SharePreferenceUtils.getLastImpressionInterstitialTime(activity) < getInstance().adConfig!!.intervalInterstitialAd * 1000) {
            AppLogger.i(TAG, "forceShowInterstitial: ignore by interval impression interstitial time")
            callback.onNextAction()
        } else if (mInterstitialAd == null || mInterstitialAd.isNotReady()) {
            AppLogger.e(TAG, "forceShowInterstitial: ApInterstitialAd is not ready")
            callback.onNextAction()
        } else {
            val adCallback: AdCallback = object : AdCallback() {
                override fun onAdClosed() {
                    super.onAdClosed()
                    AppLogger.d(TAG, "onAdClosed: ")
                    callback.onAdClosed()
                    if (shouldReloadAds) {
                        Admob.getInstance().getInterstitialAds(activity, mInterstitialAd.getInterstitialAd()!!.adUnitId, object : AdCallback() {
                            override fun onInterstitialLoad(interstitialAd: InterstitialAd?) {
                                super.onInterstitialLoad(interstitialAd)
                                AppLogger.d(TAG, "Admob shouldReloadAds success")
                                mInterstitialAd.setInterstitialAd(interstitialAd)
                                callback.onInterstitialLoad(mInterstitialAd)
                            }

                            override fun onAdFailedToLoad(i: LoadAdError?) {
                                super.onAdFailedToLoad(i)
                                mInterstitialAd.setInterstitialAd(null)
                                callback.onAdFailedToLoad(ApAdError(i))
                            }

                            override fun onAdFailedToShow(adError: AdError?) {
                                super.onAdFailedToShow(adError)
                                callback.onAdFailedToShow(ApAdError(adError))
                            }
                        })
                    } else {
                        mInterstitialAd.setInterstitialAd(null)
                    }
                }

                override fun onNextAction() {
                    super.onNextAction()
                    AppLogger.d(TAG, "onNextAction: ")
                    callback.onNextAction()
                }

                override fun onAdFailedToShow(adError: AdError?) {
                    super.onAdFailedToShow(adError)
                    AppLogger.d(TAG, "onAdFailedToShow: ")
                    callback.onAdFailedToShow(ApAdError(adError))
                    if (shouldReloadAds) {
                        Admob.getInstance().getInterstitialAds(activity, mInterstitialAd.getInterstitialAd()!!.adUnitId, object : AdCallback() {
                            override fun onInterstitialLoad(interstitialAd: InterstitialAd?) {
                                super.onInterstitialLoad(interstitialAd)
                                AppLogger.d(TAG, "Admob shouldReloadAds success")
                                mInterstitialAd.setInterstitialAd(interstitialAd)
                                callback.onInterstitialLoad(mInterstitialAd)
                            }

                            override fun onAdFailedToLoad(i: LoadAdError?) {
                                super.onAdFailedToLoad(i)
                                callback.onAdFailedToLoad(ApAdError(i))
                            }

                            override fun onAdFailedToShow(adError2: AdError?) {
                                super.onAdFailedToShow(adError2)
                                callback.onAdFailedToShow(ApAdError(adError2))
                            }
                        })
                    } else {
                        mInterstitialAd.setInterstitialAd(null)
                    }
                }

                override fun onAdClicked() {
                    super.onAdClicked()
                    callback.onAdClicked()
                }

                override fun onInterstitialShow() {
                    super.onInterstitialShow()
                    callback.onInterstitialShow()
                }

                override fun onAdImpression() {
                    super.onAdImpression()
                    callback.onAdImpression()
                }
            }
            Admob.getInstance().forceShowInterstitial(activity, mInterstitialAd.getInterstitialAd(), adCallback)
        }
    }

    fun showInterstitialAdByTimes(activity: Activity, mInterstitialAd: ApInterstitialAd, callback: AzAdCallback, shouldReloadAds: Boolean) {
        if (mInterstitialAd.isNotReady()) {
            AppLogger.e(TAG, "forceShowInterstitial: ApInterstitialAd is not ready")
            callback.onAdFailedToShow(ApAdError("ApInterstitialAd is not ready"))
        } else {
            val adCallback: AdCallback = object : AdCallback() {
                override fun onAdClosed() {
                    super.onAdClosed()
                    AppLogger.d(TAG, "onAdClosed: ")
                    callback.onAdClosed()
                    if (shouldReloadAds) {
                        Admob.getInstance().getInterstitialAds(activity, mInterstitialAd.getInterstitialAd()!!.adUnitId, object : AdCallback() {
                            override fun onInterstitialLoad(interstitialAd: InterstitialAd?) {
                                super.onInterstitialLoad(interstitialAd)
                                AppLogger.d(TAG, "Admob shouldReloadAds success")
                                mInterstitialAd.setInterstitialAd(interstitialAd)
                                callback.onInterstitialLoad(mInterstitialAd)
                            }

                            override fun onAdFailedToLoad(i: LoadAdError?) {
                                super.onAdFailedToLoad(i)
                                mInterstitialAd.setInterstitialAd(null)
                                callback.onAdFailedToLoad(ApAdError(i))
                            }

                            override fun onAdFailedToShow(adError: AdError?) {
                                super.onAdFailedToShow(adError)
                                callback.onAdFailedToShow(ApAdError(adError))
                            }
                        })
                    } else {
                        mInterstitialAd.setInterstitialAd(null)
                    }
                }

                override fun onNextAction() {
                    super.onNextAction()
                    AppLogger.d(TAG, "onNextAction: ")
                    callback.onNextAction()
                }

                override fun onAdFailedToShow(adError: AdError?) {
                    super.onAdFailedToShow(adError)
                    AppLogger.d(TAG, "onAdFailedToShow: ")
                    callback.onAdFailedToShow(ApAdError(adError))
                    if (shouldReloadAds) {
                        Admob.getInstance().getInterstitialAds(activity, mInterstitialAd.getInterstitialAd()!!.adUnitId, object : AdCallback() {
                            override fun onInterstitialLoad(interstitialAd: InterstitialAd?) {
                                super.onInterstitialLoad(interstitialAd)
                                AppLogger.d(TAG, "Admob shouldReloadAds success")
                                mInterstitialAd.setInterstitialAd(interstitialAd)
                                callback.onInterstitialLoad(mInterstitialAd)
                            }

                            override fun onAdFailedToLoad(i: LoadAdError?) {
                                super.onAdFailedToLoad(i)
                                callback.onAdFailedToLoad(ApAdError(i))
                            }

                            override fun onAdFailedToShow(adError2: AdError?) {
                                super.onAdFailedToShow(adError2)
                                callback.onAdFailedToShow(ApAdError(adError2))
                            }
                        })
                    } else {
                        mInterstitialAd.setInterstitialAd(null)
                    }
                }

                override fun onAdClicked() {
                    super.onAdClicked()
                    callback.onAdClicked()
                }

                override fun onInterstitialShow() {
                    super.onInterstitialShow()
                    callback.onInterstitialShow()
                }
            }
            Admob.getInstance().showInterstitialAdByTimes(activity, mInterstitialAd.getInterstitialAd(), adCallback)
        }
    }

    fun loadNativeAd(activity: Activity, id: String, layoutCustomNative: Int) {
        val adPlaceHolder = activity.findViewById<FrameLayout>(R.id.fl_adplaceholder)
        val containerShimmerLoading = activity.findViewById<ShimmerFrameLayout>(R.id.shimmer_container_native)
        if (AppPurchase.getInstance().isPurchased()) {
            if (containerShimmerLoading != null) {
                containerShimmerLoading.stopShimmer()
                containerShimmerLoading.visibility = View.GONE
            }
            return
        }
        Admob.getInstance().loadNativeAd(activity, id, object : AdCallback() {
            override fun onUnifiedNativeAdLoaded(unifiedNativeAd: NativeAd) {
                super.onUnifiedNativeAdLoaded(unifiedNativeAd)
                populateNativeAdView(activity, ApNativeAd(layoutCustomNative, unifiedNativeAd), adPlaceHolder, containerShimmerLoading)
            }

            override fun onAdFailedToLoad(i: LoadAdError?) {
                super.onAdFailedToLoad(i)
                AppLogger.e(TAG, "onAdFailedToLoad : NativeAd")
            }
        })
    }

    fun loadNativeAd(activity: Activity, id: String, layoutCustomNative: Int, adPlaceHolder: FrameLayout, containerShimmerLoading: ShimmerFrameLayout) {
        Admob.getInstance().loadNativeAd(activity, id, object : AdCallback() {
            override fun onUnifiedNativeAdLoaded(unifiedNativeAd: NativeAd) {
                super.onUnifiedNativeAdLoaded(unifiedNativeAd)
                populateNativeAdView(activity, ApNativeAd(layoutCustomNative, unifiedNativeAd), adPlaceHolder, containerShimmerLoading)
            }

            override fun onAdFailedToLoad(i: LoadAdError?) {
                super.onAdFailedToLoad(i)
                AppLogger.e(TAG, "onAdFailedToLoad : NativeAd")
            }
        })
    }

    fun loadNativeAd(activity: Activity, id: String, layoutCustomNative: Int, adPlaceHolder: FrameLayout, containerShimmerLoading: ShimmerFrameLayout, callback: AzAdCallback) {
        Admob.getInstance().loadNativeAd(activity, id, object : AdCallback() {
            override fun onUnifiedNativeAdLoaded(unifiedNativeAd: NativeAd) {
                super.onUnifiedNativeAdLoaded(unifiedNativeAd)
                callback.onNativeAdLoaded(ApNativeAd(layoutCustomNative, unifiedNativeAd))
                populateNativeAdView(activity, ApNativeAd(layoutCustomNative, unifiedNativeAd), adPlaceHolder, containerShimmerLoading)
            }

            override fun onAdImpression() {
                super.onAdImpression()
                callback.onAdImpression()
            }

            override fun onAdFailedToLoad(i: LoadAdError?) {
                super.onAdFailedToLoad(i)
                callback.onAdFailedToLoad(ApAdError(i))
            }

            override fun onAdFailedToShow(adError: AdError?) {
                super.onAdFailedToShow(adError)
                callback.onAdFailedToShow(ApAdError(adError))
            }

            override fun onAdClicked() {
                super.onAdClicked()
                callback.onAdClicked()
            }
        })
    }

    fun loadNativeAdResultCallback(context: Context, id: String, layoutCustomNative: Int, callback: AzAdCallback) {
        val appCtx = context.applicationContext
        Admob.getInstance().loadNativeAd(appCtx, id, object : AdCallback() {
            override fun onUnifiedNativeAdLoaded(unifiedNativeAd: NativeAd) {
                super.onUnifiedNativeAdLoaded(unifiedNativeAd)
                callback.onNativeAdLoaded(ApNativeAd(layoutCustomNative, unifiedNativeAd))
            }

            override fun onAdFailedToLoad(i: LoadAdError?) {
                super.onAdFailedToLoad(i)
                callback.onAdFailedToLoad(ApAdError(i))
            }

            override fun onAdFailedToShow(adError: AdError?) {
                super.onAdFailedToShow(adError)
                callback.onAdFailedToShow(ApAdError(adError))
            }

            override fun onAdClicked() {
                super.onAdClicked()
                callback.onAdClicked()
            }

            override fun onAdImpression() {
                super.onAdImpression()
                callback.onAdImpression()
            }
        })
    }

    fun loadNativeAdResultCallback(activity: Activity, id: String, layoutCustomNative: Int, callback: AzAdCallback, maxNumberOfAds: Int) {
        Admob.getInstance().loadNativeAd(activity, id, object : AdCallback() {
            override fun onUnifiedNativeAdLoaded(unifiedNativeAd: NativeAd) {
                super.onUnifiedNativeAdLoaded(unifiedNativeAd)
                callback.onNativeAdLoaded(ApNativeAd(layoutCustomNative, unifiedNativeAd))
            }

            override fun onAdFailedToLoad(i: LoadAdError?) {
                super.onAdFailedToLoad(i)
                callback.onAdFailedToLoad(ApAdError(i))
            }

            override fun onAdFailedToShow(adError: AdError?) {
                super.onAdFailedToShow(adError)
                callback.onAdFailedToShow(ApAdError(adError))
            }

            override fun onAdClicked() {
                super.onAdClicked()
                callback.onAdClicked()
            }

            override fun onAdImpression() {
                super.onAdImpression()
                callback.onAdImpression()
            }
        }, maxNumberOfAds)
    }

    fun populateNativeAdView(activity: Activity, apNativeAd: ApNativeAd, adPlaceHolder: FrameLayout, containerShimmerLoading: ShimmerFrameLayout) {
        if (apNativeAd.getAdmobNativeAd() == null && apNativeAd.getNativeView() == null) {
            containerShimmerLoading.visibility = View.GONE
            AppLogger.e(TAG, "populateNativeAdView failed : native is not loaded ")
            return
        }
        val adView = LayoutInflater.from(activity).inflate(apNativeAd.getLayoutCustomNative(), null) as NativeAdView
        containerShimmerLoading.stopShimmer()
        containerShimmerLoading.visibility = View.GONE
        adPlaceHolder.visibility = View.VISIBLE
        Admob.getInstance().populateUnifiedNativeAdView(apNativeAd.getAdmobNativeAd()!!, adView)
        adPlaceHolder.removeAllViews()
        adPlaceHolder.addView(adView)
    }

    fun loadRewardAd(activity: Activity, id: String, callback: AzAdCallback) {
        Admob.getInstance().initRewardAds(activity, id, object : AdCallback() {
            override fun onRewardAdLoaded(rewardedAd: RewardedAd) {
                super.onRewardAdLoaded(rewardedAd)
                callback.onRewardAdLoaded(ApRewardAd(rewardedAd))
            }

            override fun onAdFailedToLoad(error: LoadAdError?) {
                super.onAdFailedToLoad(error)
                callback.onAdFailedToLoad(ApAdError(error))
            }
        })
    }

    fun loadRewardAdList(activity: Activity, listId: List<String>?, azAdCallback: AzAdCallback) {
        if (listId == null || listId.isEmpty()) {
            azAdCallback.onAdFailedToLoad(ApAdError("list id is null or empty"))
            return
        }
        val index = intArrayOf(0)
        val adCallback: AdCallback = object : AdCallback() {
            override fun onRewardAdLoaded(rewardedAd: RewardedAd) {
                super.onRewardAdLoaded(rewardedAd)
                AppLogger.d(TAG, "getRewardAdList onRewardAdLoaded: ")
                azAdCallback.onRewardAdLoaded(ApRewardAd(rewardedAd))
            }

            override fun onAdFailedToLoad(loadAdError: LoadAdError?) {
                super.onAdFailedToLoad(loadAdError)
                AppLogger.e(TAG, "onAdFailedToLoad: " + (loadAdError?.message))
                if (index[0] < listId.size - 1) {
                    index[0] = index[0] + 1
                    AppLogger.d(TAG, "getRewardAdList: " + index[0] + " id: " + listId[index[0]])
                    Admob.getInstance().initRewardAds(activity, listId[index[0]], this)
                } else {
                    azAdCallback.onAdFailedToLoad(ApAdError(loadAdError))
                }
            }
        }
        AppLogger.d(TAG, "getRewardAdList: " + index[0] + " id: " + listId[index[0]])
        Admob.getInstance().initRewardAds(activity, listId[index[0]], adCallback)
    }

    fun loadRewardInterstitialAd(activity: Activity, id: String, callback: AzAdCallback) {
        Admob.getInstance().getRewardInterstitial(activity, id, object : AdCallback() {
            override fun onRewardAdLoaded(rewardedAd: RewardedInterstitialAd) {
                super.onRewardAdLoaded(rewardedAd)
                callback.onAdLoaded()
                callback.onRewardAdLoaded(ApRewardAd(rewardedAd))
            }

            override fun onAdFailedToLoad(error: LoadAdError?) {
                super.onAdFailedToLoad(error)
                callback.onAdFailedToLoad(ApAdError(error))
            }
        })
    }

    fun forceShowRewardAd(activity: Activity, apRewardAd: ApRewardAd, callback: AzAdCallback) {
        if (!apRewardAd.isReady()) {
            AppLogger.e(TAG, "forceShowRewardAd fail: reward ad not ready")
            callback.onNextAction()
        } else if (apRewardAd.isRewardInterstitial()) {
            Admob.getInstance().showRewardInterstitial(activity, apRewardAd.getAdmobRewardInter(), object : RewardCallback {
                override fun onUserEarnedReward(rewardItem: RewardItem) {
                    callback.onUserEarnedReward(ApRewardItem(rewardItem))
                }

                override fun onRewardedAdClosed() {
                    apRewardAd.clean()
                    callback.onNextAction()
                }

                override fun onRewardedAdFailedToShow(i: Int) {
                    apRewardAd.clean()
                    callback.onAdFailedToShow(ApAdError(AdError(i, "note msg", "Reward")))
                }

                override fun onAdClicked() {
                    callback.onAdClicked()
                }

                override fun onAdImpression() {
                    callback.onAdImpression()
                }
            })
        } else {
            Admob.getInstance().showRewardAds(activity, apRewardAd.getAdmobReward(), object : RewardCallback {
                override fun onUserEarnedReward(rewardItem: RewardItem) {
                    callback.onUserEarnedReward(ApRewardItem(rewardItem))
                }

                override fun onRewardedAdClosed() {
                    apRewardAd.clean()
                    callback.onNextAction()
                }

                override fun onRewardedAdFailedToShow(i: Int) {
                    apRewardAd.clean()
                    callback.onAdFailedToShow(ApAdError(AdError(i, "note msg", "Reward")))
                }

                override fun onAdClicked() {
                    callback.onAdClicked()
                }

                override fun onAdImpression() {
                    callback.onAdImpression()
                }
            })
        }
    }

    fun setShowMessageTester(enable: Boolean) {
        this.showMessageForTester = enable
    }

    fun isShowMessageTester(): Boolean = showMessageForTester

    companion object {
        const val TAG_ADJUST = "AzAdjust"
        const val TAG = "AzAds"

        @Volatile
        private var INSTANCE: AzAds? = null
        private val MAIN = Handler(Looper.getMainLooper())

        @JvmStatic
        fun getInstance(): AzAds {
            if (INSTANCE == null) {
                synchronized(AzAds::class.java) {
                    if (INSTANCE == null) {
                        INSTANCE = AzAds()
                    }
                }
            }
            return INSTANCE!!
        }
    }
}
