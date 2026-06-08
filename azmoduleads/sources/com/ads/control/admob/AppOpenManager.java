package com.ads.control.admob;

import android.app.Activity;
import android.app.Application;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ProcessLifecycleOwner;
import com.ads.control.billing.AppPurchase;
import com.ads.control.dialog.PrepareLoadingAdsDialog;
import com.ads.control.dialog.ResumeLoadingDialog;
import com.ads.control.event.AzLogEventManager;
import com.ads.control.funtion.AdCallback;
import com.ads.control.funtion.AdType;
import com.ads.control.listener.AdResumePreShowListener;
import com.ads.control.util.AppLogger;
import com.google.android.gms.ads.AdActivity;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.FullScreenContentCallback;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.appopen.AppOpenAd;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Objects;

/* loaded from: azmoduleads-1.2.6.aar:classes.jar:com/ads/control/admob/AppOpenManager.class */
public class AppOpenManager implements Application.ActivityLifecycleCallbacks, DefaultLifecycleObserver {
    private static final String TAG = "AppOpenManager";
    private static volatile AppOpenManager INSTANCE;
    private FullScreenContentCallback fullScreenContentCallback;
    private Handler handlerTimeout;
    private Runnable rdTimeout;
    private String appResumeAdId;
    private List<String> appResumeAdIdList;
    private String splashAdId;
    private List<String> splashAdIdList;
    private WeakReference<Activity> currentActivityRef;
    private Application myApplication;
    private static boolean isShowingAd = false;
    private AdResumePreShowListener adResumePreShowListener;
    private AppOpenAd appResumeAd = null;
    private AppOpenAd splashAd = null;
    private boolean isTimeout = false;
    boolean isTimeDelay = false;
    private long appResumeLoadTime = 0;
    private boolean isInitialized = false;
    private boolean isAppResumeEnabled = true;
    private boolean isInterstitialShowing = false;
    private boolean enableScreenContentCallback = false;
    private boolean disableAdResumeByClickAction = false;
    private boolean isLoadingAppResume = false;
    Dialog dialog = null;
    Dialog dialogSplash = null;
    private boolean isEnableList = false;
    private final List<Class<?>> disabledAppOpenList = new ArrayList();

    private AppOpenManager() {
    }

    public static synchronized AppOpenManager getInstance() {
        if (INSTANCE == null) {
            INSTANCE = new AppOpenManager();
        }
        return INSTANCE;
    }

    public void init(Application application, String appOpenAdId) {
        this.isInitialized = true;
        this.disableAdResumeByClickAction = false;
        this.myApplication = application;
        this.myApplication.registerActivityLifecycleCallbacks(this);
        ProcessLifecycleOwner.get().getLifecycle().addObserver(this);
        this.appResumeAdId = appOpenAdId;
        this.isEnableList = false;
    }

    public void init(Application application, List<String> appOpenAdIdList) {
        this.isInitialized = true;
        this.disableAdResumeByClickAction = false;
        this.myApplication = application;
        this.myApplication.registerActivityLifecycleCallbacks(this);
        ProcessLifecycleOwner.get().getLifecycle().addObserver(this);
        this.appResumeAdIdList = appOpenAdIdList;
        this.isEnableList = true;
    }

    public boolean isInitialized() {
        return this.isInitialized;
    }

    public void setInitialized(boolean initialized) {
        this.isInitialized = initialized;
    }

    public void setEnableScreenContentCallback(boolean enableScreenContentCallback) {
        this.enableScreenContentCallback = enableScreenContentCallback;
    }

    public boolean isInterstitialShowing() {
        return this.isInterstitialShowing;
    }

    public void setInterstitialShowing(boolean interstitialShowing) {
        this.isInterstitialShowing = interstitialShowing;
    }

    public void disableAdResumeByClickAction() {
        this.disableAdResumeByClickAction = true;
    }

    public boolean isShowingAd() {
        return isShowingAd;
    }

    public void disableAppResumeWithActivity(Class<?> activityClass) {
        AppLogger.INSTANCE.d(TAG, "disableAppResumeWithActivity: " + activityClass.getName());
        this.disabledAppOpenList.add(activityClass);
    }

