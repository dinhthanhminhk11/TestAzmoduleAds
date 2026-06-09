package com.ads.control.admob

import android.annotation.SuppressLint
import android.app.Activity
import android.app.Application
import android.app.NotificationChannel
import android.content.Context
import android.content.res.Resources
import android.graphics.Paint
import android.os.Build
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.provider.Settings
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.webkit.WebView
import android.widget.FrameLayout
import android.widget.ImageView
import android.widget.RatingBar
import android.widget.TextView
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import com.ads.control.R
import com.ads.control.ads.AzAdCallback
import com.ads.control.ads.wrapper.ApAdError
import com.ads.control.billing.AppPurchase
import com.ads.control.config.AzAdCode
import com.ads.control.dialog.PrepareLoadingAdsDialog
import com.ads.control.event.AzLogEventManager
import com.ads.control.funtion.AdCallback
import com.ads.control.funtion.AdType
import com.ads.control.funtion.RewardCallback
import com.ads.control.util.AppLogger
import com.ads.control.util.AppUtil
import com.ads.control.util.SharePreferenceUtils
import com.ads.control.util.TimeUtils
import com.facebook.shimmer.ShimmerFrameLayout
import com.google.ads.mediation.admob.AdMobAdapter
import com.google.android.gms.ads.AdError
import com.google.android.gms.ads.AdListener
import com.google.android.gms.ads.AdLoader
import com.google.android.gms.ads.AdRequest
import com.google.android.gms.ads.AdSize
import com.google.android.gms.ads.AdView
import com.google.android.gms.ads.FullScreenContentCallback
import com.google.android.gms.ads.LoadAdError
import com.google.android.gms.ads.MobileAds
import com.google.android.gms.ads.RequestConfiguration
import com.google.android.gms.ads.ResponseInfo
import com.google.android.gms.ads.VideoOptions
import com.google.android.gms.ads.interstitial.InterstitialAd
import com.google.android.gms.ads.interstitial.InterstitialAdLoadCallback
import com.google.android.gms.ads.nativead.NativeAd
import com.google.android.gms.ads.nativead.NativeAdOptions
import com.google.android.gms.ads.nativead.NativeAdView
import com.google.android.gms.ads.rewarded.RewardedAd
import com.google.android.gms.ads.rewarded.RewardedAdLoadCallback
import com.google.android.gms.ads.rewardedinterstitial.RewardedInterstitialAd
import com.google.android.gms.ads.rewardedinterstitial.RewardedInterstitialAdLoadCallback
import java.security.MessageDigest
import java.security.NoSuchAlgorithmException

class Admob private constructor() {

    private var handlerTimeout: Handler? = null
    private var handlerTimeDelay: Handler? = null
    private var rdTimeout: Runnable? = null
    private var rdTimeDelay: Runnable? = null
    private var dialog: PrepareLoadingAdsDialog? = null
    private var isTimeout = false
    private var shouldDisableAdResumeWhenClickAds = false
    private var showingLoadingSplash = false

    @JvmField
    var isTimeDelay = false
    private var openActivityAfterShowInterstitial = false
    private var mInterstitialSplash: InterstitialAd? = null
    private var interstitialAd: InterstitialAd? = null

    internal enum class LoadAdsStatus {
        LOADING,
        FAIL,
        SUCCESS,
        SHOWING
    }

    fun setDisableAdResumeWhenClickAds(disableAdResumeWhenClickAds: Boolean) {
        this.shouldDisableAdResumeWhenClickAds = disableAdResumeWhenClickAds
    }

    fun init(application: Application, testDeviceList: List<String>) {
        if (Build.VERSION.SDK_INT >= 28) {
            val processName = Application.getProcessName()
            val packageName = application.packageName
            if (packageName != processName) {
                WebView.setDataDirectorySuffix(processName)
            }
        }
        MobileAds.initialize(application) { initializationStatus ->
            val statusMap = initializationStatus.adapterStatusMap
            for (adapterClass in statusMap.keys) {
                val status = statusMap[adapterClass]
                if (status != null) {
                    AppLogger.d(TAG, String.format("Adapter name: %s, Description: %s, Latency: %d", adapterClass, status.description, status.latency))
                }
            }
        }
        MobileAds.setRequestConfiguration(RequestConfiguration.Builder().setTestDeviceIds(testDeviceList).build())
    }

    fun init(application: Application) {
        if (Build.VERSION.SDK_INT >= 28) {
            val processName = Application.getProcessName()
            val packageName = application.packageName
            if (packageName != processName) {
                WebView.setDataDirectorySuffix(processName)
            }
        }
        MobileAds.initialize(application) { initializationStatus ->
            val statusMap = initializationStatus.adapterStatusMap
            for (adapterClass in statusMap.keys) {
                val status = statusMap[adapterClass]
                if (status != null) {
                    AppLogger.d(TAG, String.format("Adapter name: %s, Description: %s, Latency: %d", adapterClass, status.description, status.latency))
                }
            }
        }
    }

    fun isShowLoadingSplash(): Boolean = showingLoadingSplash

    fun setOpenActivityAfterShowInterAds(openActivityAfterShowInterAds: Boolean) {
        this.openActivityAfterShowInterstitial = openActivityAfterShowInterAds
    }

    fun getAdRequest(): AdRequest {
        val builder = AdRequest.Builder()
        return builder.build()
    }

    fun interstitialSplashLoaded(): Boolean = mInterstitialSplash != null

    fun getmInterstitialSplash(): InterstitialAd? = mInterstitialSplash

    fun loadSplashInterstitialAds(context: Context, id: String, timeOut: Long, timeDelay: Long, adListener: AdCallback) {
        this.isTimeDelay = false
        this.isTimeout = false
        AppLogger.i(TAG, "loadSplashInterstitialAds start time loading:" + TimeUtils.formatCurrentTime() + "---- id: " + id)
        if (AppPurchase.getInstance().isPurchased(context)) {
            adListener.onNextAction()
            return
        }
        handlerTimeDelay = Handler(Looper.getMainLooper())
        rdTimeDelay = Runnable {
            if (mInterstitialSplash != null) {
                AppLogger.i(TAG, "loadSplashInterstitialAds: onAdSplashReady delay ")
                adListener.onAdSplashReady()
            } else {
                AppLogger.i(TAG, "loadSplashInterstitialAds: delay validate")
                isTimeDelay = true
            }
        }
        handlerTimeDelay!!.postDelayed(rdTimeDelay!!, timeDelay)
        if (timeOut > 0) {
            handlerTimeout = Handler(Looper.getMainLooper())
            rdTimeout = Runnable {
                AppLogger.e(TAG, "loadSplashInterstitialAds: on timeout")
                isTimeout = true
                if (mInterstitialSplash != null) {
                    AppLogger.i(TAG, "loadSplashInterstitialAds: onAdSplashReady timeout ")
                    adListener.onAdSplashReady()
                } else {
                    adListener.onNextAction()
                }
            }
            handlerTimeout!!.postDelayed(rdTimeout!!, timeOut)
        }
        getInterstitialAds(context, id, object : AdCallback() {
            override fun onInterstitialLoad(interstitialAd: InterstitialAd?) {
                super.onInterstitialLoad(interstitialAd)
                AppLogger.e(TAG, "loadSplashInterstitialAds  end time loading success:" + TimeUtils.formatCurrentTime() + " isTimeout:" + isTimeout)
                if (!isTimeout && interstitialAd != null) {
                    if (handlerTimeout != null && rdTimeout != null) {
                        handlerTimeout!!.removeCallbacks(rdTimeout!!)
                    }
                    mInterstitialSplash = interstitialAd
                    AppLogger.e(TAG, "onInterstitialLoad: isTimeDelay $isTimeDelay")
                    if (isTimeDelay) {
                        adListener.onAdSplashReady()
                    }
                }
            }

            override fun onAdFailedToLoad(i: LoadAdError?) {
                super.onAdFailedToLoad(i)
                AppLogger.e(TAG, "loadSplashInterstitialAds  end time loading error:" + TimeUtils.formatCurrentTime() + " isTimeout:" + isTimeout)
                if (isTimeout) {
                    return
                }
                if (handlerTimeout != null && rdTimeout != null) {
                    handlerTimeout!!.removeCallbacks(rdTimeout!!)
                }
                if (handlerTimeDelay != null && rdTimeDelay != null) {
                    handlerTimeDelay!!.removeCallbacks(rdTimeDelay!!)
                }
                if (i != null) {
                    AppLogger.e(TAG, "loadSplashInterstitialAds: load fail " + i.message)
                }
                adListener.onAdFailedToLoad(i)
                adListener.onNextAction()
            }
        })
    }

