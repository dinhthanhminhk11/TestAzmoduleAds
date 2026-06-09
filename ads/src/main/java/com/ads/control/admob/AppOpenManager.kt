package com.ads.control.admob

import android.app.Activity
import android.app.Application
import android.app.Dialog
import android.content.Context
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import androidx.lifecycle.DefaultLifecycleObserver
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleOwner
import androidx.lifecycle.ProcessLifecycleOwner
import com.ads.control.billing.AppPurchase
import com.ads.control.dialog.PrepareLoadingAdsDialog
import com.ads.control.dialog.ResumeLoadingDialog
import com.ads.control.event.AzLogEventManager
import com.ads.control.funtion.AdCallback
import com.ads.control.funtion.AdType
import com.ads.control.listener.AdResumePreShowListener
import com.ads.control.util.AppLogger
import com.google.android.gms.ads.AdActivity
import com.google.android.gms.ads.AdError
import com.google.android.gms.ads.AdRequest
import com.google.android.gms.ads.FullScreenContentCallback
import com.google.android.gms.ads.LoadAdError
import com.google.android.gms.ads.appopen.AppOpenAd
import java.lang.ref.WeakReference
import java.util.Date

class AppOpenManager private constructor() : Application.ActivityLifecycleCallbacks, DefaultLifecycleObserver {

    private var screenContentCallback: FullScreenContentCallback? = null
    private var handlerTimeout: Handler? = null
    private var rdTimeout: Runnable? = null
    private var resumeAdId: String? = null
    private var resumeAdIdList: List<String>? = null
    private var splashId: String? = null
    private var splashIdList: List<String>? = null
    private var currentActivityRef: WeakReference<Activity>? = null
    private lateinit var myApplication: Application
    private var adResumePreShowListener: AdResumePreShowListener? = null
    private var appResumeAd: AppOpenAd? = null
    private var splashAd: AppOpenAd? = null
    private var isTimeout = false

    @JvmField
    var isTimeDelay = false
    private var appResumeLoadTime: Long = 0
    private var initialized = false
    private var isAppResumeEnabled = true
    private var interstitialShowing = false
    private var screenContentCallbackEnabled = false
    private var adResumeDisabledByClickAction = false
    private var isLoadingAppResume = false

    @JvmField
    var dialog: Dialog? = null

    @JvmField
    var dialogSplash: Dialog? = null
    private var isEnableList = false
    private val disabledAppOpenList: MutableList<Class<*>> = ArrayList()

    fun init(application: Application, appOpenAdId: String) {
        this.initialized = true
        this.adResumeDisabledByClickAction = false
        this.myApplication = application
        this.myApplication.registerActivityLifecycleCallbacks(this)
        ProcessLifecycleOwner.get().lifecycle.addObserver(this)
        this.resumeAdId = appOpenAdId
        this.isEnableList = false
    }

    fun init(application: Application, appOpenAdIdList: List<String>) {
        this.initialized = true
        this.adResumeDisabledByClickAction = false
        this.myApplication = application
        this.myApplication.registerActivityLifecycleCallbacks(this)
        ProcessLifecycleOwner.get().lifecycle.addObserver(this)
        this.resumeAdIdList = appOpenAdIdList
        this.isEnableList = true
    }

    fun isInitialized(): Boolean = initialized

    fun setInitialized(initialized: Boolean) {
        this.initialized = initialized
    }

    fun setEnableScreenContentCallback(enableScreenContentCallback: Boolean) {
        this.screenContentCallbackEnabled = enableScreenContentCallback
    }

    fun isInterstitialShowing(): Boolean = interstitialShowing

    fun setInterstitialShowing(interstitialShowing: Boolean) {
        this.interstitialShowing = interstitialShowing
    }

    fun disableAdResumeByClickAction() {
        this.adResumeDisabledByClickAction = true
    }

    fun isShowingAd(): Boolean = isShowingAd

    fun disableAppResumeWithActivity(activityClass: Class<*>) {
        AppLogger.d(TAG, "disableAppResumeWithActivity: " + activityClass.name)
        this.disabledAppOpenList.add(activityClass)
    }

    fun enableAppResumeWithActivity(activityClass: Class<*>) {
        AppLogger.d(TAG, "enableAppResumeWithActivity: " + activityClass.name)
        this.disabledAppOpenList.remove(activityClass)
    }