    public void enableAppResumeWithActivity(Class<?> activityClass) {
        AppLogger.INSTANCE.d(TAG, "enableAppResumeWithActivity: " + activityClass.getName());
        this.disabledAppOpenList.remove(activityClass);
    }

    public void disableAppResume() {
        this.isAppResumeEnabled = false;
    }

    public void enableAppResume() {
        this.isAppResumeEnabled = true;
    }

    public void setAppResumeAdId(String appResumeAdId) {
        this.appResumeAdId = appResumeAdId;
    }

    public String getAppResumeAdId() {
        return this.appResumeAdId;
    }

    public void setAppResumeAdIdList(List<String> appResumeAdIdList) {
        this.appResumeAdIdList = appResumeAdIdList;
    }

    public List<String> getAppResumeAdIdList() {
        return this.appResumeAdIdList;
    }

    public void setSplashAdId(String id) {
        this.splashAdId = id;
    }

    public void setSplashAdIdList(List<String> ids) {
        this.splashAdIdList = ids;
    }

    public void setFullScreenContentCallback(FullScreenContentCallback callback) {
        this.fullScreenContentCallback = callback;
    }

    public void removeFullScreenContentCallback() {
        this.fullScreenContentCallback = null;
    }

    public void loadAppOpenResume() {
        if (this.isEnableList) {
            loadAppOpenResumeList();
            return;
        }
        AppLogger.INSTANCE.d(TAG, "loadAppOpenResume: ");
        if (isAdAvailable(false)) {
            return;
        }
        if (isShowingAd) {
            AppLogger.INSTANCE.d(TAG, "isShowingAd: ");
        } else if (this.isLoadingAppResume) {
            AppLogger.INSTANCE.d(TAG, "isLoadingAppResume: ");
        } else {
            this.isLoadingAppResume = true;
            AppOpenAd.load(this.myApplication, this.appResumeAdId, getAdRequest(), new AppOpenAd.AppOpenAdLoadCallback() { // from class: com.ads.control.admob.AppOpenManager.1
                public void onAdFailedToLoad(@NonNull LoadAdError loadAdError) {
                    super.onAdFailedToLoad(loadAdError);
                    AppOpenManager.this.isLoadingAppResume = false;
                    AppLogger.INSTANCE.e(AppOpenManager.TAG, "loadAppOpenResume onAdFailedToLoad: " + loadAdError.getMessage());
                }

                public void onAdLoaded(@NonNull AppOpenAd appOpenAd) {
                    super.onAdLoaded(appOpenAd);
                    AppOpenManager.this.isLoadingAppResume = false;
                    AppLogger.INSTANCE.d(AppOpenManager.TAG, "loadAppOpenResume onAdLoaded:");
                    appOpenAd.setOnPaidEventListener(adValue -> {
                        AzLogEventManager.logPaidAdImpression(AppOpenManager.this.myApplication.getApplicationContext(), adValue, appOpenAd.getAdUnitId(), appOpenAd.getResponseInfo(), AdType.APP_OPEN);
                    });
                    AppOpenManager.this.appResumeAd = appOpenAd;
                    AppOpenManager.this.appResumeLoadTime = new Date().getTime();
                }
            });
        }
    }