    fun loadSplashListAds(context: Context, listId: List<String>, timeOut: Long, timeDelay: Long, adCallback: AzAdCallback) {
        this.isTimeDelay = false
        this.isTimeout = false
        AppLogger.i(TAG, "loadSplashListAds start time loading: " + TimeUtils.formatCurrentTime())
        if (AppPurchase.getInstance().isPurchased()) {
            adCallback.onNextAction()
            return
        }
        Handler(Looper.getMainLooper()).postDelayed({
            if (mInterstitialSplash != null) {
                adCallback.onAdSplashReady()
            } else {
                AppLogger.i(TAG, "loadSplashListAds: delay validate")
                isTimeDelay = true
            }
        }, timeDelay)
        if (timeOut > 0) {
            handlerTimeout = Handler(Looper.getMainLooper())
            rdTimeout = Runnable {
                AppLogger.e(TAG, "loadSplashListAds: on timeout")
                isTimeout = true
                if (mInterstitialSplash != null) {
                    adCallback.onAdSplashReady()
                } else {
                    adCallback.onNextAction()
                }
            }
            handlerTimeout!!.postDelayed(rdTimeout!!, timeOut)
        }
        loadNextAdSplashList(context, listId, 0, adCallback)
    }

    private fun loadNextAdSplashList(context: Context, listId: List<String>, index: Int, adCallback: AzAdCallback) {
        if (index >= listId.size) {
            AppLogger.e(TAG, "loadNextAdSplashList: All ad IDs failed.")
            if (handlerTimeout != null && rdTimeout != null) {
                handlerTimeout!!.removeCallbacks(rdTimeout!!)
            }
            adCallback.onAdFailedToLoad(ApAdError("All ad IDs failed."))
            adCallback.onNextAction()
            return
        }
        AppLogger.i(TAG, "loadNextAdSplashList: Trying ad ID at index $index")
        getInterstitialAds(context, listId[index], object : AdCallback() {
            override fun onInterstitialLoad(interstitialAd: InterstitialAd?) {
                super.onInterstitialLoad(interstitialAd)
                AppLogger.e(TAG, "Ad loaded successfully at index " + index + ": " + TimeUtils.formatCurrentTime() + " Timeout: " + isTimeout)
                if (!isTimeout && interstitialAd != null) {
                    mInterstitialSplash = interstitialAd
                    if (isTimeDelay) {
                        adCallback.onAdSplashReady()
                    }
                }
            }

            override fun onAdFailedToLoad(i: LoadAdError?) {
                super.onAdFailedToLoad(i)
                AppLogger.e(TAG, "Ad failed to load at index " + index + ": " + TimeUtils.formatCurrentTime() + " Timeout: " + isTimeout)
                if (isTimeout) {
                    return
                }
                loadNextAdSplashList(context, listId, index + 1, adCallback)
            }
        })
    }

    fun onShowSplash(activity: Activity, adListener: AdCallback) {
        val ad = mInterstitialSplash
        AppLogger.d(TAG, "onShowSplash: ")
        if (ad == null) {
            adListener.onNextAction()
            return
        }
        val adUnitId = ad.adUnitId
        val appCtx = activity.applicationContext
        ad.fullScreenContentCallback = object : FullScreenContentCallback() {
            override fun onAdShowedFullScreenContent() {
                AppLogger.d(TAG, "Splash:onAdShowedFullScreenContent ")
                AppOpenManager.getInstance().setInterstitialShowing(true)
            }

            override fun onAdDismissedFullScreenContent() {
                AppLogger.d(TAG, "Splash:onAdDismissedFullScreenContent ")
                AppOpenManager.getInstance().setInterstitialShowing(false)
                safeDismissDialog(activity)
                mInterstitialSplash = null
                if (!openActivityAfterShowInterstitial) {
                    adListener.onNextAction()
                }
                adListener.onAdClosed()
            }

            override fun onAdFailedToShowFullScreenContent(adError: AdError) {
                AppLogger.e(TAG, "Splash onAdFailedToShowFullScreenContent: " + adError.message)
                AppOpenManager.getInstance().setInterstitialShowing(false)
                safeDismissDialog(activity)
                mInterstitialSplash = null
                adListener.onAdFailedToShow(adError)
                if (!openActivityAfterShowInterstitial) {
                    adListener.onNextAction()
                }
            }

            override fun onAdClicked() {
                super.onAdClicked()
                adListener.onAdClicked()
                if (shouldDisableAdResumeWhenClickAds) {
                    AppOpenManager.getInstance().disableAdResumeByClickAction()
                }
                AzLogEventManager.logClickAdsEvent(appCtx, adUnitId)
            }

            override fun onAdImpression() {
                super.onAdImpression()
                AzLogEventManager.onTrackImpression()
                adListener.onAdImpression()
            }
        }
        showLoadingDialogSafely(activity)
        Handler(Looper.getMainLooper()).postDelayed({
            if (openActivityAfterShowInterstitial) {
                adListener.onNextAction()
                Handler(Looper.getMainLooper()).postDelayed({
                    safeDismissDialog(activity)
                }, 1500L)
            }
            ad.show(activity)
        }, 800L)
    }

    fun onCheckShowSplashWhenFail(activity: Activity, callback: AdCallback, timeDelay: Int) {
        Handler(activity.mainLooper).postDelayed({
            if (interstitialSplashLoaded() && !isShowLoadingSplash()) {
                AppLogger.i(TAG, "show ad splash when show fail in background")
                onShowSplash(activity, callback)
            }
        }, timeDelay.toLong())
    }

    fun loadInterstitialAds(context: Context, id: String, timeOut: Long, adListener: AdCallback?) {
        this.isTimeout = false
        if (AppPurchase.getInstance().isPurchased(context)) {
            adListener?.onNextAction()
            return
        }
        this.interstitialAd = null
        val appCtx = context.applicationContext
        getInterstitialAds(context, id, object : AdCallback() {
            override fun onInterstitialLoad(interstitialAd: InterstitialAd?) {
                this@Admob.interstitialAd = interstitialAd
                if (interstitialAd == null) {
                    adListener?.onAdFailedToLoad(null)
                    return
                }
                if (handlerTimeout != null && rdTimeout != null) {
                    handlerTimeout!!.removeCallbacks(rdTimeout!!)
                }
                if (isTimeout) {
                    return
                }
                if (adListener != null) {
                    if (handlerTimeout != null && rdTimeout != null) {
                        handlerTimeout!!.removeCallbacks(rdTimeout!!)
                    }
                    adListener.onInterstitialLoad(interstitialAd)
                }
                interstitialAd.setOnPaidEventListener { adValue ->
                    AppLogger.d(TAG, "OnPaidEvent loadInterstitialAds:" + adValue.valueMicros)
                    AzLogEventManager.logPaidAdImpression(appCtx, adValue, interstitialAd.adUnitId, interstitialAd.responseInfo, AdType.INTERSTITIAL)
                }
            }

            override fun onAdFailedToLoad(i: LoadAdError?) {
                if (adListener != null) {
                    if (handlerTimeout != null && rdTimeout != null) {
                        handlerTimeout!!.removeCallbacks(rdTimeout!!)
                    }
                    adListener.onAdFailedToLoad(i)
                }
            }
        })
        if (timeOut > 0) {
            handlerTimeout = Handler(Looper.getMainLooper())
            rdTimeout = Runnable {
                isTimeout = true
                if (interstitialAd != null) {
                    adListener?.onInterstitialLoad(interstitialAd)
                } else {
                    adListener?.onNextAction()
                }
            }
            handlerTimeout!!.postDelayed(rdTimeout!!, timeOut)
        }
    }

    fun getInterstitialAds(context: Context, id: String, adCallback: AdCallback?) {
        if (context.resources.getStringArray(R.array.list_id_test).contains(id)) {
            showTestIdAlert(context, INTERS_ADS, id)
        }
        if (AppPurchase.getInstance().isPurchased(context)) {
            adCallback?.onInterstitialLoad(null)
        } else {
            val appCtx = context.applicationContext
            InterstitialAd.load(context, id, getAdRequest(), object : InterstitialAdLoadCallback() {
                override fun onAdLoaded(interstitialAd: InterstitialAd) {
                    AppLogger.i(TAG, "InterstitialAds onAdLoaded---- id: $id")
                    interstitialAd.setImmersiveMode(true)
                    adCallback?.onInterstitialLoad(interstitialAd)
                    interstitialAd.setOnPaidEventListener { adValue ->
                        AppLogger.d(TAG, "OnPaidEvent getInterstitialAds:" + adValue.valueMicros)
                        AzLogEventManager.logPaidAdImpression(appCtx, adValue, interstitialAd.adUnitId, interstitialAd.responseInfo, AdType.INTERSTITIAL)
                    }
                }

                override fun onAdFailedToLoad(loadAdError: LoadAdError) {
                    AppLogger.i(TAG, loadAdError.message + "---- id: " + id)
                    adCallback?.onAdFailedToLoad(loadAdError)
                }
            })
        }
    }