    fun disableAppResume() {
        this.isAppResumeEnabled = false
    }

    fun enableAppResume() {
        this.isAppResumeEnabled = true
    }

    fun setAppResumeAdId(appResumeAdId: String) {
        this.resumeAdId = appResumeAdId
    }

    fun getAppResumeAdId(): String? = resumeAdId

    fun setAppResumeAdIdList(appResumeAdIdList: List<String>) {
        this.resumeAdIdList = appResumeAdIdList
    }

    fun getAppResumeAdIdList(): List<String>? = resumeAdIdList

    fun setSplashAdId(id: String) {
        this.splashId = id
    }

    fun setSplashAdIdList(ids: List<String>) {
        this.splashIdList = ids
    }

    fun setFullScreenContentCallback(callback: FullScreenContentCallback?) {
        this.screenContentCallback = callback
    }

    fun removeFullScreenContentCallback() {
        this.screenContentCallback = null
    }

    fun loadAppOpenResume() {
        if (this.isEnableList) {
            loadAppOpenResumeList()
            return
        }
        AppLogger.d(TAG, "loadAppOpenResume: ")
        if (isAdAvailable(false)) {
            return
        }
        if (isShowingAd) {
            AppLogger.d(TAG, "isShowingAd: ")
        } else if (this.isLoadingAppResume) {
            AppLogger.d(TAG, "isLoadingAppResume: ")
        } else {
            this.isLoadingAppResume = true
            AppOpenAd.load(this.myApplication, this.resumeAdId!!, getAdRequest(), object : AppOpenAd.AppOpenAdLoadCallback() {
                override fun onAdFailedToLoad(loadAdError: LoadAdError) {
                    super.onAdFailedToLoad(loadAdError)
                    isLoadingAppResume = false
                    AppLogger.e(TAG, "loadAppOpenResume onAdFailedToLoad: " + loadAdError.message)
                }

                override fun onAdLoaded(appOpenAd: AppOpenAd) {
                    super.onAdLoaded(appOpenAd)
                    isLoadingAppResume = false
                    AppLogger.d(TAG, "loadAppOpenResume onAdLoaded:")
                    appOpenAd.setOnPaidEventListener { adValue ->
                        AzLogEventManager.logPaidAdImpression(myApplication.applicationContext, adValue, appOpenAd.adUnitId, appOpenAd.responseInfo, AdType.APP_OPEN)
                    }
                    appResumeAd = appOpenAd
                    appResumeLoadTime = Date().time
                }
            })
        }
    }

    private fun loadAppOpenResumeList() {
        AppLogger.d(TAG, "loadAppOpenResumeList :")
        if (isAdAvailable(false)) {
            return
        }
        if (isShowingAd) {
            AppLogger.d(TAG, "isShowingAd: ")
            return
        }
        if (this.isLoadingAppResume) {
            AppLogger.d(TAG, "isLoadingAppResume: ")
            return
        }
        val index = intArrayOf(0)
        this.isLoadingAppResume = true
        var callback: AppOpenAd.AppOpenAdLoadCallback? = null
        callback = object : AppOpenAd.AppOpenAdLoadCallback() {
            override fun onAdFailedToLoad(loadAdError: LoadAdError) {
                super.onAdFailedToLoad(loadAdError)
                AppLogger.e(TAG, "loadAppOpenResumeList onAdFailedToLoad: " + loadAdError.message)
                if (index[0] < resumeAdIdList!!.size - 1) {
                    index[0] = index[0] + 1
                    AppLogger.d(TAG, "loadAppOpenResumeList: " + index[0] + " id: " + resumeAdIdList!![index[0]])
                    AppOpenAd.load(myApplication, resumeAdIdList!![index[0]], getAdRequest(), callback!!)
                    return
                }
                isLoadingAppResume = false
            }

            override fun onAdLoaded(appOpenAd: AppOpenAd) {
                super.onAdLoaded(appOpenAd)
                isLoadingAppResume = false
                AppLogger.d(TAG, "loadAppOpenResumeList: " + index[0] + " onAdLoaded: ")
                appOpenAd.setOnPaidEventListener { adValue ->
                    AzLogEventManager.logPaidAdImpression(myApplication.applicationContext, adValue, appOpenAd.adUnitId, appOpenAd.responseInfo, AdType.APP_OPEN)
                }
                appResumeAd = appOpenAd
                appResumeLoadTime = Date().time
            }
        }
        AppLogger.d(TAG, "loadAppOpenResumeList: " + index[0] + " id: " + resumeAdIdList!![index[0]])
        AppOpenAd.load(this.myApplication, this.resumeAdIdList!![index[0]], getAdRequest(), callback)
    }