    private void loadAppOpenResumeList() {
        AppLogger.INSTANCE.d(TAG, "loadAppOpenResumeList :");
        if (isAdAvailable(false)) {
            return;
        }
        if (isShowingAd) {
            AppLogger.INSTANCE.d(TAG, "isShowingAd: ");
            return;
        }
        if (this.isLoadingAppResume) {
            AppLogger.INSTANCE.d(TAG, "isLoadingAppResume: ");
            return;
        }
        final int[] index = {0};
        this.isLoadingAppResume = true;
        AppOpenAd.AppOpenAdLoadCallback callback = new AppOpenAd.AppOpenAdLoadCallback() { // from class: com.ads.control.admob.AppOpenManager.2
            public void onAdFailedToLoad(@NonNull LoadAdError loadAdError) {
                super.onAdFailedToLoad(loadAdError);
                AppLogger.INSTANCE.e(AppOpenManager.TAG, "loadAppOpenResumeList onAdFailedToLoad: " + loadAdError.getMessage());
                if (index[0] < AppOpenManager.this.appResumeAdIdList.size() - 1) {
                    index[0] = index[0] + 1;
                    AppLogger.INSTANCE.d(AppOpenManager.TAG, "loadAppOpenResumeList: " + index[0] + " id: " + AppOpenManager.this.appResumeAdIdList.get(index[0]));
                    AppOpenAd.load(AppOpenManager.this.myApplication, AppOpenManager.this.appResumeAdIdList.get(index[0]), AppOpenManager.this.getAdRequest(), this);
                    return;
                }
                AppOpenManager.this.isLoadingAppResume = false;
            }

            public void onAdLoaded(@NonNull AppOpenAd appOpenAd) {
                super.onAdLoaded(appOpenAd);
                AppOpenManager.this.isLoadingAppResume = false;
                AppLogger.INSTANCE.d(AppOpenManager.TAG, "loadAppOpenResumeList: " + index[0] + " onAdLoaded: ");
                appOpenAd.setOnPaidEventListener(adValue -> {
                    AzLogEventManager.logPaidAdImpression(AppOpenManager.this.myApplication.getApplicationContext(), adValue, appOpenAd.getAdUnitId(), appOpenAd.getResponseInfo(), AdType.APP_OPEN);
                });
                AppOpenManager.this.appResumeAd = appOpenAd;
                AppOpenManager.this.appResumeLoadTime = new Date().getTime();
            }
        };
        AppLogger.INSTANCE.d(TAG, "loadAppOpenResumeList: " + index[0] + " id: " + this.appResumeAdIdList.get(index[0]));
        AppOpenAd.load(this.myApplication, this.appResumeAdIdList.get(index[0]), getAdRequest(), callback);
    }

    private AdRequest getAdRequest() {
        return new AdRequest.Builder().build();
    }

    private boolean wasLoadTimeLessThanNHoursAgo(long loadTime) {
        long dateDifference = new Date().getTime() - loadTime;
        return dateDifference < 3600000 * 4;
    }