    fun showInterstitialAdByTimes(activity: Activity, mInterstitialAd: InterstitialAd?, callback: AdCallback?) {
        if (AppPurchase.getInstance().isPurchased()) {
            callback?.onNextAction()
            return
        }
        if (mInterstitialAd == null) {
            callback?.onNextAction()
        } else {
            val appCtx = activity.applicationContext
            mInterstitialAd.fullScreenContentCallback = object : FullScreenContentCallback() {
                override fun onAdDismissedFullScreenContent() {
                    super.onAdDismissedFullScreenContent()
                    AppOpenManager.getInstance().setInterstitialShowing(false)
                    if (callback != null) {
                        if (!openActivityAfterShowInterstitial) {
                            callback.onNextAction()
                        }
                        callback.onAdClosed()
                    }
                    if (dialog != null) {
                        try {
                            dialog!!.dismiss()
                        } catch (e: Exception) {
                            e.printStackTrace()
                        }
                    }
                    AppLogger.e(TAG, "onAdDismissedFullScreenContent")
                }

                override fun onAdFailedToShowFullScreenContent(adError: AdError) {
                    super.onAdFailedToShowFullScreenContent(adError)
                    AppLogger.e(TAG, "onAdFailedToShowFullScreenContent: " + adError.message)
                    if (callback != null) {
                        callback.onAdFailedToShow(adError)
                        if (!openActivityAfterShowInterstitial) {
                            callback.onNextAction()
                        }
                        if (dialog != null) {
                            try {
                                dialog!!.dismiss()
                            } catch (e: Exception) {
                                e.printStackTrace()
                            }
                        }
                    }
                }

                override fun onAdShowedFullScreenContent() {
                    super.onAdShowedFullScreenContent()
                    AppLogger.e(TAG, "onAdShowedFullScreenContent ")
                    SharePreferenceUtils.setLastImpressionInterstitialTime(appCtx)
                    AppOpenManager.getInstance().setInterstitialShowing(true)
                }

                override fun onAdClicked() {
                    super.onAdClicked()
                    if (shouldDisableAdResumeWhenClickAds) {
                        AppOpenManager.getInstance().disableAdResumeByClickAction()
                    }
                    callback?.onAdClicked()
                    AzLogEventManager.logClickAdsEvent(appCtx, mInterstitialAd.adUnitId)
                }

                override fun onAdImpression() {
                    super.onAdImpression()
                    AzLogEventManager.onTrackImpression()
                    callback?.onAdImpression()
                }
            }
            showInterstitialAd(activity, mInterstitialAd, callback)
        }
    }

    fun forceShowInterstitial(activity: Activity, mInterstitialAd: InterstitialAd?, callback: AdCallback?) {
        showInterstitialAdByTimes(activity, mInterstitialAd, callback)
    }

    private fun showInterstitialAd(activity: Activity, mInterstitialAd: InterstitialAd?, callback: AdCallback?) {
        if (mInterstitialAd != null) {
            try {
                if (dialog != null && dialog!!.isShowing) {
                    try {
                        dialog!!.dismiss()
                    } catch (e: Exception) {
                        e.printStackTrace()
                    }
                }
                dialog = PrepareLoadingAdsDialog(activity)
                dialog!!.setCancelable(false)
                try {
                    callback?.onInterstitialShow()
                    dialog!!.show()
                } catch (e2: Exception) {
                    callback?.onNextAction()
                    return
                }
            } catch (e3: Exception) {
                dialog = null
                e3.printStackTrace()
            }
            Handler(Looper.getMainLooper()).postDelayed({
                if (openActivityAfterShowInterstitial && callback != null) {
                    callback.onNextAction()
                    Handler(Looper.getMainLooper()).postDelayed({
                        if (dialog != null && dialog!!.isShowing && !activity.isDestroyed) {
                            try {
                                dialog!!.dismiss()
                            } catch (e4: Exception) {
                                e4.printStackTrace()
                            }
                        }
                    }, 1500L)
                }
                mInterstitialAd.show(activity)
            }, 800L)
            return
        }
        if (callback != null) {
            if (dialog != null) {
                try {
                    dialog!!.dismiss()
                } catch (e4: Exception) {
                    e4.printStackTrace()
                }
            }
            callback.onNextAction()
        }
    }

    fun loadBanner(mActivity: Activity, id: String) {
        val adContainer = mActivity.findViewById<FrameLayout>(R.id.banner_container)
        val containerShimmer = mActivity.findViewById<ShimmerFrameLayout>(R.id.shimmer_container_banner)
        loadBanner(mActivity, id, adContainer, containerShimmer, null, false)
    }

    fun loadBanner(mActivity: Activity, id: String, callback: AdCallback?) {
        val adContainer = mActivity.findViewById<FrameLayout>(R.id.banner_container)
        val containerShimmer = mActivity.findViewById<ShimmerFrameLayout>(R.id.shimmer_container_banner)
        loadBanner(mActivity, id, adContainer, containerShimmer, callback, false)
    }

    @Deprecated("")
    fun loadBanner(mActivity: Activity, id: String, useInlineAdaptive: Boolean) {
        val adContainer = mActivity.findViewById<FrameLayout>(R.id.banner_container)
        val containerShimmer = mActivity.findViewById<ShimmerFrameLayout>(R.id.shimmer_container_banner)
        loadBanner(mActivity, id, adContainer, containerShimmer, null, useInlineAdaptive)
    }

    fun loadInlineBanner(activity: Activity, id: String) {
        val adContainer = activity.findViewById<FrameLayout>(R.id.banner_container)
        val containerShimmer = activity.findViewById<ShimmerFrameLayout>(R.id.shimmer_container_banner)
        loadBanner(activity, id, adContainer, containerShimmer, null, true)
    }

    @Deprecated("")
    fun loadBanner(mActivity: Activity, id: String, callback: AdCallback?, useInlineAdaptive: Boolean) {
        val adContainer = mActivity.findViewById<FrameLayout>(R.id.banner_container)
        val containerShimmer = mActivity.findViewById<ShimmerFrameLayout>(R.id.shimmer_container_banner)
        loadBanner(mActivity, id, adContainer, containerShimmer, callback, useInlineAdaptive)
    }

    fun loadInlineBanner(activity: Activity, id: String, callback: AdCallback?) {
        val adContainer = activity.findViewById<FrameLayout>(R.id.banner_container)
        val containerShimmer = activity.findViewById<ShimmerFrameLayout>(R.id.shimmer_container_banner)
        loadBanner(activity, id, adContainer, containerShimmer, callback, true)
    }

    fun loadCollapsibleBanner(mActivity: Activity, id: String, gravity: String, callback: AdCallback?) {
        val adContainer = mActivity.findViewById<FrameLayout>(R.id.banner_container)
        val containerShimmer = mActivity.findViewById<ShimmerFrameLayout>(R.id.shimmer_container_banner)
        loadCollapsibleBanner(mActivity, id, gravity, adContainer, containerShimmer, callback)
    }

    fun loadBannerFragment(mActivity: Activity, id: String, rootView: View) {
        val adContainer = rootView.findViewById<FrameLayout>(R.id.banner_container)
        val containerShimmer = rootView.findViewById<ShimmerFrameLayout>(R.id.shimmer_container_banner)
        loadBanner(mActivity, id, adContainer, containerShimmer, null, false)
    }

    fun loadBannerFragment(mActivity: Activity, id: String, rootView: View, callback: AdCallback?) {
        val adContainer = rootView.findViewById<FrameLayout>(R.id.banner_container)
        val containerShimmer = rootView.findViewById<ShimmerFrameLayout>(R.id.shimmer_container_banner)
        loadBanner(mActivity, id, adContainer, containerShimmer, callback, false)
    }

    @Deprecated("")
    fun loadBannerFragment(mActivity: Activity, id: String, rootView: View, useInlineAdaptive: Boolean) {
        val adContainer = rootView.findViewById<FrameLayout>(R.id.banner_container)
        val containerShimmer = rootView.findViewById<ShimmerFrameLayout>(R.id.shimmer_container_banner)
        loadBanner(mActivity, id, adContainer, containerShimmer, null, useInlineAdaptive)
    }