    private fun getAdRequest(): AdRequest = AdRequest.Builder().build()

    private fun wasLoadTimeLessThanNHoursAgo(loadTime: Long): Boolean {
        val dateDifference = Date().time - loadTime
        return dateDifference < 3600000 * 4
    }

    fun isAdAvailable(isSplash: Boolean): Boolean {
        val loadTime = if (isSplash) 0L else this.appResumeLoadTime
        val isFresh = wasLoadTimeLessThanNHoursAgo(loadTime)
        val hasAd = if (isSplash) this.splashAd != null else this.appResumeAd != null
        val available = hasAd && isFresh
        AppLogger.d(TAG, String.format("isAdAvailable [hasAd=%b, isFresh=%b] => %b", hasAd, isFresh, available))
        return available
    }

    override fun onActivityCreated(activity: Activity, savedInstanceState: Bundle?) {
    }

    override fun onActivityStarted(activity: Activity) {
        this.currentActivityRef = WeakReference(activity)
        AppLogger.d(TAG, "onActivityStarted: $activity")
    }

    override fun onActivityResumed(activity: Activity) {
        this.currentActivityRef = WeakReference(activity)
        AppLogger.d(TAG, "onActivityResumed: $activity")
        if (activity.javaClass.name != AdActivity::class.java.name) {
            loadAppOpenResume()
        }
    }

    override fun onActivityStopped(activity: Activity) {
    }

    override fun onActivityPaused(activity: Activity) {
    }

    override fun onActivitySaveInstanceState(activity: Activity, outState: Bundle) {
    }