    public boolean isAdAvailable(boolean isSplash) {
        long loadTime = isSplash ? 0L : this.appResumeLoadTime;
        boolean isFresh = wasLoadTimeLessThanNHoursAgo(loadTime);
        boolean hasAd = isSplash ? this.splashAd != null : this.appResumeAd != null;
        boolean available = hasAd && isFresh;
        AppLogger.INSTANCE.d(TAG, String.format("isAdAvailable [hasAd=%b, isFresh=%b] => %b", Boolean.valueOf(hasAd), Boolean.valueOf(isFresh), Boolean.valueOf(available)));
        return available;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(@NonNull Activity activity, Bundle savedInstanceState) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(@NonNull Activity activity) {
        this.currentActivityRef = new WeakReference<>(activity);
        AppLogger.INSTANCE.d(TAG, "onActivityStarted: " + activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(@NonNull Activity activity) {
        this.currentActivityRef = new WeakReference<>(activity);
        AppLogger.INSTANCE.d(TAG, "onActivityResumed: " + activity);
        if (!activity.getClass().getName().equals(AdActivity.class.getName())) {
            loadAppOpenResume();
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(@NonNull Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(@NonNull Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(@NonNull Activity activity, @NonNull Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(@NonNull Activity activity) {
        try {
            this.currentActivityRef.clear();
            AppLogger.INSTANCE.d(TAG, "onActivityDestroyed: clear " + this.currentActivityRef.get());
            this.currentActivityRef = null;
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void showAdIfAvailable() {
        Activity currentActivity = getCurrentActivity();
        if (currentActivity == null || AppPurchase.getInstance().isPurchased(currentActivity)) {
            if (this.fullScreenContentCallback != null && this.enableScreenContentCallback) {
                this.fullScreenContentCallback.onAdDismissedFullScreenContent();
                return;
            }
            return;
        }
        AppLogger.INSTANCE.d(TAG, "showAdIfAvailable: " + ProcessLifecycleOwner.get().getLifecycle().getCurrentState());
        if (!ProcessLifecycleOwner.get().getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.STARTED)) {
            AppLogger.INSTANCE.d(TAG, "showAdIfAvailable: return");
            if (this.fullScreenContentCallback != null && this.enableScreenContentCallback) {
                this.fullScreenContentCallback.onAdDismissedFullScreenContent();
                return;
            }
            return;
        }
        if (!isShowingAd && isAdAvailable(false)) {
            showResumeAds();
        }
    }

    private void showResumeAds() {
        final Activity currentActivity = getCurrentActivity();
        if (this.appResumeAd != null && currentActivity != null && !AppPurchase.getInstance().isPurchased(currentActivity) && ProcessLifecycleOwner.get().getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.STARTED)) {
            try {
                hideDialogLoading();
                showDialogLoading();
            } catch (Exception e) {
                e.printStackTrace();
            }
            if (this.appResumeAd != null) {
                this.appResumeAd.setFullScreenContentCallback(new FullScreenContentCallback() { // from class: com.ads.control.admob.AppOpenManager.3
                    public void onAdDismissedFullScreenContent() {
                        AppOpenManager.this.appResumeAd = null;
                        if (AppOpenManager.this.fullScreenContentCallback != null && AppOpenManager.this.enableScreenContentCallback) {
                            AppOpenManager.this.fullScreenContentCallback.onAdDismissedFullScreenContent();
                        }
                        AppOpenManager.isShowingAd = false;
                        AppOpenManager.this.hideDialogLoading();
                    }

                    public void onAdFailedToShowFullScreenContent(@NonNull AdError adError) {
                        AppLogger.INSTANCE.e(AppOpenManager.TAG, "onAdFailedToShowFullScreenContent: " + adError.getMessage());
                        if (AppOpenManager.this.fullScreenContentCallback != null && AppOpenManager.this.enableScreenContentCallback) {
                            AppOpenManager.this.fullScreenContentCallback.onAdFailedToShowFullScreenContent(adError);
                        }
                        if (!currentActivity.isDestroyed()) {
                            AppLogger.INSTANCE.d(AppOpenManager.TAG, "dismiss dialog loading ad open: ");
                            AppOpenManager.this.hideDialogLoading();
                        }
                        AppOpenManager.this.appResumeAd = null;
                        AppOpenManager.isShowingAd = false;
                        AppOpenManager.this.loadAppOpenResume();
                    }

                    public void onAdShowedFullScreenContent() {
                        if (AppOpenManager.this.fullScreenContentCallback != null && AppOpenManager.this.enableScreenContentCallback) {
                            AppOpenManager.this.fullScreenContentCallback.onAdShowedFullScreenContent();
                        }
                        AppOpenManager.isShowingAd = true;
                        AppOpenManager.this.appResumeAd = null;
                        AppLogger.INSTANCE.d(AppOpenManager.TAG, "onAdShowedFullScreenContent:");
                    }

                    public void onAdClicked() {
                        super.onAdClicked();
                        AzLogEventManager.logClickAdsEvent(currentActivity, AppOpenManager.this.appResumeAdId);
                        if (AppOpenManager.this.fullScreenContentCallback != null) {
                            AppOpenManager.this.fullScreenContentCallback.onAdClicked();
                        }
                    }

                    public void onAdImpression() {
                        super.onAdImpression();
                        AzLogEventManager.onTrackImpression();
                        if (AppOpenManager.this.fullScreenContentCallback != null) {
                            AppOpenManager.this.fullScreenContentCallback.onAdImpression();
                        }
                    }
                });
                this.appResumeAd.show(currentActivity);
            }
        }
    }

    public void loadOpenAppAdSplash(final Activity activity, final long timeDelay, long timeOut, final AdCallback adCallback) {
        this.isTimeout = false;
        if (AppPurchase.getInstance().isPurchased(activity)) {
            adCallback.onNextAction();
            return;
        }
        final long startLoadAd = System.currentTimeMillis();
        final Runnable actionTimeOut = () -> {
            this.isTimeout = true;
            AppLogger.INSTANCE.d(TAG, "getAdSplash time out");
            adCallback.onNextAction();
            isShowingAd = false;
        };
        final Handler handleTimeOut = new Handler(Looper.getMainLooper());
        handleTimeOut.postDelayed(actionTimeOut, timeOut);
        AdRequest request = getAdRequest();
        AppOpenAd.load(activity, this.splashAdId, request, new AppOpenAd.AppOpenAdLoadCallback() { // from class: com.ads.control.admob.AppOpenManager.4
            public void onAdFailedToLoad(@NonNull LoadAdError loadAdError) {
                super.onAdFailedToLoad(loadAdError);
                if (AppOpenManager.this.isTimeout) {
                    return;
                }
                AppLogger.INSTANCE.d(AppOpenManager.TAG, "onAdFailedToLoad: splash: " + loadAdError.getMessage());
                adCallback.onNextAction();
                adCallback.onAdFailedToLoad(loadAdError);
                handleTimeOut.removeCallbacks(actionTimeOut);
            }

            public void onAdLoaded(@NonNull AppOpenAd appOpenAd) {
                super.onAdLoaded(appOpenAd);
                if (AppOpenManager.this.isTimeout) {
                    return;
                }
                AppLogger.INSTANCE.d(AppOpenManager.TAG, "onAdLoaded: splash");
                handleTimeOut.removeCallbacks(actionTimeOut);
                AppOpenManager.this.splashAd = appOpenAd;
                AppOpenAd appOpenAd2 = AppOpenManager.this.splashAd;
                Activity activity2 = activity;
                appOpenAd2.setOnPaidEventListener(adValue -> {
                    AzLogEventManager.logPaidAdImpression(activity2, adValue, AppOpenManager.this.splashAd.getAdUnitId(), AppOpenManager.this.splashAd.getResponseInfo(), AdType.APP_OPEN);
                });
                long delayTimeLeft = System.currentTimeMillis() - startLoadAd;
                Handler handler = new Handler(Looper.getMainLooper());
                AdCallback adCallback2 = adCallback;
                Objects.requireNonNull(adCallback2);
                handler.postDelayed(adCallback2::onAdSplashReady, delayTimeLeft >= timeDelay ? 0L : timeDelay - delayTimeLeft);
            }
        });
    }

    public void loadOpenAppAdSplashList(Activity activity, long timeDelay, long timeOut, AdCallback adCallback) {
        if (this.splashAdIdList == null || this.splashAdIdList.isEmpty()) {
            AppLogger.INSTANCE.d(TAG, "loadOpenAppAdSplashList: input list is null or empty");
            adCallback.onNextAction();
            return;
        }
        if (AppPurchase.getInstance().isPurchased(activity)) {
            AppLogger.INSTANCE.d(TAG, "loadOpenAppAdSplashList: has been purchased");
            adCallback.onNextAction();
            return;
        }
        AppLogger.INSTANCE.d(TAG, "loadOpenAppAdSplashList: list_size = " + this.splashAdIdList.size());
        new Handler(Looper.getMainLooper()).postDelayed(() -> {
            if (this.splashAd != null) {
                adCallback.onAdSplashReady();
            } else {
                this.isTimeDelay = true;
                AppLogger.INSTANCE.i(TAG, "loadOpenAppAdSplashList: time delay has been reached");
            }
        }, timeDelay);
        this.isTimeout = false;
        this.rdTimeout = () -> {
            adCallback.onNextAction();
            isShowingAd = false;
            this.isTimeout = true;
            AppLogger.INSTANCE.i(TAG, "loadOpenAppAdSplashList: time out has been reached");
        };
        this.handlerTimeout = new Handler(Looper.getMainLooper());
        this.handlerTimeout.postDelayed(this.rdTimeout, timeOut);
        loadNextOpenSplash(activity, this.splashAdIdList, 0, adCallback);
    }

    private void loadNextOpenSplash(final Activity activity, final List<String> listId, final int index, final AdCallback adCallback) {
        AdRequest request = getAdRequest();
        if (index >= listId.size()) {
            AppLogger.INSTANCE.e(TAG, "loadOpenAppAdSplashList: All ad IDs failed, list_size: " + listId.size());
            if (this.handlerTimeout != null && this.rdTimeout != null) {
                this.handlerTimeout.removeCallbacks(this.rdTimeout);
            }
            adCallback.onNextAction();
            return;
        }
        AppOpenAd.load(activity, listId.get(index), request, new AppOpenAd.AppOpenAdLoadCallback() { // from class: com.ads.control.admob.AppOpenManager.5
            public void onAdFailedToLoad(@NonNull LoadAdError loadAdError) {
                super.onAdFailedToLoad(loadAdError);
                AppLogger.INSTANCE.d(AppOpenManager.TAG, "loadOpenAppAdSplashList onAdFailedToLoad: index: " + index + ", loadAdError: " + loadAdError.getMessage());
                if (AppOpenManager.this.isTimeout) {
                    return;
                }
                AppOpenManager.this.loadNextOpenSplash(activity, listId, index + 1, adCallback);
            }

            public void onAdLoaded(@NonNull AppOpenAd appOpenAd) {
                super.onAdLoaded(appOpenAd);
                AppLogger.INSTANCE.d(AppOpenManager.TAG, "loadOpenAppAdSplashList onAdLoaded, index: " + index);
                if (AppOpenManager.this.isTimeout) {
                    return;
                }
                AppOpenManager.this.handlerTimeout.removeCallbacks(AppOpenManager.this.rdTimeout);
                AppOpenManager.this.splashAd = appOpenAd;
                AppOpenAd appOpenAd2 = AppOpenManager.this.splashAd;
                Activity activity2 = activity;
                appOpenAd2.setOnPaidEventListener(adValue -> {
                    AzLogEventManager.logPaidAdImpression(activity2, adValue, AppOpenManager.this.splashAd.getAdUnitId(), AppOpenManager.this.splashAd.getResponseInfo(), AdType.APP_OPEN);
                });
                if (AppOpenManager.this.isTimeDelay) {
                    adCallback.onAdSplashReady();
                }
            }
        });
    }

    public void showAppOpenSplash(Activity activity, AdCallback adCallback) {
        if (this.splashAd == null) {
            AppLogger.INSTANCE.d(TAG, "showAppOpenSplash: App Open Splash wasn't ready yet");
            adCallback.onNextAction();
        } else {
            AppOpenAd appOpenAd = this.splashAd;
            showDialogLoadingSplash(activity);
            new Handler(Looper.getMainLooper()).postDelayed(() -> {
                appOpenAd.setFullScreenContentCallback(new FullScreenContentCallback() { // from class: com.ads.control.admob.AppOpenManager.6
                    public void onAdDismissedFullScreenContent() {
                        adCallback.onAdClosed();
                        AppOpenManager.this.splashAd = null;
                        AppOpenManager.isShowingAd = false;
                        adCallback.onNextAction();
                        AppOpenManager.this.hideDialogLoadingSplash();
                    }

                    public void onAdFailedToShowFullScreenContent(@NonNull AdError adError) {
                        AppLogger.INSTANCE.e(AppOpenManager.TAG, "onAdFailedToShowFullScreenContent splash: " + adError.getMessage());
                        adCallback.onAdFailedToShow(adError);
                        AppOpenManager.isShowingAd = false;
                        adCallback.onNextAction();
                        AppOpenManager.this.hideDialogLoadingSplash();
                    }

                    public void onAdShowedFullScreenContent() {
                        AppLogger.INSTANCE.d(AppOpenManager.TAG, "onAdShowedFullScreenContent splash: ");
                        AppOpenManager.isShowingAd = true;
                    }

                    public void onAdClicked() {
                        super.onAdClicked();
                        AzLogEventManager.logClickAdsEvent(activity, AppOpenManager.this.splashAdId);
                        adCallback.onAdClicked();
                    }

                    public void onAdImpression() {
                        super.onAdImpression();
                        AzLogEventManager.onTrackImpression();
                        adCallback.onAdImpression();
                    }
                });
                appOpenAd.show(activity);
            }, 800L);
        }
    }

    public void onCheckShowAppOpenSplashWhenFail(Activity activity, AdCallback callback, int timeDelay) {
        new Handler(activity.getMainLooper()).postDelayed(() -> {
            if (this.splashAd != null && !isShowingAd()) {
                showAppOpenSplash(activity, new AdCallback() { // from class: com.ads.control.admob.AppOpenManager.7
                    @Override // com.ads.control.funtion.AdCallback
                    public void onNextAction() {
                        super.onNextAction();
                        callback.onNextAction();
                        AppOpenManager.this.splashAd = null;
                    }

                    @Override // com.ads.control.funtion.AdCallback
                    public void onAdClosed() {
                        super.onAdClosed();
                        callback.onAdClosed();
                        AppOpenManager.this.splashAd = null;
                    }

                    @Override // com.ads.control.funtion.AdCallback
                    public void onAdFailedToShow(@Nullable AdError adError) {
                        super.onAdFailedToShow(adError);
                        callback.onAdFailedToShow(adError);
                        AppOpenManager.this.splashAd = null;
                    }

                    @Override // com.ads.control.funtion.AdCallback
                    public void onAdImpression() {
                        super.onAdImpression();
                        callback.onAdImpression();
                        AppOpenManager.this.splashAd = null;
                    }

                    @Override // com.ads.control.funtion.AdCallback
                    public void onAdClicked() {
                        super.onAdClicked();
                        callback.onAdClicked();
                    }
                });
            }
        }, timeDelay);
    }

    public void setAdResumePreShowListener(AdResumePreShowListener listener) {
        this.adResumePreShowListener = listener;
    }

    private void hideDialogLoading() {
        if (this.dialog != null && this.dialog.isShowing()) {
            try {
                this.dialog.dismiss();
            } catch (Exception e) {
                e.printStackTrace();
            }
            this.dialog = null;
        }
    }

    private void showDialogLoading() {
        try {
            Activity currentActivity = getCurrentActivity();
            if (this.dialog == null) {
                this.dialog = new ResumeLoadingDialog(currentActivity);
            }
            this.dialog.show();
        } catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    private void showDialogLoadingSplash(Context context) {
        try {
            if (this.dialogSplash == null) {
                this.dialogSplash = new PrepareLoadingAdsDialog(context);
            }
            this.dialogSplash.setCancelable(false);
            this.dialogSplash.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void hideDialogLoadingSplash() {
        new Handler(Looper.getMainLooper()).postDelayed(() -> {
            if (this.dialogSplash != null && this.dialogSplash.isShowing()) {
                try {
                    this.dialogSplash.dismiss();
                } catch (Exception e) {
                    e.printStackTrace();
                }
                this.dialogSplash = null;
            }
        }, 300L);
    }

    public void onStart(@NonNull LifecycleOwner owner) {
        super.onStart(owner);
        Activity currentActivity = getCurrentActivity();
        if (!this.isInitialized) {
            AppLogger.INSTANCE.d(TAG, "onResume: app not initialized");
            return;
        }
        if (currentActivity == null) {
            AppLogger.INSTANCE.d(TAG, "onResume: currentActivity is null");
            return;
        }
        if (!this.isAppResumeEnabled) {
            AppLogger.INSTANCE.d(TAG, "onResume: app resume is disabled");
            return;
        }
        if (this.isInterstitialShowing) {
            AppLogger.INSTANCE.d(TAG, "onResume: interstitial is showing");
            return;
        }
        if (this.disableAdResumeByClickAction) {
            AppLogger.INSTANCE.d(TAG, "onResume:ad resume disable ad by action");
            this.disableAdResumeByClickAction = false;
            return;
        }
        for (Class<?> activity : this.disabledAppOpenList) {
            if (activity.getName().equals(currentActivity.getClass().getName())) {
                AppLogger.INSTANCE.d(TAG, "onResume: activity is disabled");
                return;
            }
        }
        AppLogger.INSTANCE.d(TAG, "onResume: show resume ads :" + currentActivity.getClass().getSimpleName());
        if (this.adResumePreShowListener != null) {
            this.adResumePreShowListener.onPreShowAd();
        } else {
            showAdIfAvailable();
        }
    }

    public void onStop(@NonNull LifecycleOwner owner) {
        super.onStop(owner);
        AppLogger.INSTANCE.d(TAG, "onStop: app stop");
    }

    @Nullable
    private Activity getCurrentActivity() {
        try {
            return this.currentActivityRef.get();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