    fun loadInlineBannerFragment(activity: Activity, id: String, rootView: View) {
        val adContainer = rootView.findViewById<FrameLayout>(R.id.banner_container)
        val containerShimmer = rootView.findViewById<ShimmerFrameLayout>(R.id.shimmer_container_banner)
        loadBanner(activity, id, adContainer, containerShimmer, null, true)
    }

    @Deprecated("")
    fun loadBannerFragment(mActivity: Activity, id: String, rootView: View, callback: AdCallback?, useInlineAdaptive: Boolean) {
        val adContainer = rootView.findViewById<FrameLayout>(R.id.banner_container)
        val containerShimmer = rootView.findViewById<ShimmerFrameLayout>(R.id.shimmer_container_banner)
        loadBanner(mActivity, id, adContainer, containerShimmer, callback, useInlineAdaptive)
    }

    fun loadInlineBannerFragment(activity: Activity, id: String, rootView: View, callback: AdCallback?) {
        val adContainer = rootView.findViewById<FrameLayout>(R.id.banner_container)
        val containerShimmer = rootView.findViewById<ShimmerFrameLayout>(R.id.shimmer_container_banner)
        loadBanner(activity, id, adContainer, containerShimmer, callback, true)
    }

    fun loadCollapsibleBannerFragment(mActivity: Activity, id: String, rootView: View, gravity: String, callback: AdCallback?) {
        val adContainer = rootView.findViewById<FrameLayout>(R.id.banner_container)
        val containerShimmer = rootView.findViewById<ShimmerFrameLayout>(R.id.shimmer_container_banner)
        loadCollapsibleBanner(mActivity, id, gravity, adContainer, containerShimmer, callback)
    }