    override fun onActivityDestroyed(activity: Activity) {
        try {
            this.currentActivityRef!!.clear()
            AppLogger.d(TAG, "onActivityDestroyed: clear " + this.currentActivityRef!!.get())
            this.currentActivityRef = null
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    fun showAdIfAvailable() {
        val currentActivity = getCurrentActivity()
        if (currentActivity == null || AppPurchase.getInstance().isPurchased(currentActivity)) {
            if (this.screenContentCallback != null && this.screenContentCallbackEnabled) {
                this.screenContentCallback!!.onAdDismissedFullScreenContent()
            }
            return
        }
        AppLogger.d(TAG, "showAdIfAvailable: " + ProcessLifecycleOwner.get().lifecycle.currentState)
        if (!ProcessLifecycleOwner.get().lifecycle.currentState.isAtLeast(Lifecycle.State.STARTED)) {
            AppLogger.d(TAG, "showAdIfAvailable: return")
            if (this.screenContentCallback != null && this.screenContentCallbackEnabled) {
                this.screenContentCallback!!.onAdDismissedFullScreenContent()
            }
            return
        }
        if (!isShowingAd && isAdAvailable(false)) {
            showResumeAds()
        }
    }

    private fun showResumeAds() {
        val currentActivity = getCurrentActivity()
        if (this.appResumeAd != null && currentActivity != null && !AppPurchase.getInstance().isPurchased(currentActivity) && ProcessLifecycleOwner.get().lifecycle.currentState.isAtLeast(Lifecycle.State.STARTED)) {
            try {
                hideDialogLoading()
                showDialogLoading()
            } catch (e: Exception) {
                e.printStackTrace()
            }
            if (this.appResumeAd != null) {
                this.appResumeAd!!.fullScreenContentCallback = object : FullScreenContentCallback() {
                    override fun onAdDismissedFullScreenContent() {
                        appResumeAd = null
                        if (screenContentCallback != null && screenContentCallbackEnabled) {
                            screenContentCallback!!.onAdDismissedFullScreenContent()
                        }
                        isShowingAd = false
                        hideDialogLoading()
                    }

                    override fun onAdFailedToShowFullScreenContent(adError: AdError) {
                        AppLogger.e(TAG, "onAdFailedToShowFullScreenContent: " + adError.message)
                        if (screenContentCallback != null && screenContentCallbackEnabled) {
                            screenContentCallback!!.onAdFailedToShowFullScreenContent(adError)
                        }
                        if (!currentActivity.isDestroyed) {
                            AppLogger.d(TAG, "dismiss dialog loading ad open: ")
                            hideDialogLoading()
                        }
                        appResumeAd = null
                        isShowingAd = false
                        loadAppOpenResume()
                    }

                    override fun onAdShowedFullScreenContent() {
                        if (screenContentCallback != null && screenContentCallbackEnabled) {
                            screenContentCallback!!.onAdShowedFullScreenContent()
                        }
                        isShowingAd = true
                        appResumeAd = null
                        AppLogger.d(TAG, "onAdShowedFullScreenContent:")
                    }

                    override fun onAdClicked() {
                        super.onAdClicked()
                        AzLogEventManager.logClickAdsEvent(currentActivity, resumeAdId!!)
                        if (screenContentCallback != null) {
                            screenContentCallback!!.onAdClicked()
                        }
                    }

                    override fun onAdImpression() {
                        super.onAdImpression()
                        AzLogEventManager.onTrackImpression()
                        if (screenContentCallback != null) {
                            screenContentCallback!!.onAdImpression()
                        }
                    }
                }
                this.appResumeAd!!.show(currentActivity)
            }
        }
    }

    fun loadOpenAppAdSplash(activity: Activity, timeDelay: Long, timeOut: Long, adCallback: AdCallback) {
        this.isTimeout = false
        if (AppPurchase.getInstance().isPurchased(activity)) {
            adCallback.onNextAction()
            return
        }
        val startLoadAd = System.currentTimeMillis()
        val actionTimeOut = Runnable {
            this.isTimeout = true
            AppLogger.d(TAG, "getAdSplash time out")
            adCallback.onNextAction()
            isShowingAd = false
        }
        val handleTimeOut = Handler(Looper.getMainLooper())
        handleTimeOut.postDelayed(actionTimeOut, timeOut)
        val request = getAdRequest()
        AppOpenAd.load(activity, this.splashId!!, request, object : AppOpenAd.AppOpenAdLoadCallback() {
            override fun onAdFailedToLoad(loadAdError: LoadAdError) {
                super.onAdFailedToLoad(loadAdError)
                if (isTimeout) {
                    return
                }
                AppLogger.d(TAG, "onAdFailedToLoad: splash: " + loadAdError.message)
                adCallback.onNextAction()
                adCallback.onAdFailedToLoad(loadAdError)
                handleTimeOut.removeCallbacks(actionTimeOut)
            }

            override fun onAdLoaded(appOpenAd: AppOpenAd) {
                super.onAdLoaded(appOpenAd)
                if (isTimeout) {
                    return
                }
                AppLogger.d(TAG, "onAdLoaded: splash")
                handleTimeOut.removeCallbacks(actionTimeOut)
                splashAd = appOpenAd
                splashAd!!.setOnPaidEventListener { adValue ->
                    AzLogEventManager.logPaidAdImpression(activity, adValue, splashAd!!.adUnitId, splashAd!!.responseInfo, AdType.APP_OPEN)
                }
                val delayTimeLeft = System.currentTimeMillis() - startLoadAd
                val handler = Handler(Looper.getMainLooper())
                handler.postDelayed({ adCallback.onAdSplashReady() }, if (delayTimeLeft >= timeDelay) 0L else timeDelay - delayTimeLeft)
            }
        })
    }

    fun loadOpenAppAdSplashList(activity: Activity, timeDelay: Long, timeOut: Long, adCallback: AdCallback) {
        if (this.splashIdList == null || this.splashIdList!!.isEmpty()) {
            AppLogger.d(TAG, "loadOpenAppAdSplashList: input list is null or empty")
            adCallback.onNextAction()
            return
        }
        if (AppPurchase.getInstance().isPurchased(activity)) {
            AppLogger.d(TAG, "loadOpenAppAdSplashList: has been purchased")
            adCallback.onNextAction()
            return
        }
        AppLogger.d(TAG, "loadOpenAppAdSplashList: list_size = " + this.splashIdList!!.size)
        Handler(Looper.getMainLooper()).postDelayed({
            if (this.splashAd != null) {
                adCallback.onAdSplashReady()
            } else {
                this.isTimeDelay = true
                AppLogger.i(TAG, "loadOpenAppAdSplashList: time delay has been reached")
            }
        }, timeDelay)
        this.isTimeout = false
        this.rdTimeout = Runnable {
            adCallback.onNextAction()
            isShowingAd = false
            this.isTimeout = true
            AppLogger.i(TAG, "loadOpenAppAdSplashList: time out has been reached")
        }
        this.handlerTimeout = Handler(Looper.getMainLooper())
        this.handlerTimeout!!.postDelayed(this.rdTimeout!!, timeOut)
        loadNextOpenSplash(activity, this.splashIdList!!, 0, adCallback)
    }

    private fun loadNextOpenSplash(activity: Activity, listId: List<String>, index: Int, adCallback: AdCallback) {
        val request = getAdRequest()
        if (index >= listId.size) {
            AppLogger.e(TAG, "loadOpenAppAdSplashList: All ad IDs failed, list_size: " + listId.size)
            if (this.handlerTimeout != null && this.rdTimeout != null) {
                this.handlerTimeout!!.removeCallbacks(this.rdTimeout!!)
            }
            adCallback.onNextAction()
            return
        }
        AppOpenAd.load(activity, listId[index], request, object : AppOpenAd.AppOpenAdLoadCallback() {
            override fun onAdFailedToLoad(loadAdError: LoadAdError) {
                super.onAdFailedToLoad(loadAdError)
                AppLogger.d(TAG, "loadOpenAppAdSplashList onAdFailedToLoad: index: " + index + ", loadAdError: " + loadAdError.message)
                if (isTimeout) {
                    return
                }
                loadNextOpenSplash(activity, listId, index + 1, adCallback)
            }

            override fun onAdLoaded(appOpenAd: AppOpenAd) {
                super.onAdLoaded(appOpenAd)
                AppLogger.d(TAG, "loadOpenAppAdSplashList onAdLoaded, index: $index")
                if (isTimeout) {
                    return
                }
                handlerTimeout!!.removeCallbacks(rdTimeout!!)
                splashAd = appOpenAd
                splashAd!!.setOnPaidEventListener { adValue ->
                    AzLogEventManager.logPaidAdImpression(activity, adValue, splashAd!!.adUnitId, splashAd!!.responseInfo, AdType.APP_OPEN)
                }
                if (isTimeDelay) {
                    adCallback.onAdSplashReady()
                }
            }
        })
    }

    fun showAppOpenSplash(activity: Activity, adCallback: AdCallback) {
        if (this.splashAd == null) {
            AppLogger.d(TAG, "showAppOpenSplash: App Open Splash wasn't ready yet")
            adCallback.onNextAction()
        } else {
            val appOpenAd = this.splashAd!!
            showDialogLoadingSplash(activity)
            Handler(Looper.getMainLooper()).postDelayed({
                appOpenAd.fullScreenContentCallback = object : FullScreenContentCallback() {
                    override fun onAdDismissedFullScreenContent() {
                        adCallback.onAdClosed()
                        splashAd = null
                        isShowingAd = false
                        adCallback.onNextAction()
                        hideDialogLoadingSplash()
                    }

                    override fun onAdFailedToShowFullScreenContent(adError: AdError) {
                        AppLogger.e(TAG, "onAdFailedToShowFullScreenContent splash: " + adError.message)
                        adCallback.onAdFailedToShow(adError)
                        isShowingAd = false
                        adCallback.onNextAction()
                        hideDialogLoadingSplash()
                    }

                    override fun onAdShowedFullScreenContent() {
                        AppLogger.d(TAG, "onAdShowedFullScreenContent splash: ")
                        isShowingAd = true
                    }

                    override fun onAdClicked() {
                        super.onAdClicked()
                        AzLogEventManager.logClickAdsEvent(activity, splashId!!)
                        adCallback.onAdClicked()
                    }

                    override fun onAdImpression() {
                        super.onAdImpression()
                        AzLogEventManager.onTrackImpression()
                        adCallback.onAdImpression()
                    }
                }
                appOpenAd.show(activity)
            }, 800L)
        }
    }

    fun onCheckShowAppOpenSplashWhenFail(activity: Activity, callback: AdCallback, timeDelay: Int) {
        Handler(activity.mainLooper).postDelayed({
            if (this.splashAd != null && !isShowingAd()) {
                showAppOpenSplash(activity, object : AdCallback() {
                    override fun onNextAction() {
                        super.onNextAction()
                        callback.onNextAction()
                        splashAd = null
                    }

                    override fun onAdClosed() {
                        super.onAdClosed()
                        callback.onAdClosed()
                        splashAd = null
                    }

                    override fun onAdFailedToShow(adError: AdError?) {
                        super.onAdFailedToShow(adError)
                        callback.onAdFailedToShow(adError)
                        splashAd = null
                    }

                    override fun onAdImpression() {
                        super.onAdImpression()
                        callback.onAdImpression()
                        splashAd = null
                    }

                    override fun onAdClicked() {
                        super.onAdClicked()
                        callback.onAdClicked()
                    }
                })
            }
        }, timeDelay.toLong())
    }

    fun setAdResumePreShowListener(listener: AdResumePreShowListener?) {
        this.adResumePreShowListener = listener
    }

    private fun hideDialogLoading() {
        if (this.dialog != null && this.dialog!!.isShowing) {
            try {
                this.dialog!!.dismiss()
            } catch (e: Exception) {
                e.printStackTrace()
            }
            this.dialog = null
        }
    }

    private fun showDialogLoading() {
        try {
            val currentActivity = getCurrentActivity()
            if (this.dialog == null) {
                this.dialog = ResumeLoadingDialog(currentActivity!!)
            }
            this.dialog!!.show()
        } catch (exception: Exception) {
            exception.printStackTrace()
        }
    }

    private fun showDialogLoadingSplash(context: Context) {
        try {
            if (this.dialogSplash == null) {
                this.dialogSplash = PrepareLoadingAdsDialog(context)
            }
            this.dialogSplash!!.setCancelable(false)
            this.dialogSplash!!.show()
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    private fun hideDialogLoadingSplash() {
        Handler(Looper.getMainLooper()).postDelayed({
            if (this.dialogSplash != null && this.dialogSplash!!.isShowing) {
                try {
                    this.dialogSplash!!.dismiss()
                } catch (e: Exception) {
                    e.printStackTrace()
                }
                this.dialogSplash = null
            }
        }, 300L)
    }

    override fun onStart(owner: LifecycleOwner) {
        super<DefaultLifecycleObserver>.onStart(owner)
        val currentActivity = getCurrentActivity()
        if (!this.initialized) {
            AppLogger.d(TAG, "onResume: app not initialized")
            return
        }
        if (currentActivity == null) {
            AppLogger.d(TAG, "onResume: currentActivity is null")
            return
        }
        if (!this.isAppResumeEnabled) {
            AppLogger.d(TAG, "onResume: app resume is disabled")
            return
        }
        if (this.interstitialShowing) {
            AppLogger.d(TAG, "onResume: interstitial is showing")
            return
        }
        if (this.adResumeDisabledByClickAction) {
            AppLogger.d(TAG, "onResume:ad resume disable ad by action")
            this.adResumeDisabledByClickAction = false
            return
        }
        for (activity in this.disabledAppOpenList) {
            if (activity.name == currentActivity.javaClass.name) {
                AppLogger.d(TAG, "onResume: activity is disabled")
                return
            }
        }
        AppLogger.d(TAG, "onResume: show resume ads :" + currentActivity.javaClass.simpleName)
        if (this.adResumePreShowListener != null) {
            this.adResumePreShowListener!!.onPreShowAd()
        } else {
            showAdIfAvailable()
        }
    }

    override fun onStop(owner: LifecycleOwner) {
        super<DefaultLifecycleObserver>.onStop(owner)
        AppLogger.d(TAG, "onStop: app stop")
    }

    private fun getCurrentActivity(): Activity? {
        return try {
            this.currentActivityRef!!.get()
        } catch (e: Exception) {
            e.printStackTrace()
            null
        }
    }

    companion object {
        private const val TAG = "AppOpenManager"

        @Volatile
        private var INSTANCE: AppOpenManager? = null

        private var isShowingAd = false

        @JvmStatic
        @Synchronized
        fun getInstance(): AppOpenManager {
            if (INSTANCE == null) {
                INSTANCE = AppOpenManager()
            }
            return INSTANCE!!
        }
    }
}