    fun loadBanner(mActivity: Activity, id: String, adContainer: FrameLayout, containerShimmer: ShimmerFrameLayout, callback: AdCallback?, useInlineAdaptive: Boolean) {
        if (mActivity.resources.getStringArray(R.array.list_id_test).contains(id)) {
            showTestIdAlert(mActivity, 2, id)
        }
        if (AppPurchase.getInstance().isPurchased(mActivity)) {
            containerShimmer.visibility = 8
            return
        }
        val appCtx = mActivity.applicationContext
        containerShimmer.visibility = 0
        containerShimmer.startShimmer()
        try {
            val adView = AdView(mActivity)
            adView.adUnitId = id
            adContainer.addView(getAdView(adView))
            val adSize = getAdSize(mActivity, useInlineAdaptive, null as String?)
            val adHeight = adSize.height
            containerShimmer.layoutParams.height = (adHeight * Resources.getSystem().displayMetrics.density + 0.5f).toInt()
            adView.setAdSize(adSize)
            adView.setLayerType(1, null as Paint?)
            adView.adListener = object : AdListener() {
                override fun onAdFailedToLoad(loadAdError: LoadAdError) {
                    containerShimmer.stopShimmer()
                    adContainer.visibility = 8
                    containerShimmer.visibility = 8
                    callback?.onAdFailedToLoad(loadAdError)
                }

                override fun onAdLoaded() {
                    if (adView.responseInfo != null) {
                        AppLogger.d(TAG, "Banner adapter class name: " + adView.responseInfo!!.mediationAdapterClassName)
                    }
                    containerShimmer.stopShimmer()
                    containerShimmer.visibility = 8
                    adContainer.visibility = 0
                    adView.setOnPaidEventListener { adValue ->
                        AppLogger.d(TAG, "OnPaidEvent banner:" + adValue.valueMicros)
                        if (adView.responseInfo != null) {
                            AzLogEventManager.logPaidAdImpression(appCtx, adValue, adView.adUnitId!!, adView.responseInfo!!, AdType.BANNER)
                        }
                    }
                    callback?.onAdLoaded()
                }

                override fun onAdClicked() {
                    super.onAdClicked()
                    if (shouldDisableAdResumeWhenClickAds) {
                        AppOpenManager.getInstance().disableAdResumeByClickAction()
                    }
                    if (callback != null) {
                        callback.onAdClicked()
                        AppLogger.d(TAG, "onAdClicked")
                    }
                    AzLogEventManager.logClickAdsEvent(appCtx, id)
                }

                override fun onAdImpression() {
                    super.onAdImpression()
                    AzLogEventManager.onTrackImpression()
                    callback?.onAdImpression()
                }
            }
            adView.loadAd(getAdRequest())
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    fun populateUnifiedBannerAdView(mActivity: Activity, adView: AdView, adContainer: FrameLayout) {
        if (mActivity.resources.getStringArray(R.array.list_id_test).contains(adView.adUnitId)) {
            showTestIdAlert(mActivity, 2, adView.adUnitId)
        }
        try {
            adContainer.addView(adView)
            adContainer.visibility = 0
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    fun requestLoadBanner(mActivity: Activity, id: String, collapsibleGravity: String?, callback: AdCallback, useInlineAdaptive: Boolean) {
        if (mActivity.resources.getStringArray(R.array.list_id_test).contains(id)) {
            showTestIdAlert(mActivity, 2, id)
        }
        if (AppPurchase.getInstance().isPurchased(mActivity)) {
            callback.onAdFailedToLoad(LoadAdError(AzAdCode.PURCHASED, "App isPurchased", "", null, null))
            return
        }
        val appCtx = mActivity.applicationContext
        try {
            val adView = AdView(mActivity)
            adView.adUnitId = id
            val adSize = getAdSize(mActivity, useInlineAdaptive, collapsibleGravity)
            adView.setAdSize(adSize)
            adView.setLayerType(1, null as Paint?)
            if (collapsibleGravity != null && collapsibleGravity.isNotEmpty()) {
                adView.loadAd(getAdRequestForCollapsibleBanner(collapsibleGravity))
            }
            adView.adListener = object : AdListener() {
                override fun onAdFailedToLoad(loadAdError: LoadAdError) {
                    callback.onAdFailedToLoad(loadAdError)
                }

                override fun onAdLoaded() {
                    if (adView.responseInfo != null) {
                        AppLogger.d(TAG, "Banner adapter class name: " + adView.responseInfo!!.mediationAdapterClassName)
                    }
                    callback.onBannerLoaded(adView)
                    adView.setOnPaidEventListener { adValue ->
                        AppLogger.d(TAG, "OnPaidEvent banner:" + adValue.valueMicros)
                        if (adView.responseInfo != null) {
                            AzLogEventManager.logPaidAdImpression(appCtx, adValue, adView.adUnitId!!, adView.responseInfo!!, AdType.BANNER)
                        }
                    }
                }

                override fun onAdClicked() {
                    super.onAdClicked()
                    if (shouldDisableAdResumeWhenClickAds) {
                        AppOpenManager.getInstance().disableAdResumeByClickAction()
                    }
                    callback.onAdClicked()
                    AppLogger.d(TAG, "onAdClicked")
                    AzLogEventManager.logClickAdsEvent(appCtx, id)
                }

                override fun onAdImpression() {
                    super.onAdImpression()
                    AzLogEventManager.onTrackImpression()
                    callback.onAdImpression()
                }
            }
            adView.loadAd(getAdRequest())
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    fun requestLoadBanner(mActivity: Activity, id: String, collapsibleGravity: String?, useInlineAdaptive: Boolean, maxHeight: Int, callback: AdCallback) {
        requestLoadBanner(mActivity, id, collapsibleGravity, useInlineAdaptive, maxHeight, true, callback)
    }

    fun requestLoadBanner(mActivity: Activity, id: String, collapsibleGravity: String?, useInlineAdaptive: Boolean, maxHeight: Int, useLargeAnchored: Boolean, callback: AdCallback) {
        if (mActivity.resources.getStringArray(R.array.list_id_test).contains(id)) {
            showTestIdAlert(mActivity, 2, id)
        }
        if (AppPurchase.getInstance().isPurchased(mActivity)) {
            callback.onAdFailedToLoad(LoadAdError(AzAdCode.PURCHASED, "App isPurchased", "", null, null))
            return
        }
        val appCtx = mActivity.applicationContext
        try {
            val adView = AdView(mActivity)
            adView.adUnitId = id
            val adSize = getAdSizeFull(mActivity, useInlineAdaptive, maxHeight, collapsibleGravity, useLargeAnchored)
            adView.setAdSize(adSize)
            adView.setLayerType(1, null as Paint?)
            adView.adListener = object : AdListener() {
                override fun onAdFailedToLoad(loadAdError: LoadAdError) {
                    callback.onAdFailedToLoad(loadAdError)
                }

                override fun onAdLoaded() {
                    if (adView.responseInfo != null) {
                        AppLogger.d(TAG, "Banner adapter class name: " + adView.responseInfo!!.mediationAdapterClassName)
                    }
                    callback.onBannerLoaded(adView)
                    adView.setOnPaidEventListener { adValue ->
                        AppLogger.d(TAG, "OnPaidEvent banner:" + adValue.valueMicros)
                        if (adView.responseInfo != null) {
                            AzLogEventManager.logPaidAdImpression(appCtx, adValue, adView.adUnitId!!, adView.responseInfo!!, AdType.BANNER)
                        }
                    }
                }

                override fun onAdClicked() {
                    super.onAdClicked()
                    if (shouldDisableAdResumeWhenClickAds) {
                        AppOpenManager.getInstance().disableAdResumeByClickAction()
                    }
                    callback.onAdClicked()
                    AppLogger.d(TAG, "onAdClicked")
                    AzLogEventManager.logClickAdsEvent(appCtx, id)
                }

                override fun onAdImpression() {
                    super.onAdImpression()
                    AzLogEventManager.onTrackImpression()
                    callback.onAdImpression()
                }
            }
            if (collapsibleGravity != null && collapsibleGravity.isNotEmpty()) {
                adView.loadAd(getAdRequestForCollapsibleBanner(collapsibleGravity))
            } else {
                adView.loadAd(getAdRequest())
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    fun loadCollapsibleBanner(mActivity: Activity, id: String, gravity: String, adContainer: FrameLayout, containerShimmer: ShimmerFrameLayout, callback: AdCallback?) {
        if (mActivity.resources.getStringArray(R.array.list_id_test).contains(id)) {
            showTestIdAlert(mActivity, 2, id)
        }
        if (AppPurchase.getInstance().isPurchased(mActivity)) {
            containerShimmer.visibility = 8
            return
        }
        val appCtx = mActivity.applicationContext
        containerShimmer.visibility = 0
        containerShimmer.startShimmer()
        try {
            val adView = AdView(mActivity)
            adView.adUnitId = id
            adContainer.addView(adView)
            val adSize = getAdSize(mActivity, false, gravity)
            containerShimmer.layoutParams.height = (adSize.height * Resources.getSystem().displayMetrics.density + 0.5f).toInt()
            adView.setAdSize(adSize)
            adView.setLayerType(1, null as Paint?)
            adView.loadAd(getAdRequestForCollapsibleBanner(gravity))
            adView.adListener = object : AdListener() {
                override fun onAdFailedToLoad(loadAdError: LoadAdError) {
                    super.onAdFailedToLoad(loadAdError)
                    containerShimmer.stopShimmer()
                    adContainer.visibility = 8
                    containerShimmer.visibility = 8
                    callback?.onAdFailedToLoad(loadAdError)
                }

                override fun onAdLoaded() {
                    if (adView.responseInfo != null) {
                        AppLogger.d(TAG, "Banner adapter class name: " + adView.responseInfo!!.mediationAdapterClassName)
                    }
                    containerShimmer.stopShimmer()
                    containerShimmer.visibility = 8
                    adContainer.visibility = 0
                    adView.setOnPaidEventListener { adValue ->
                        AppLogger.d(TAG, "OnPaidEvent banner:" + adValue.valueMicros)
                        if (adView.responseInfo != null) {
                            AzLogEventManager.logPaidAdImpression(appCtx, adValue, adView.adUnitId!!, adView.responseInfo!!, AdType.BANNER)
                        }
                    }
                    callback?.onAdLoaded()
                }

                override fun onAdClicked() {
                    super.onAdClicked()
                    if (shouldDisableAdResumeWhenClickAds) {
                        AppOpenManager.getInstance().disableAdResumeByClickAction()
                    }
                    AzLogEventManager.logClickAdsEvent(appCtx, id)
                    callback?.onAdClicked()
                }
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    private fun getAdSize(mActivity: Activity, useInlineAdaptive: Boolean, maxHeight: Int, collapsibleGravity: String?): AdSize {
        val displayMetrics = mActivity.resources.displayMetrics
        val deviceWidthPixels: Int = if (Build.VERSION.SDK_INT >= 30) {
            val windowMetrics = mActivity.windowManager.currentWindowMetrics
            windowMetrics.bounds.width()
        } else {
            displayMetrics.widthPixels
        }
        val density = displayMetrics.density
        val deviceWidth = (deviceWidthPixels / density).toInt()
        if (useInlineAdaptive) {
            return AdSize.getInlineAdaptiveBannerAdSize(deviceWidth, maxHeight)
        }
        if (collapsibleGravity != null && collapsibleGravity.isNotEmpty()) {
            return AdSize.getCurrentOrientationAnchoredAdaptiveBannerAdSize(mActivity, deviceWidth)
        }
        return AdSize.getCurrentOrientationAnchoredAdaptiveBannerAdSize(mActivity, deviceWidth)
    }

    private fun getAdSize(mActivity: Activity, useInlineAdaptive: Boolean, collapsibleGravity: String?): AdSize {
        val displayMetrics = mActivity.resources.displayMetrics
        val deviceWidthPixels: Int = if (Build.VERSION.SDK_INT >= 30) {
            val windowMetrics = mActivity.windowManager.currentWindowMetrics
            windowMetrics.bounds.width()
        } else {
            displayMetrics.widthPixels
        }
        val density = displayMetrics.density
        val deviceWidth = (deviceWidthPixels / density).toInt()
        if (useInlineAdaptive) {
            return AdSize.getCurrentOrientationInlineAdaptiveBannerAdSize(mActivity, deviceWidth)
        }
        if (collapsibleGravity != null && collapsibleGravity.isNotEmpty()) {
            return AdSize.getCurrentOrientationAnchoredAdaptiveBannerAdSize(mActivity, deviceWidth)
        }
        return AdSize.getCurrentOrientationAnchoredAdaptiveBannerAdSize(mActivity, deviceWidth)
    }

    private fun getAdSizeFull(mActivity: Activity, useInlineAdaptive: Boolean, maxHeight: Int, collapsibleGravity: String?, useLargeAnchored: Boolean): AdSize {
        val displayMetrics = mActivity.resources.displayMetrics
        val deviceWidthPixels: Int = if (Build.VERSION.SDK_INT >= 30) {
            val windowMetrics = mActivity.windowManager.currentWindowMetrics
            windowMetrics.bounds.width()
        } else {
            displayMetrics.widthPixels
        }
        val deviceWidth = (deviceWidthPixels / displayMetrics.density).toInt()
        if (useInlineAdaptive) {
            if (maxHeight > 0) {
                return AdSize.getInlineAdaptiveBannerAdSize(deviceWidth, maxHeight)
            }
            return AdSize.getCurrentOrientationInlineAdaptiveBannerAdSize(mActivity, deviceWidth)
        }
        if (collapsibleGravity != null && collapsibleGravity.isNotEmpty()) {
            return AdSize.getCurrentOrientationAnchoredAdaptiveBannerAdSize(mActivity, deviceWidth)
        }
        if (useLargeAnchored) {
            return AdSize.getCurrentOrientationAnchoredAdaptiveBannerAdSize(mActivity, deviceWidth)
        }
        return AdSize.getCurrentOrientationAnchoredAdaptiveBannerAdSize(mActivity, deviceWidth)
    }

    private fun getAdRequestForCollapsibleBanner(gravity: String): AdRequest {
        val builder = AdRequest.Builder()
        val admobExtras = Bundle()
        admobExtras.putString("collapsible", gravity)
        builder.addNetworkExtrasBundle(AdMobAdapter::class.java, admobExtras)
        return builder.build()
    }

    fun loadNative(mActivity: Activity, id: String) {
        val frameLayout = mActivity.findViewById<FrameLayout>(R.id.fl_adplaceholder)
        val containerShimmer = mActivity.findViewById<ShimmerFrameLayout>(R.id.shimmer_container_native)
        loadNative(mActivity, containerShimmer, frameLayout, id, R.layout.custom_native_admob_free_size)
    }

    fun loadNativeFragment(mActivity: Activity, id: String, parent: View) {
        val frameLayout = parent.findViewById<FrameLayout>(R.id.fl_adplaceholder)
        val containerShimmer = parent.findViewById<ShimmerFrameLayout>(R.id.shimmer_container_native)
        loadNative(mActivity, containerShimmer, frameLayout, id, R.layout.custom_native_admob_free_size)
    }

    fun loadSmallNative(mActivity: Activity, adUnitId: String) {
        val frameLayout = mActivity.findViewById<FrameLayout>(R.id.fl_adplaceholder)
        val containerShimmer = mActivity.findViewById<ShimmerFrameLayout>(R.id.shimmer_container_native)
        loadNative(mActivity, containerShimmer, frameLayout, adUnitId, R.layout.custom_native_admod_medium)
    }

    fun loadSmallNativeFragment(mActivity: Activity, adUnitId: String, parent: View) {
        val frameLayout = parent.findViewById<FrameLayout>(R.id.fl_adplaceholder)
        val containerShimmer = parent.findViewById<ShimmerFrameLayout>(R.id.shimmer_container_native)
        loadNative(mActivity, containerShimmer, frameLayout, adUnitId, R.layout.custom_native_admod_medium)
    }

    fun loadNativeAd(context: Context, id: String, callback: AdCallback) {
        if (context.resources.getStringArray(R.array.list_id_test).contains(id)) {
            showTestIdAlert(context, NATIVE_ADS, id)
        }
        if (AppPurchase.getInstance().isPurchased(context)) {
            return
        }
        val appCtx = context.applicationContext
        val videoOptions = VideoOptions.Builder().setStartMuted(true).build()
        val adOptions = NativeAdOptions.Builder().setVideoOptions(videoOptions).build()
        val adLoader = AdLoader.Builder(context, id).forNativeAd { nativeAd ->
            callback.onUnifiedNativeAdLoaded(nativeAd)
            nativeAd.setOnPaidEventListener { adValue ->
                AppLogger.d(TAG, "OnPaidEvent loadNativeAd:" + adValue.valueMicros)
                if (nativeAd.responseInfo != null) {
                    AzLogEventManager.logPaidAdImpression(appCtx, adValue, id, nativeAd.responseInfo!!, AdType.NATIVE)
                }
            }
        }.withAdListener(object : AdListener() {
            override fun onAdFailedToLoad(error: LoadAdError) {
                AppLogger.e(TAG, "NativeAd onAdFailedToLoad: " + error.message)
                callback.onAdFailedToLoad(error)
            }

            override fun onAdImpression() {
                super.onAdImpression()
                AzLogEventManager.onTrackImpression()
                AppLogger.d(TAG, "native onAdImpression")
                callback.onAdImpression()
            }

            override fun onAdClicked() {
                super.onAdClicked()
                if (shouldDisableAdResumeWhenClickAds) {
                    AppOpenManager.getInstance().disableAdResumeByClickAction()
                }
                callback.onAdClicked()
                AppLogger.d(TAG, "onAdClicked")
                AzLogEventManager.logClickAdsEvent(appCtx, id)
            }
        }).withNativeAdOptions(adOptions).build()
        adLoader.loadAd(getAdRequest())
    }

    fun loadNativeAd(context: Context, id: String, callback: AdCallback, maxNumberOfAds: Int) {
        if (context.resources.getStringArray(R.array.list_id_test).contains(id)) {
            showTestIdAlert(context, NATIVE_ADS, id)
        }
        if (AppPurchase.getInstance().isPurchased(context)) {
            return
        }
        val appCtx = context.applicationContext
        val videoOptions = VideoOptions.Builder().setStartMuted(true).build()
        val adOptions = NativeAdOptions.Builder().setVideoOptions(videoOptions).build()
        val adLoader = AdLoader.Builder(context, id).forNativeAd { nativeAd ->
            callback.onUnifiedNativeAdLoaded(nativeAd)
            nativeAd.setOnPaidEventListener { adValue ->
                AppLogger.d(TAG, "OnPaidEvent loadNativeAd:" + adValue.valueMicros)
                if (nativeAd.responseInfo != null) {
                    AzLogEventManager.logPaidAdImpression(appCtx, adValue, id, nativeAd.responseInfo!!, AdType.NATIVE)
                }
            }
        }.withAdListener(object : AdListener() {
            override fun onAdFailedToLoad(error: LoadAdError) {
                AppLogger.e(TAG, "NativeAd onAdFailedToLoad: " + error.message)
                callback.onAdFailedToLoad(error)
            }

            override fun onAdImpression() {
                super.onAdImpression()
                AzLogEventManager.onTrackImpression()
                AppLogger.d(TAG, "native onAdImpression")
                callback.onAdImpression()
            }

            override fun onAdClicked() {
                super.onAdClicked()
                if (shouldDisableAdResumeWhenClickAds) {
                    AppOpenManager.getInstance().disableAdResumeByClickAction()
                }
                callback.onAdClicked()
                AppLogger.d(TAG, "onAdClicked")
                AzLogEventManager.logClickAdsEvent(appCtx, id)
            }
        }).withNativeAdOptions(adOptions).build()
        adLoader.loadAds(getAdRequest(), maxNumberOfAds)
    }

    fun loadNativeFullScreen(context: Context, id: String, callback: AdCallback) {
        if (context.resources.getStringArray(R.array.list_id_test).contains(id)) {
            showTestIdAlert(context, NATIVE_ADS, id)
        }
        if (AppPurchase.getInstance().isPurchased(context)) {
            return
        }
        val appCtx = context.applicationContext
        val videoOptions = VideoOptions.Builder().setStartMuted(false).build()
        val adOptions = NativeAdOptions.Builder().setMediaAspectRatio(INTERS_ADS).setVideoOptions(videoOptions).build()
        val adLoader = AdLoader.Builder(context, id).forNativeAd { nativeAd ->
            callback.onUnifiedNativeAdLoaded(nativeAd)
            nativeAd.setOnPaidEventListener { adValue ->
                AppLogger.d(TAG, "OnPaidEvent loadNativeFullScreen:" + adValue.valueMicros)
                if (nativeAd.responseInfo != null) {
                    AzLogEventManager.logPaidAdImpression(appCtx, adValue, id, nativeAd.responseInfo!!, AdType.NATIVE)
                }
            }
        }.withAdListener(object : AdListener() {
            override fun onAdFailedToLoad(error: LoadAdError) {
                AppLogger.e(TAG, "loadNativeFullScreen onAdFailedToLoad: " + error.message)
                callback.onAdFailedToLoad(error)
            }

            override fun onAdImpression() {
                super.onAdImpression()
                AzLogEventManager.onTrackImpression()
                AppLogger.d(TAG, "loadNativeFullScreen onAdImpression")
                callback.onAdImpression()
            }

            override fun onAdClicked() {
                super.onAdClicked()
                if (shouldDisableAdResumeWhenClickAds) {
                    AppOpenManager.getInstance().disableAdResumeByClickAction()
                }
                callback.onAdClicked()
                AppLogger.d(TAG, "loadNativeFullScreen onAdClicked")
                AzLogEventManager.logClickAdsEvent(appCtx, id)
            }
        }).withNativeAdOptions(adOptions).build()
        adLoader.loadAd(getAdRequest())
    }

    fun loadNativeAds(context: Context, id: String, callback: AdCallback, countAd: Int) {
        if (context.resources.getStringArray(R.array.list_id_test).contains(id)) {
            showTestIdAlert(context, NATIVE_ADS, id)
        }
        if (AppPurchase.getInstance().isPurchased(context)) {
            callback.onAdClosed()
            return
        }
        val appCtx = context.applicationContext
        val videoOptions = VideoOptions.Builder().setStartMuted(true).build()
        val adOptions = NativeAdOptions.Builder().setVideoOptions(videoOptions).build()
        val adLoader = AdLoader.Builder(context, id).forNativeAd { nativeAd ->
            callback.onUnifiedNativeAdLoaded(nativeAd)
            nativeAd.setOnPaidEventListener { adValue ->
                AppLogger.d(TAG, "OnPaidEvent loadNativeAds:" + adValue.valueMicros)
                if (nativeAd.responseInfo != null) {
                    AzLogEventManager.logPaidAdImpression(appCtx, adValue, id, nativeAd.responseInfo!!, AdType.NATIVE)
                }
            }
        }.withAdListener(object : AdListener() {
            override fun onAdFailedToLoad(error: LoadAdError) {
                AppLogger.e(TAG, "NativeAd onAdFailedToLoad: " + error.message)
                callback.onAdFailedToLoad(error)
            }

            override fun onAdClicked() {
                super.onAdClicked()
                if (shouldDisableAdResumeWhenClickAds) {
                    AppOpenManager.getInstance().disableAdResumeByClickAction()
                }
                callback.onAdClicked()
                AppLogger.d(TAG, "onAdClicked")
                AzLogEventManager.logClickAdsEvent(appCtx, id)
            }
        }).withNativeAdOptions(adOptions).build()
        adLoader.loadAds(getAdRequest(), countAd)
    }

    private fun loadNative(context: Context, containerShimmer: ShimmerFrameLayout, frameLayout: FrameLayout, id: String, layout: Int) {
        if (context.resources.getStringArray(R.array.list_id_test).contains(id)) {
            showTestIdAlert(context, NATIVE_ADS, id)
        }
        if (AppPurchase.getInstance().isPurchased(context)) {
            containerShimmer.visibility = 8
            return
        }
        val appCtx = context.applicationContext
        frameLayout.removeAllViews()
        frameLayout.visibility = 8
        containerShimmer.visibility = 0
        containerShimmer.startShimmer()
        val videoOptions = VideoOptions.Builder().setStartMuted(true).build()
        val adOptions = NativeAdOptions.Builder().setVideoOptions(videoOptions).build()
        val adLoader = AdLoader.Builder(context, id).forNativeAd { nativeAd ->
            containerShimmer.stopShimmer()
            containerShimmer.visibility = 8
            frameLayout.visibility = 0
            val adView = LayoutInflater.from(context).inflate(layout, null as ViewGroup?) as NativeAdView
            nativeAd.setOnPaidEventListener { adValue ->
                AppLogger.d(TAG, "OnPaidEvent loadNative:" + adValue.valueMicros)
                if (nativeAd.responseInfo != null) {
                    AzLogEventManager.logPaidAdImpression(appCtx, adValue, id, nativeAd.responseInfo!!, AdType.NATIVE)
                }
            }
            populateUnifiedNativeAdView(nativeAd, adView)
            frameLayout.removeAllViews()
            frameLayout.addView(adView)
        }.withAdListener(object : AdListener() {
            override fun onAdFailedToLoad(error: LoadAdError) {
                AppLogger.e(TAG, "onAdFailedToLoad: " + error.message)
                containerShimmer.stopShimmer()
                containerShimmer.visibility = 8
                frameLayout.visibility = 8
            }

            override fun onAdClicked() {
                super.onAdClicked()
                if (shouldDisableAdResumeWhenClickAds) {
                    AppOpenManager.getInstance().disableAdResumeByClickAction()
                }
                AzLogEventManager.logClickAdsEvent(appCtx, id)
            }
        }).withNativeAdOptions(adOptions).build()
        adLoader.loadAd(getAdRequest())
    }

    private fun loadNative(context: Context, containerShimmer: ShimmerFrameLayout, frameLayout: FrameLayout, id: String, layout: Int, callback: AdCallback?) {
        if (context.resources.getStringArray(R.array.list_id_test).contains(id)) {
            showTestIdAlert(context, NATIVE_ADS, id)
        }
        if (AppPurchase.getInstance().isPurchased(context)) {
            containerShimmer.visibility = 8
            return
        }
        val appCtx = context.applicationContext
        frameLayout.removeAllViews()
        frameLayout.visibility = 8
        containerShimmer.visibility = 0
        containerShimmer.startShimmer()
        val videoOptions = VideoOptions.Builder().setStartMuted(true).build()
        val adOptions = NativeAdOptions.Builder().setVideoOptions(videoOptions).build()
        val adLoader = AdLoader.Builder(context, id).forNativeAd { nativeAd ->
            containerShimmer.stopShimmer()
            containerShimmer.visibility = 8
            frameLayout.visibility = 0
            val adView = LayoutInflater.from(context).inflate(layout, null as ViewGroup?) as NativeAdView
            nativeAd.setOnPaidEventListener { adValue ->
                AppLogger.d(TAG, "OnPaidEvent Native:" + adValue.valueMicros)
                if (nativeAd.responseInfo != null) {
                    AzLogEventManager.logPaidAdImpression(appCtx, adValue, id, nativeAd.responseInfo!!, AdType.NATIVE)
                }
            }
            populateUnifiedNativeAdView(nativeAd, adView)
            frameLayout.removeAllViews()
            frameLayout.addView(adView)
        }.withAdListener(object : AdListener() {
            override fun onAdFailedToLoad(error: LoadAdError) {
                AppLogger.e(TAG, "onAdFailedToLoad: " + error.message)
                containerShimmer.stopShimmer()
                containerShimmer.visibility = 8
                frameLayout.visibility = 8
            }

            override fun onAdClicked() {
                super.onAdClicked()
                if (shouldDisableAdResumeWhenClickAds) {
                    AppOpenManager.getInstance().disableAdResumeByClickAction()
                }
                if (callback != null) {
                    callback.onAdClicked()
                    AppLogger.d(TAG, "onAdClicked")
                }
                AzLogEventManager.logClickAdsEvent(appCtx, id)
            }
        }).withNativeAdOptions(adOptions).build()
        adLoader.loadAd(getAdRequest())
    }

    fun populateUnifiedNativeAdView(nativeAd: NativeAd, adView: NativeAdView) {
        adView.mediaView = adView.findViewById(R.id.ad_media)
        adView.headlineView = adView.findViewById(R.id.ad_headline)
        adView.bodyView = adView.findViewById(R.id.ad_body)
        adView.callToActionView = adView.findViewById(R.id.ad_call_to_action)
        adView.iconView = adView.findViewById(R.id.ad_app_icon)
        adView.priceView = adView.findViewById(R.id.ad_price)
        adView.starRatingView = adView.findViewById(R.id.ad_stars)
        adView.advertiserView = adView.findViewById(R.id.ad_advertiser)
        try {
            if (adView.headlineView != null) {
                (adView.headlineView as TextView).text = nativeAd.headline
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
        try {
            if (nativeAd.body == null) {
                if (adView.bodyView != null) {
                    adView.bodyView!!.visibility = REWARD_ADS
                }
            } else if (adView.bodyView != null) {
                adView.bodyView!!.visibility = 0
                (adView.bodyView as TextView).text = nativeAd.body
            }
        } catch (e2: Exception) {
            e2.printStackTrace()
        }
        try {
            if (nativeAd.callToAction == null) {
                adView.callToActionView!!.visibility = REWARD_ADS
            } else {
                adView.callToActionView!!.visibility = 0
                (adView.callToActionView as TextView).text = nativeAd.callToAction
            }
        } catch (e3: Exception) {
            e3.printStackTrace()
        }
        try {
            if (nativeAd.icon == null) {
                adView.iconView!!.visibility = 8
            } else if (adView.iconView != null) {
                (adView.iconView as ImageView).setImageDrawable(nativeAd.icon!!.drawable)
                adView.iconView!!.visibility = 0
            }
        } catch (e4: Exception) {
            e4.printStackTrace()
        }
        try {
            if (nativeAd.price == null) {
                adView.priceView!!.visibility = REWARD_ADS
            } else {
                adView.priceView!!.visibility = 0
                (adView.priceView as TextView).text = nativeAd.price
            }
        } catch (e5: Exception) {
            e5.printStackTrace()
        }
        try {
            if (nativeAd.starRating == null) {
                adView.starRatingView!!.visibility = REWARD_ADS
            } else {
                (adView.starRatingView as RatingBar).rating = nativeAd.starRating!!.toFloat()
                adView.starRatingView!!.visibility = 0
            }
        } catch (e6: Exception) {
            e6.printStackTrace()
        }
        try {
            if (nativeAd.advertiser == null) {
                if (adView.advertiserView != null) {
                    adView.advertiserView!!.visibility = REWARD_ADS
                }
            } else if (adView.advertiserView != null) {
                (adView.advertiserView as TextView).text = nativeAd.advertiser
                adView.advertiserView!!.visibility = 0
            }
        } catch (e7: Exception) {
            e7.printStackTrace()
        }
        adView.setNativeAd(nativeAd)
    }

    fun initRewardAds(context: Context, id: String, callback: AdCallback) {
        if (context.resources.getStringArray(R.array.list_id_test).contains(id)) {
            showTestIdAlert(context, REWARD_ADS, id)
        }
        if (AppPurchase.getInstance().isPurchased(context) || AppPurchase.getInstance().isPurchased(context)) {
            return
        }
        val appCtx = context.applicationContext
        RewardedAd.load(context, id, getAdRequest(), object : RewardedAdLoadCallback() {
            override fun onAdLoaded(rewardedAd: RewardedAd) {
                rewardedAd.setImmersiveMode(true)
                AppLogger.d(TAG, "RewardedAd onAdLoaded: ")
                rewardedAd.setOnPaidEventListener { adValue ->
                    AppLogger.d(TAG, "OnPaidEvent Reward:" + adValue.valueMicros)
                    AzLogEventManager.logPaidAdImpression(appCtx, adValue, rewardedAd.adUnitId, rewardedAd.responseInfo, AdType.REWARDED)
                }
                callback.onRewardAdLoaded(rewardedAd)
            }

            override fun onAdFailedToLoad(loadAdError: LoadAdError) {
                callback.onAdFailedToLoad(loadAdError)
                AppLogger.e(TAG, "RewardedAd onAdFailedToLoad: " + loadAdError.message)
            }
        })
    }

    fun getRewardInterstitial(context: Context, id: String, callback: AdCallback) {
        if (context.resources.getStringArray(R.array.list_id_test).contains(id)) {
            showTestIdAlert(context, REWARD_ADS, id)
        }
        if (AppPurchase.getInstance().isPurchased(context) || AppPurchase.getInstance().isPurchased(context)) {
            return
        }
        val appCtx = context.applicationContext
        RewardedInterstitialAd.load(context, id, getAdRequest(), object : RewardedInterstitialAdLoadCallback() {
            override fun onAdLoaded(rewardedAd: RewardedInterstitialAd) {
                rewardedAd.setImmersiveMode(true)
                callback.onRewardAdLoaded(rewardedAd)
                AppLogger.i(TAG, "RewardInterstitial onAdLoaded ")
                rewardedAd.setOnPaidEventListener { adValue ->
                    AppLogger.d(TAG, "OnPaidEvent Reward:" + adValue.valueMicros)
                    AzLogEventManager.logPaidAdImpression(appCtx, adValue, rewardedAd.adUnitId, rewardedAd.responseInfo, AdType.REWARDED)
                }
            }

            override fun onAdFailedToLoad(loadAdError: LoadAdError) {
                callback.onAdFailedToLoad(loadAdError)
                AppLogger.e(TAG, "RewardInterstitial onAdFailedToLoad: " + loadAdError.message)
            }
        })
    }

    fun showRewardInterstitial(activity: Activity, rewardedInterstitialAd: RewardedInterstitialAd?, adCallback: RewardCallback?) {
        if (AppPurchase.getInstance().isPurchased(activity)) {
            adCallback?.onUserEarnedReward(uncheckedNull())
            return
        }
        val appCtx = activity.applicationContext
        if (rewardedInterstitialAd == null) {
            adCallback?.onRewardedAdFailedToShow(0)
        } else {
            rewardedInterstitialAd.fullScreenContentCallback = object : FullScreenContentCallback() {
                override fun onAdDismissedFullScreenContent() {
                    super.onAdDismissedFullScreenContent()
                    adCallback?.onRewardedAdClosed()
                    AppOpenManager.getInstance().setInterstitialShowing(false)
                }

                override fun onAdFailedToShowFullScreenContent(adError: AdError) {
                    super.onAdFailedToShowFullScreenContent(adError)
                    adCallback?.onRewardedAdFailedToShow(adError.code)
                }

                override fun onAdShowedFullScreenContent() {
                    super.onAdShowedFullScreenContent()
                    AppOpenManager.getInstance().setInterstitialShowing(true)
                }

                override fun onAdClicked() {
                    super.onAdClicked()
                    AzLogEventManager.logClickAdsEvent(appCtx, rewardedInterstitialAd.adUnitId)
                    if (shouldDisableAdResumeWhenClickAds) {
                        AppOpenManager.getInstance().disableAdResumeByClickAction()
                    }
                }
            }
            rewardedInterstitialAd.show(activity) { rewardItem ->
                adCallback?.onUserEarnedReward(rewardItem)
            }
        }
    }

    fun showRewardAds(activity: Activity, rewardedAd: RewardedAd?, adCallback: RewardCallback?) {
        if (AppPurchase.getInstance().isPurchased()) {
            adCallback?.onUserEarnedReward(uncheckedNull())
            return
        }
        val appCtx = activity.applicationContext
        if (rewardedAd == null) {
            adCallback?.onRewardedAdFailedToShow(0)
        } else {
            rewardedAd.fullScreenContentCallback = object : FullScreenContentCallback() {
                override fun onAdDismissedFullScreenContent() {
                    super.onAdDismissedFullScreenContent()
                    adCallback?.onRewardedAdClosed()
                    AppOpenManager.getInstance().setInterstitialShowing(false)
                }

                override fun onAdFailedToShowFullScreenContent(adError: AdError) {
                    super.onAdFailedToShowFullScreenContent(adError)
                    adCallback?.onRewardedAdFailedToShow(adError.code)
                }

                override fun onAdShowedFullScreenContent() {
                    super.onAdShowedFullScreenContent()
                    AppOpenManager.getInstance().setInterstitialShowing(true)
                }

                override fun onAdClicked() {
                    super.onAdClicked()
                    if (shouldDisableAdResumeWhenClickAds) {
                        AppOpenManager.getInstance().disableAdResumeByClickAction()
                    }
                    adCallback?.onAdClicked()
                    AzLogEventManager.logClickAdsEvent(appCtx, rewardedAd.adUnitId)
                }

                override fun onAdImpression() {
                    AzLogEventManager.onTrackImpression()
                    super.onAdImpression()
                    adCallback?.onAdImpression()
                }
            }
            rewardedAd.show(activity) { rewardItem ->
                adCallback?.onUserEarnedReward(rewardItem)
            }
        }
    }

    private fun showLoadingDialogSafely(activity: Activity) {
        this.showingLoadingSplash = true
        try {
            if (dialog != null && dialog!!.isShowing) {
                dialog!!.dismiss()
                dialog = null
            }
            dialog = PrepareLoadingAdsDialog(activity)
            dialog!!.show()
        } catch (e: Exception) {
        }
    }

    private fun safeDismissDialog(activity: Activity) {
        this.showingLoadingSplash = false
        if (dialog != null && dialog!!.isShowing && !activity.isDestroyed) {
            try {
                dialog!!.dismiss()
                dialog = null
            } catch (e: Exception) {
            }
        }
    }

    @SuppressLint("HardwareIds")
    fun getDeviceId(activity: Activity): String {
        val androidId = Settings.Secure.getString(activity.contentResolver, "android_id")
        return md5(androidId).uppercase()
    }

    private fun md5(s: String): String {
        return try {
            val digest = MessageDigest.getInstance("MD5")
            digest.update(s.toByteArray())
            val messageDigest = digest.digest()
            val hexString = StringBuilder()
            for (b in messageDigest) {
                val h = StringBuilder((255 and b.toInt()).toString(16))
                while (h.length < 2) {
                    h.insert(0, "0")
                }
                hexString.append(h)
            }
            hexString.toString()
        } catch (e: NoSuchAlgorithmException) {
            e.printStackTrace()
            ""
        }
    }

    private fun showTestIdAlert(context: Context, typeAds: Int, id: String) {
        val str = when (typeAds) {
            2 -> "Banner Ads: "
            INTERS_ADS -> "Interstitial Ads: "
            REWARD_ADS -> "Rewarded Ads: "
            NATIVE_ADS -> "Native Ads: "
            else -> ""
        }
        val content = str
        val notification = NotificationCompat.Builder(context, "warning_ads")
            .setContentTitle("Found test ad id")
            .setContentText(content + id)
            .setSmallIcon(R.drawable.ic_warning)
            .build()
        val notificationManager = NotificationManagerCompat.from(context)
        notification.flags = notification.flags or 16
        if (Build.VERSION.SDK_INT >= 26) {
            val channel = NotificationChannel("warning_ads", "Warning Ads", 2)
            notificationManager.createNotificationChannel(channel)
        }
        notificationManager.notify(typeAds, notification)
        AppLogger.e(TAG, "Found test ad id on debug : " + AppUtil.VARIANT_DEV)
        if (!AppUtil.VARIANT_DEV!!) {
            AppLogger.e(TAG, "Found test ad id on environment production. use test id only for develop environment ")
            throw RuntimeException("Found test ad id on environment production. Id found: $id")
        }
    }

    companion object {
        private const val TAG = "AzAdmob"

        private var instance: Admob? = null

        const val SPLASH_ADS = 0
        const val RESUME_ADS = 1
        private const val BANNER_ADS = 2
        private const val INTERS_ADS = 3
        private const val REWARD_ADS = 4
        private const val NATIVE_ADS = 5

        @JvmStatic
        fun getInstance(): Admob {
            if (instance == null) {
                instance = Admob()
            }
            return instance!!
        }

        private fun getAdView(adView: AdView): AdView = adView

        @Suppress("UNCHECKED_CAST")
        private fun <T> uncheckedNull(): T = null as T
    }
}
