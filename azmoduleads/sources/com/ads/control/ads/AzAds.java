package com.ads.control.ads;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.adjust.sdk.Adjust;
import com.adjust.sdk.AdjustConfig;
import com.adjust.sdk.LogLevel;
import com.ads.control.R;
import com.ads.control.admob.Admob;
import com.ads.control.admob.AppOpenManager;
import com.ads.control.ads.wrapper.ApAdError;
import com.ads.control.ads.wrapper.ApInterstitialAd;
import com.ads.control.ads.wrapper.ApNativeAd;
import com.ads.control.ads.wrapper.ApRewardAd;
import com.ads.control.ads.wrapper.ApRewardItem;
import com.ads.control.billing.AppPurchase;
import com.ads.control.config.AzAdCode;
import com.ads.control.config.AzAdConfig;
import com.ads.control.config.TaichiConfig;
import com.ads.control.event.AzAppsflyer;
import com.ads.control.event.AzTaichi;
import com.ads.control.funtion.AdCallback;
import com.ads.control.funtion.RewardCallback;
import com.ads.control.helper.adnative.preload.AdUnitTagger;
import com.ads.control.util.AppLogger;
import com.ads.control.util.AppUtil;
import com.ads.control.util.SharePreferenceUtils;
import com.facebook.shimmer.ShimmerFrameLayout;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.AdView;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.ResponseInfo;
import com.google.android.gms.ads.interstitial.InterstitialAd;
import com.google.android.gms.ads.nativead.NativeAd;
import com.google.android.gms.ads.nativead.NativeAdView;
import com.google.android.gms.ads.rewarded.RewardItem;
import com.google.android.gms.ads.rewarded.RewardedAd;
import com.google.android.gms.ads.rewardedinterstitial.RewardedInterstitialAd;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import org.jetbrains.annotations.NotNull;

/* loaded from: azmoduleads-1.2.6.aar:classes.jar:com/ads/control/ads/AzAds.class */
public class AzAds {
    public static final String TAG_ADJUST = "AzAdjust";
    public static final String TAG = "AzAds";
    private static volatile AzAds INSTANCE;
    private static final Handler MAIN = new Handler(Looper.getMainLooper());
    private AzAdConfig adConfig;
    private AzInitCallback initCallback;
    private Application application;
    private Boolean initAdSuccess = false;
    private Boolean showMessageForTester = false;
    private final AtomicBoolean isMobileAdsInitializeCalled = new AtomicBoolean(false);

    public static AzAds getInstance() {
        if (INSTANCE == null) {
            synchronized (AzAds.class) {
                if (INSTANCE == null) {
                    INSTANCE = new AzAds();
                }
            }
        }
        return INSTANCE;
    }

    public void init(Application application, AzAdConfig adConfig) {
        if (adConfig == null) {
            throw new RuntimeException("cant not set AzAdConfig null");
        }
        this.application = application;
        this.adConfig = adConfig;
        AppUtil.VARIANT_DEV = adConfig.isVariantDev();
        AppLogger.INSTANCE.i(TAG, "Config variant dev: " + AppUtil.VARIANT_DEV);
        setupAppsflyer(application);
        setupAdjust(adConfig.isVariantDev(), adConfig.getAdjustConfig().getAdjustToken(), adConfig.getAdjustConfig().getFbAppId());
        setupTaichi(adConfig.getTaichiConfig());
    }

    private void setupTaichi(TaichiConfig taichiConfig) {
        if (taichiConfig == null) {
            return;
        }
        AzTaichi.configure(taichiConfig.isEnableTaichi(), taichiConfig.getDay2ImpressionThreshold(), taichiConfig.getRevenueThresholdUsd());
        AppLogger.INSTANCE.i(TAG, "setupTaichi: enabled=" + taichiConfig.isEnableTaichi() + ", day2Threshold=" + taichiConfig.getDay2ImpressionThreshold());
    }

    public void initAdsNetwork() {
        if (this.isMobileAdsInitializeCalled.getAndSet(true)) {
            return;
        }
        AppLogger.INSTANCE.d(TAG, "initAdsNetwork");
        Admob.getInstance().init(this.application, this.adConfig.getListDeviceTest());
        if (this.adConfig.isEnableAdResume().booleanValue()) {
            if (this.adConfig.getListIdAdResume() != null && !this.adConfig.getListIdAdResume().isEmpty()) {
                AppOpenManager.getInstance().init(this.adConfig.getApplication(), this.adConfig.getListIdAdResume());
            } else if (this.adConfig.getIdAdResume() != null && !this.adConfig.getIdAdResume().isEmpty()) {
                AppOpenManager.getInstance().init(this.adConfig.getApplication(), this.adConfig.getIdAdResume());
            }
        }
        this.initAdSuccess = true;
        if (this.initCallback != null) {
            this.initCallback.initAdSuccess();
        }
    }

    private void setupAppsflyer(Application context) {
        if (this.adConfig.isEnableAppsflyer()) {
            AppLogger.INSTANCE.i(TAG, "init appsflyer: ");
            AzAppsflyer.enableAppsflyer = true;
            AzAppsflyer.getInstance().init(context, this.adConfig.getAppsflyerConfig().getAppsflyerToken(), this.adConfig.isVariantDev().booleanValue());
        }
    }

    public void setInitCallback(AzInitCallback initCallback) {
        this.initCallback = initCallback;
        if (this.initAdSuccess.booleanValue()) {
            initCallback.initAdSuccess();
        }
    }

    private void setupAdjust(Boolean buildDebug, String adjustToken, String fbAppId) {
        if (this.adConfig.getAdjustConfig() == null || !this.adConfig.getAdjustConfig().getEnableAdjust().booleanValue()) {
            return;
        }
        String environment = buildDebug.booleanValue() ? "sandbox" : AzAdConfig.ENVIRONMENT_PRODUCTION;
        AppLogger.INSTANCE.i(TAG_ADJUST, "setupAdjust: " + environment);
        AdjustConfig config = new AdjustConfig(this.adConfig.getApplication(), adjustToken, environment);
        config.setLogLevel(LogLevel.VERBOSE);
        config.setOnAttributionChangedListener(attribution -> {
            AppLogger.INSTANCE.d(TAG_ADJUST, "Attribution callback called!");
            AppLogger.INSTANCE.d(TAG_ADJUST, "Attribution: " + attribution.toString());
        });
        config.setOnEventTrackingSucceededListener(adjustEventSuccess -> {
            AppLogger.INSTANCE.d(TAG_ADJUST, "Event success callback called!");
            AppLogger.INSTANCE.d(TAG_ADJUST, "Event success data: " + adjustEventSuccess.toString());
        });
        config.setOnEventTrackingFailedListener(adjustEventFailure -> {
            AppLogger.INSTANCE.d(TAG_ADJUST, "Event failure callback called!");
            AppLogger.INSTANCE.d(TAG_ADJUST, "Event failure data: " + adjustEventFailure.toString());
        });
        config.setOnSessionTrackingSucceededListener(adjustSessionSuccess -> {
            AppLogger.INSTANCE.d(TAG_ADJUST, "Session success callback called!");
            AppLogger.INSTANCE.d(TAG_ADJUST, "Session success data: " + adjustSessionSuccess.toString());
        });
        config.setOnSessionTrackingFailedListener(adjustSessionFailure -> {
            AppLogger.INSTANCE.d(TAG_ADJUST, "Session failure callback called!");
            AppLogger.INSTANCE.d(TAG_ADJUST, "Session failure data: " + adjustSessionFailure.toString());
        });
        config.enableSendingInBackground();
        config.setFbAppId(fbAppId);
        Adjust.initSdk(config);
        this.adConfig.getApplication().registerActivityLifecycleCallbacks(new AdjustLifecycleCallbacks());
    }

    /* loaded from: azmoduleads-1.2.6.aar:classes.jar:com/ads/control/ads/AzAds$AdjustLifecycleCallbacks.class */
    private static final class AdjustLifecycleCallbacks implements Application.ActivityLifecycleCallbacks {
        private AdjustLifecycleCallbacks() {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(@NonNull Activity activity) {
            Adjust.onResume();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(@NonNull Activity activity) {
            Adjust.onPause();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(@NonNull Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(@NonNull Activity activity, @NonNull Bundle outState) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(@NonNull Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(@NonNull Activity activity, Bundle savedInstanceState) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(@NonNull Activity activity) {
        }
    }

    public AzAdConfig getAdConfig() {
        return this.adConfig;
    }

    public void loadBanner(Activity mActivity, String id) {
        Admob.getInstance().loadBanner(mActivity, id);
    }

    public void loadBanner(Activity mActivity, String id, final AzAdCallback adCallback) {
        Admob.getInstance().loadBanner(mActivity, id, new AdCallback() { // from class: com.ads.control.ads.AzAds.1
            @Override // com.ads.control.funtion.AdCallback
            public void onAdLoaded() {
                super.onAdLoaded();
                adCallback.onAdLoaded();
            }

            @Override // com.ads.control.funtion.AdCallback
            public void onAdClicked() {
                super.onAdClicked();
                adCallback.onAdClicked();
            }

            @Override // com.ads.control.funtion.AdCallback
            public void onAdFailedToLoad(@Nullable LoadAdError i) {
                super.onAdFailedToLoad(i);
                adCallback.onAdFailedToLoad(new ApAdError(i));
            }

            @Override // com.ads.control.funtion.AdCallback
            public void onAdImpression() {
                super.onAdImpression();
                adCallback.onAdImpression();
            }
        });
    }

    public void loadCollapsibleBanner(Activity activity, String id, String gravity, AdCallback adCallback) {
        Admob.getInstance().loadCollapsibleBanner(activity, id, gravity, adCallback);
    }

    public void loadBannerFragment(Activity mActivity, String id, View rootView) {
        Admob.getInstance().loadBannerFragment(mActivity, id, rootView);
    }

    public void loadBannerFragment(Activity mActivity, String id, View rootView, AdCallback adCallback) {
        Admob.getInstance().loadBannerFragment(mActivity, id, rootView, adCallback);
    }

    public void requestLoadBanner(Activity activity, @NotNull String idBannerAd, String collapsibleGravity, AdCallback adCallback) {
        Admob.getInstance().requestLoadBanner(activity, idBannerAd, collapsibleGravity, adCallback, false);
    }

    public void requestLoadBanner(Activity activity, @NotNull String idBannerAd, String collapsibleGravity, Boolean useInlineAdaptive, int maxHeight, AdCallback adCallback) {
        Admob.getInstance().requestLoadBanner(activity, idBannerAd, collapsibleGravity, useInlineAdaptive, maxHeight, adCallback);
    }

    public void requestLoadBanner(Activity activity, @NotNull String idBannerAd, String collapsibleGravity, Boolean useInlineAdaptive, int maxHeight, Boolean useLargeAnchored, AdCallback adCallback) {
        Admob.getInstance().requestLoadBanner(activity, idBannerAd, collapsibleGravity, useInlineAdaptive, maxHeight, useLargeAnchored, adCallback);
    }

    public void loadBannerList(final Activity activity, final List<String> listId, final String collapsibleGravity, final AdCallback adCallback) {
        if (listId == null || listId.isEmpty()) {
            adCallback.onAdFailedToLoad(new LoadAdError(AzAdCode.LOAD_FAIL, "list id is null or empty", "", (AdError) null, (ResponseInfo) null));
            return;
        }
        final int[] index = {0};
        AdCallback callback = new AdCallback() { // from class: com.ads.control.ads.AzAds.2
            @Override // com.ads.control.funtion.AdCallback
            public void onAdFailedToLoad(@Nullable LoadAdError loadAdError) {
                super.onAdFailedToLoad(loadAdError);
                AppLogger.INSTANCE.e(AzAds.TAG, "onAdFailedToLoad id=" + ((String) listId.get(index[0])) + " msg=" + (loadAdError != null ? loadAdError.getMessage() : "null"));
                if (activity.isFinishing() || activity.isDestroyed()) {
                    adCallback.onAdFailedToLoad(loadAdError);
                } else {
                    if (index[0] < listId.size() - 1) {
                        index[0] = index[0] + 1;
                        AppLogger.INSTANCE.d(AzAds.TAG, "loadBannerList index=" + index[0] + " id=" + ((String) listId.get(index[0])));
                        Admob.getInstance().requestLoadBanner(activity, (String) listId.get(index[0]), collapsibleGravity, this, false);
                        return;
                    }
                    adCallback.onAdFailedToLoad(loadAdError);
                }
            }

            @Override // com.ads.control.funtion.AdCallback
            public void onBannerLoaded(AdView adView) {
                super.onBannerLoaded(adView);
                if (adCallback != null) {
                    adCallback.onBannerLoaded(adView);
                }
            }

            @Override // com.ads.control.funtion.AdCallback
            public void onAdClicked() {
                super.onAdClicked();
                if (adCallback != null) {
                    adCallback.onAdClicked();
                }
            }

            @Override // com.ads.control.funtion.AdCallback
            public void onAdImpression() {
                super.onAdImpression();
                if (adCallback != null) {
                    adCallback.onAdImpression();
                }
            }
        };
        AppLogger.INSTANCE.d(TAG, "loadBannerList index=0 id=" + listId.get(0));
        Admob.getInstance().requestLoadBanner(activity, listId.get(index[0]), collapsibleGravity, callback, false);
    }

    public void loadBannerList(Activity activity, List<String> listId, String collapsibleGravity, Boolean useInlineAdaptive, int maxHeight, AdCallback adCallback) {
        loadBannerList(activity, listId, collapsibleGravity, useInlineAdaptive, maxHeight, true, adCallback);
    }

    public void loadBannerList(final Activity activity, final List<String> listId, final String collapsibleGravity, final Boolean useInlineAdaptive, final int maxHeight, final Boolean useLargeAnchored, final AdCallback adCallback) {
        if (listId == null || listId.isEmpty()) {
            adCallback.onAdFailedToLoad(new LoadAdError(AzAdCode.LOAD_FAIL, "list id is null or empty", "", (AdError) null, (ResponseInfo) null));
            return;
        }
        final int[] index = {0};
        AdCallback callback = new AdCallback() { // from class: com.ads.control.ads.AzAds.3
            @Override // com.ads.control.funtion.AdCallback
            public void onAdFailedToLoad(@Nullable LoadAdError loadAdError) {
                super.onAdFailedToLoad(loadAdError);
                AppLogger.INSTANCE.e(AzAds.TAG, "onAdFailedToLoad id=" + ((String) listId.get(index[0])) + " msg=" + (loadAdError != null ? loadAdError.getMessage() : "null"));
                if (activity.isFinishing() || activity.isDestroyed()) {
                    adCallback.onAdFailedToLoad(loadAdError);
                } else {
                    if (index[0] < listId.size() - 1) {
                        index[0] = index[0] + 1;
                        AppLogger.INSTANCE.d(AzAds.TAG, "loadBannerList index=" + index[0] + " id=" + ((String) listId.get(index[0])));
                        Admob.getInstance().requestLoadBanner(activity, (String) listId.get(index[0]), collapsibleGravity, useInlineAdaptive, maxHeight, useLargeAnchored, this);
                        return;
                    }
                    adCallback.onAdFailedToLoad(loadAdError);
                }
            }

            @Override // com.ads.control.funtion.AdCallback
            public void onBannerLoaded(AdView adView) {
                super.onBannerLoaded(adView);
                if (adCallback != null) {
                    adCallback.onBannerLoaded(adView);
                }
            }

            @Override // com.ads.control.funtion.AdCallback
            public void onAdClicked() {
                super.onAdClicked();
                if (adCallback != null) {
                    adCallback.onAdClicked();
                }
            }

            @Override // com.ads.control.funtion.AdCallback
            public void onAdImpression() {
                super.onAdImpression();
                if (adCallback != null) {
                    adCallback.onAdImpression();
                }
            }
        };
        AppLogger.INSTANCE.d(TAG, "loadBannerList index=0 id=" + listId.get(0));
        Admob.getInstance().requestLoadBanner(activity, listId.get(index[0]), collapsibleGravity, useInlineAdaptive, maxHeight, useLargeAnchored, callback);
    }

    public void populateUnifiedBannerAdView(Activity mActivity, AdView adView, FrameLayout adContainer) {
        Admob.getInstance().populateUnifiedBannerAdView(mActivity, adView, adContainer);
    }

    public void loadCollapsibleBannerFragment(Activity mActivity, String id, View rootView, String gravity, AdCallback adCallback) {
        Admob.getInstance().loadCollapsibleBannerFragment(mActivity, id, rootView, gravity, adCallback);
    }

    public void loadSplashInterstitialAds(Context context, String id, long timeOut, long timeDelay, final AzAdCallback adListener) {
        Admob.getInstance().loadSplashInterstitialAds(context, id, timeOut, timeDelay, new AdCallback() { // from class: com.ads.control.ads.AzAds.4
            @Override // com.ads.control.funtion.AdCallback
            public void onAdClosed() {
                super.onAdClosed();
                adListener.onAdClosed();
            }

            @Override // com.ads.control.funtion.AdCallback
            public void onNextAction() {
                super.onNextAction();
                adListener.onNextAction();
            }

            @Override // com.ads.control.funtion.AdCallback
            public void onAdFailedToLoad(@Nullable LoadAdError i) {
                super.onAdFailedToLoad(i);
                adListener.onAdFailedToLoad(new ApAdError(i));
            }

            @Override // com.ads.control.funtion.AdCallback
            public void onAdFailedToShow(@Nullable AdError adError) {
                super.onAdFailedToShow(adError);
                adListener.onAdFailedToShow(new ApAdError(adError));
            }

            @Override // com.ads.control.funtion.AdCallback
            public void onAdLoaded() {
                super.onAdLoaded();
                adListener.onAdLoaded();
            }

            @Override // com.ads.control.funtion.AdCallback
            public void onAdSplashReady() {
                super.onAdSplashReady();
                adListener.onAdSplashReady();
            }

            @Override // com.ads.control.funtion.AdCallback
            public void onAdClicked() {
                super.onAdClicked();
                if (adListener != null) {
                    adListener.onAdClicked();
                }
            }
        });
    }

    public void loadSplashListAds(Context context, List<String> listId, long timeOut, long timeDelay, AzAdCallback adListener) {
        Admob.getInstance().loadSplashListAds(context, listId, timeOut, timeDelay, adListener);
    }

    public void loadNativeList(Context context, List<String> listId, int layoutCustomNative, AzAdCallback adCallback) {
        if (listId == null || listId.isEmpty()) {
            adCallback.onAdFailedToLoad(new ApAdError("list id is null or empty"));
            return;
        }
        Context appCtx = context.getApplicationContext();
        AtomicBoolean done = new AtomicBoolean(false);
        AppLogger.INSTANCE.d(TAG, "loadNativeList start id=" + listId.get(0));
        loadNativeNextAd(appCtx, listId, 0, layoutCustomNative, adCallback, done);
    }

    private void loadNativeNextAd(final Context context, final List<String> listId, final int pos, final int layoutCustomNative, final AzAdCallback finalCallback, final AtomicBoolean done) {
        final String adUnit = listId.get(pos);
        loadNativeAdResultCallback(context, adUnit, layoutCustomNative, new AzAdCallback() { // from class: com.ads.control.ads.AzAds.5
            @Override // com.ads.control.ads.AzAdCallback
            public void onNativeAdLoaded(@NonNull ApNativeAd nativeAd) {
                super.onNativeAdLoaded(nativeAd);
                if (done.get()) {
                    return;
                }
                try {
                    AdUnitTagger.INSTANCE.tag(nativeAd, adUnit);
                } catch (Throwable t) {
                    AppLogger.INSTANCE.w(AzAds.TAG, "loadNativeList Tag fail: " + t.getMessage());
                }
                AppLogger.INSTANCE.d(AzAds.TAG, "loadNativeList onNativeAdLoaded id=" + adUnit);
                finalCallback.onNativeAdLoaded(nativeAd);
                done.set(true);
            }

            @Override // com.ads.control.ads.AzAdCallback
            public void onAdFailedToLoad(@Nullable ApAdError adError) {
                super.onAdFailedToLoad(adError);
                if (done.get()) {
                    return;
                }
                AppLogger.INSTANCE.e(AzAds.TAG, "loadNativeList onAdFailedToLoad id=" + adUnit + " err=" + (adError != null ? adError.getMessage() : "null"));
                int next = pos + 1;
                if (next < listId.size()) {
                    AppLogger.INSTANCE.d(AzAds.TAG, "loadNativeList try next id=" + ((String) listId.get(next)));
                    AzAds.this.loadNativeNextAd(context, listId, next, layoutCustomNative, finalCallback, done);
                } else {
                    if (done.getAndSet(true)) {
                        return;
                    }
                    finalCallback.onAdFailedToLoad(adError);
                }
            }

            @Override // com.ads.control.ads.AzAdCallback
            public void onAdImpression() {
                super.onAdImpression();
                finalCallback.onAdImpression();
            }

            @Override // com.ads.control.ads.AzAdCallback
            public void onAdClicked() {
                super.onAdClicked();
                finalCallback.onAdClicked();
            }
        });
    }

    public void loadNativeListTimeOut(Context context, List<String> listId, List<Long> timeOutPerId, int layoutCustomNative, AzAdCallback adCallback) {
        if (listId == null || listId.isEmpty()) {
            adCallback.onAdFailedToLoad(new ApAdError("list id is null or empty"));
            return;
        }
        ArrayList<String> safeIds = new ArrayList<>(listId);
        Context appCtx = context.getApplicationContext();
        AtomicBoolean done = new AtomicBoolean(false);
        if (timeOutPerId != null && timeOutPerId.size() != safeIds.size()) {
            AppLogger.INSTANCE.w(TAG, "loadNativeListTimeOut timeOut size != listId size. Will apply timeOut[0] for overflow indices.");
        }
        AppLogger.INSTANCE.d(TAG, "loadNativeListTimeOut start id=" + safeIds.get(0));
        loadNativeNextAd(appCtx, safeIds, timeOutPerId, 0, layoutCustomNative, adCallback, done);
    }

    private void loadNativeNextAd(final Context context, final List<String> listId, @Nullable final List<Long> timeOutPerId, final int pos, final int layoutCustomNative, final AzAdCallback finalCallback, final AtomicBoolean done) {
        if (done.get()) {
            return;
        }
        final String adUnit = listId.get(pos);
        long perAttemptTimeout = resolveTimeoutMs(timeOutPerId, pos);
        final long startMs = SystemClock.uptimeMillis();
        final AtomicBoolean abandoned = new AtomicBoolean(false);
        final Runnable timeoutTask = () -> {
            if (done.get() || abandoned.get()) {
                return;
            }
            abandoned.set(true);
            long elapsed = SystemClock.uptimeMillis() - startMs;
            AppLogger.INSTANCE.e(TAG, "loadNativeListTimeOut TIMEOUT id=" + adUnit + " after " + elapsed + "ms (limit=" + perAttemptTimeout + "ms)");
            int next = pos + 1;
            if (next < listId.size()) {
                AppLogger.INSTANCE.d(TAG, "loadNativeListTimeOut try next (timeout) id=" + ((String) listId.get(next)));
                loadNativeNextAd(context, listId, timeOutPerId, next, layoutCustomNative, finalCallback, done);
            } else {
                if (done.getAndSet(true)) {
                    return;
                }
                finalCallback.onAdFailedToLoad(new ApAdError("timeout on last id after " + elapsed + "ms"));
            }
        };
        MAIN.postDelayed(timeoutTask, perAttemptTimeout);
        loadNativeAdResultCallback(context, adUnit, layoutCustomNative, new AzAdCallback() { // from class: com.ads.control.ads.AzAds.6
            @Override // com.ads.control.ads.AzAdCallback
            public void onNativeAdLoaded(@NonNull ApNativeAd nativeAd) {
                super.onNativeAdLoaded(nativeAd);
                if (done.get() || abandoned.get()) {
                    return;
                }
                AzAds.MAIN.removeCallbacks(timeoutTask);
                try {
                    AdUnitTagger.INSTANCE.tag(nativeAd, adUnit);
                } catch (Throwable t) {
                    AppLogger.INSTANCE.w(AzAds.TAG, "loadNativeListTimeOut Tag fail: " + t.getMessage());
                }
                long elapsed = SystemClock.uptimeMillis() - startMs;
                AppLogger.INSTANCE.d(AzAds.TAG, "loadNativeListTimeOut onNativeAdLoaded id=" + adUnit + " in " + elapsed + "ms");
                finalCallback.onNativeAdLoaded(nativeAd);
                done.set(true);
            }

            @Override // com.ads.control.ads.AzAdCallback
            public void onAdFailedToLoad(@Nullable ApAdError adError) {
                super.onAdFailedToLoad(adError);
                if (done.get() || abandoned.get()) {
                    return;
                }
                AzAds.MAIN.removeCallbacks(timeoutTask);
                long elapsed = SystemClock.uptimeMillis() - startMs;
                AppLogger.INSTANCE.e(AzAds.TAG, "loadNativeListTimeOut onAdFailedToLoad id=" + adUnit + " err=" + (adError != null ? adError.getMessage() : "null") + " in " + elapsed + "ms");
                int next = pos + 1;
                if (next < listId.size()) {
                    AppLogger.INSTANCE.d(AzAds.TAG, "loadNativeListTimeOut try next id=" + ((String) listId.get(next)));
                    AzAds.this.loadNativeNextAd(context, listId, timeOutPerId, next, layoutCustomNative, finalCallback, done);
                } else {
                    if (done.getAndSet(true)) {
                        return;
                    }
                    finalCallback.onAdFailedToLoad(adError);
                }
            }

            @Override // com.ads.control.ads.AzAdCallback
            public void onAdImpression() {
                super.onAdImpression();
                if (!abandoned.get()) {
                    finalCallback.onAdImpression();
                }
            }

            @Override // com.ads.control.ads.AzAdCallback
            public void onAdClicked() {
                super.onAdClicked();
                if (!abandoned.get()) {
                    finalCallback.onAdClicked();
                }
            }
        });
    }

    private long resolveTimeoutMs(@Nullable List<Long> timeOutPerId, int pos) {
        if (timeOutPerId == null || timeOutPerId.isEmpty()) {
            return 5000L;
        }
        Long t = pos < timeOutPerId.size() ? timeOutPerId.get(pos) : timeOutPerId.get(0);
        if (t == null || t.longValue() <= 0) {
            return 5000L;
        }
        return t.longValue();
    }

    public void onShowSplash(Activity activity, final AzAdCallback adListener) {
        Admob.getInstance().onShowSplash(activity, new AdCallback() { // from class: com.ads.control.ads.AzAds.7
            @Override // com.ads.control.funtion.AdCallback
            public void onAdFailedToShow(@Nullable AdError adError) {
                super.onAdFailedToShow(adError);
                adListener.onAdFailedToShow(new ApAdError(adError));
            }

            @Override // com.ads.control.funtion.AdCallback
            public void onAdClosed() {
                super.onAdClosed();
                adListener.onAdClosed();
            }

            @Override // com.ads.control.funtion.AdCallback
            public void onNextAction() {
                super.onNextAction();
                adListener.onNextAction();
            }

            @Override // com.ads.control.funtion.AdCallback
            public void onAdImpression() {
                super.onAdImpression();
                adListener.onAdImpression();
            }

            @Override // com.ads.control.funtion.AdCallback
            public void onAdClicked() {
                super.onAdClicked();
                adListener.onAdClicked();
            }
        });
    }

    public void onCheckShowSplashWhenFail(Activity activity, final AzAdCallback callback, int timeDelay) {
        Admob.getInstance().onCheckShowSplashWhenFail(activity, new AdCallback() { // from class: com.ads.control.ads.AzAds.8
            @Override // com.ads.control.funtion.AdCallback
            public void onNextAction() {
                super.onAdClosed();
                callback.onNextAction();
            }

            @Override // com.ads.control.funtion.AdCallback
            public void onAdFailedToShow(@Nullable AdError adError) {
                super.onAdFailedToShow(adError);
                callback.onAdFailedToShow(new ApAdError(adError));
            }

            @Override // com.ads.control.funtion.AdCallback
            public void onAdClosed() {
                super.onAdClosed();
                callback.onAdClosed();
            }

            @Override // com.ads.control.funtion.AdCallback
            public void onAdImpression() {
                super.onAdImpression();
                callback.onAdImpression();
            }
        }, timeDelay);
    }

    public void getInterstitialAds(Context context, String id, @NonNull final AzAdCallback adListener) {
        Admob.getInstance().getInterstitialAds(context, id, new AdCallback() { // from class: com.ads.control.ads.AzAds.9
            @Override // com.ads.control.funtion.AdCallback
            public void onInterstitialLoad(@Nullable InterstitialAd interstitialAd) {
                super.onInterstitialLoad(interstitialAd);
                AppLogger.INSTANCE.d(AzAds.TAG, "Admob onInterstitialLoad");
                adListener.onInterstitialLoad(new ApInterstitialAd(interstitialAd));
            }

            @Override // com.ads.control.funtion.AdCallback
            public void onAdFailedToLoad(@Nullable LoadAdError i) {
                super.onAdFailedToLoad(i);
                adListener.onAdFailedToLoad(new ApAdError(i));
            }

            @Override // com.ads.control.funtion.AdCallback
            public void onAdFailedToShow(@Nullable AdError adError) {
                super.onAdFailedToShow(adError);
                adListener.onAdFailedToShow(new ApAdError(adError));
            }
        });
    }

    public void getInterstitialAdsList(final Context context, final List<String> listId, @NonNull final AzAdCallback adListener) {
        if (listId == null || listId.isEmpty()) {
            adListener.onAdFailedToLoad(new ApAdError("list id is null or empty"));
            return;
        }
        final int[] index = {0};
        AdCallback adCallback = new AdCallback() { // from class: com.ads.control.ads.AzAds.10
            @Override // com.ads.control.funtion.AdCallback
            public void onInterstitialLoad(@Nullable InterstitialAd interstitialAd) {
                super.onInterstitialLoad(interstitialAd);
                AppLogger.INSTANCE.d(AzAds.TAG, "loadInterstitialList onInterstitialLoad: ");
                adListener.onInterstitialLoad(new ApInterstitialAd(interstitialAd));
            }

            @Override // com.ads.control.funtion.AdCallback
            public void onAdFailedToLoad(@Nullable LoadAdError loadAdError) {
                super.onAdFailedToLoad(loadAdError);
                AppLogger.INSTANCE.e(AzAds.TAG, "loadInterstitialList onAdFailedToLoad: " + (loadAdError != null ? loadAdError.getMessage() : null));
                if (index[0] < listId.size() - 1) {
                    index[0] = index[0] + 1;
                    AppLogger.INSTANCE.d(AzAds.TAG, "loadInterstitialList: " + index[0] + " id: " + ((String) listId.get(index[0])));
                    Admob.getInstance().getInterstitialAds(context, (String) listId.get(index[0]), this);
                    return;
                }
                adListener.onAdFailedToLoad(new ApAdError(loadAdError));
            }
        };
        AppLogger.INSTANCE.d(TAG, "loadInterstitialList: " + index[0] + " id: " + listId.get(index[0]));
        Admob.getInstance().getInterstitialAds(context, listId.get(index[0]), adCallback);
    }

    public void forceShowInterstitial(Activity activity, ApInterstitialAd mInterstitialAd, AzAdCallback callback) {
        forceShowInterstitial(activity, mInterstitialAd, callback, false);
    }

    public void forceShowInterstitial(@NonNull final Activity activity, final ApInterstitialAd mInterstitialAd, @NonNull final AzAdCallback callback, final boolean shouldReloadAds) {
        if (System.currentTimeMillis() - SharePreferenceUtils.getLastImpressionInterstitialTime(activity) < getInstance().adConfig.getIntervalInterstitialAd() * 1000) {
            AppLogger.INSTANCE.i(TAG, "forceShowInterstitial: ignore by interval impression interstitial time");
            callback.onNextAction();
        } else if (mInterstitialAd == null || mInterstitialAd.isNotReady()) {
            AppLogger.INSTANCE.e(TAG, "forceShowInterstitial: ApInterstitialAd is not ready");
            callback.onNextAction();
        } else {
            AdCallback adCallback = new AdCallback() { // from class: com.ads.control.ads.AzAds.11
                @Override // com.ads.control.funtion.AdCallback
                public void onAdClosed() {
                    super.onAdClosed();
                    AppLogger.INSTANCE.d(AzAds.TAG, "onAdClosed: ");
                    callback.onAdClosed();
                    if (shouldReloadAds) {
                        Admob.getInstance().getInterstitialAds(activity, mInterstitialAd.getInterstitialAd().getAdUnitId(), new AdCallback() { // from class: com.ads.control.ads.AzAds.11.1
                            @Override // com.ads.control.funtion.AdCallback
                            public void onInterstitialLoad(@Nullable InterstitialAd interstitialAd) {
                                super.onInterstitialLoad(interstitialAd);
                                AppLogger.INSTANCE.d(AzAds.TAG, "Admob shouldReloadAds success");
                                mInterstitialAd.setInterstitialAd(interstitialAd);
                                callback.onInterstitialLoad(mInterstitialAd);
                            }

                            @Override // com.ads.control.funtion.AdCallback
                            public void onAdFailedToLoad(@Nullable LoadAdError i) {
                                super.onAdFailedToLoad(i);
                                mInterstitialAd.setInterstitialAd(null);
                                callback.onAdFailedToLoad(new ApAdError(i));
                            }

                            @Override // com.ads.control.funtion.AdCallback
                            public void onAdFailedToShow(@Nullable AdError adError) {
                                super.onAdFailedToShow(adError);
                                callback.onAdFailedToShow(new ApAdError(adError));
                            }
                        });
                    } else {
                        mInterstitialAd.setInterstitialAd(null);
                    }
                }

                @Override // com.ads.control.funtion.AdCallback
                public void onNextAction() {
                    super.onNextAction();
                    AppLogger.INSTANCE.d(AzAds.TAG, "onNextAction: ");
                    callback.onNextAction();
                }

                @Override // com.ads.control.funtion.AdCallback
                public void onAdFailedToShow(@Nullable AdError adError) {
                    super.onAdFailedToShow(adError);
                    AppLogger.INSTANCE.d(AzAds.TAG, "onAdFailedToShow: ");
                    callback.onAdFailedToShow(new ApAdError(adError));
                    if (shouldReloadAds) {
                        Admob.getInstance().getInterstitialAds(activity, mInterstitialAd.getInterstitialAd().getAdUnitId(), new AdCallback() { // from class: com.ads.control.ads.AzAds.11.2
                            @Override // com.ads.control.funtion.AdCallback
                            public void onInterstitialLoad(@Nullable InterstitialAd interstitialAd) {
                                super.onInterstitialLoad(interstitialAd);
                                AppLogger.INSTANCE.d(AzAds.TAG, "Admob shouldReloadAds success");
                                mInterstitialAd.setInterstitialAd(interstitialAd);
                                callback.onInterstitialLoad(mInterstitialAd);
                            }

                            @Override // com.ads.control.funtion.AdCallback
                            public void onAdFailedToLoad(@Nullable LoadAdError i) {
                                super.onAdFailedToLoad(i);
                                callback.onAdFailedToLoad(new ApAdError(i));
                            }

                            @Override // com.ads.control.funtion.AdCallback
                            public void onAdFailedToShow(@Nullable AdError adError2) {
                                super.onAdFailedToShow(adError2);
                                callback.onAdFailedToShow(new ApAdError(adError2));
                            }
                        });
                    } else {
                        mInterstitialAd.setInterstitialAd(null);
                    }
                }

                @Override // com.ads.control.funtion.AdCallback
                public void onAdClicked() {
                    super.onAdClicked();
                    callback.onAdClicked();
                }

                @Override // com.ads.control.funtion.AdCallback
                public void onInterstitialShow() {
                    super.onInterstitialShow();
                    callback.onInterstitialShow();
                }

                @Override // com.ads.control.funtion.AdCallback
                public void onAdImpression() {
                    super.onAdImpression();
                    callback.onAdImpression();
                }
            };
            Admob.getInstance().forceShowInterstitial(activity, mInterstitialAd.getInterstitialAd(), adCallback);
        }
    }

    public void showInterstitialAdByTimes(final Activity activity, final ApInterstitialAd mInterstitialAd, final AzAdCallback callback, final boolean shouldReloadAds) {
        if (mInterstitialAd.isNotReady()) {
            AppLogger.INSTANCE.e(TAG, "forceShowInterstitial: ApInterstitialAd is not ready");
            callback.onAdFailedToShow(new ApAdError("ApInterstitialAd is not ready"));
        } else {
            AdCallback adCallback = new AdCallback() { // from class: com.ads.control.ads.AzAds.12
                @Override // com.ads.control.funtion.AdCallback
                public void onAdClosed() {
                    super.onAdClosed();
                    AppLogger.INSTANCE.d(AzAds.TAG, "onAdClosed: ");
                    callback.onAdClosed();
                    if (shouldReloadAds) {
                        Admob.getInstance().getInterstitialAds(activity, mInterstitialAd.getInterstitialAd().getAdUnitId(), new AdCallback() { // from class: com.ads.control.ads.AzAds.12.1
                            @Override // com.ads.control.funtion.AdCallback
                            public void onInterstitialLoad(@Nullable InterstitialAd interstitialAd) {
                                super.onInterstitialLoad(interstitialAd);
                                AppLogger.INSTANCE.d(AzAds.TAG, "Admob shouldReloadAds success");
                                mInterstitialAd.setInterstitialAd(interstitialAd);
                                callback.onInterstitialLoad(mInterstitialAd);
                            }

                            @Override // com.ads.control.funtion.AdCallback
                            public void onAdFailedToLoad(@Nullable LoadAdError i) {
                                super.onAdFailedToLoad(i);
                                mInterstitialAd.setInterstitialAd(null);
                                callback.onAdFailedToLoad(new ApAdError(i));
                            }

                            @Override // com.ads.control.funtion.AdCallback
                            public void onAdFailedToShow(@Nullable AdError adError) {
                                super.onAdFailedToShow(adError);
                                callback.onAdFailedToShow(new ApAdError(adError));
                            }
                        });
                    } else {
                        mInterstitialAd.setInterstitialAd(null);
                    }
                }

                @Override // com.ads.control.funtion.AdCallback
                public void onNextAction() {
                    super.onNextAction();
                    AppLogger.INSTANCE.d(AzAds.TAG, "onNextAction: ");
                    callback.onNextAction();
                }

                @Override // com.ads.control.funtion.AdCallback
                public void onAdFailedToShow(@Nullable AdError adError) {
                    super.onAdFailedToShow(adError);
                    AppLogger.INSTANCE.d(AzAds.TAG, "onAdFailedToShow: ");
                    callback.onAdFailedToShow(new ApAdError(adError));
                    if (shouldReloadAds) {
                        Admob.getInstance().getInterstitialAds(activity, mInterstitialAd.getInterstitialAd().getAdUnitId(), new AdCallback() { // from class: com.ads.control.ads.AzAds.12.2
                            @Override // com.ads.control.funtion.AdCallback
                            public void onInterstitialLoad(@Nullable InterstitialAd interstitialAd) {
                                super.onInterstitialLoad(interstitialAd);
                                AppLogger.INSTANCE.d(AzAds.TAG, "Admob shouldReloadAds success");
                                mInterstitialAd.setInterstitialAd(interstitialAd);
                                callback.onInterstitialLoad(mInterstitialAd);
                            }

                            @Override // com.ads.control.funtion.AdCallback
                            public void onAdFailedToLoad(@Nullable LoadAdError i) {
                                super.onAdFailedToLoad(i);
                                callback.onAdFailedToLoad(new ApAdError(i));
                            }

                            @Override // com.ads.control.funtion.AdCallback
                            public void onAdFailedToShow(@Nullable AdError adError2) {
                                super.onAdFailedToShow(adError2);
                                callback.onAdFailedToShow(new ApAdError(adError2));
                            }
                        });
                    } else {
                        mInterstitialAd.setInterstitialAd(null);
                    }
                }

                @Override // com.ads.control.funtion.AdCallback
                public void onAdClicked() {
                    super.onAdClicked();
                    if (callback != null) {
                        callback.onAdClicked();
                    }
                }

                @Override // com.ads.control.funtion.AdCallback
                public void onInterstitialShow() {
                    super.onInterstitialShow();
                    if (callback != null) {
                        callback.onInterstitialShow();
                    }
                }
            };
            Admob.getInstance().showInterstitialAdByTimes(activity, mInterstitialAd.getInterstitialAd(), adCallback);
        }
    }

    public void loadNativeAd(final Activity activity, String id, final int layoutCustomNative) {
        final FrameLayout adPlaceHolder = (FrameLayout) activity.findViewById(R.id.fl_adplaceholder);
        final ShimmerFrameLayout containerShimmerLoading = activity.findViewById(R.id.shimmer_container_native);
        if (AppPurchase.getInstance().isPurchased()) {
            if (containerShimmerLoading != null) {
                containerShimmerLoading.stopShimmer();
                containerShimmerLoading.setVisibility(8);
                return;
            }
            return;
        }
        Admob.getInstance().loadNativeAd(activity, id, new AdCallback() { // from class: com.ads.control.ads.AzAds.13
            @Override // com.ads.control.funtion.AdCallback
            public void onUnifiedNativeAdLoaded(@NonNull NativeAd unifiedNativeAd) {
                super.onUnifiedNativeAdLoaded(unifiedNativeAd);
                AzAds.this.populateNativeAdView(activity, new ApNativeAd(layoutCustomNative, unifiedNativeAd), adPlaceHolder, containerShimmerLoading);
            }

            @Override // com.ads.control.funtion.AdCallback
            public void onAdFailedToLoad(@Nullable LoadAdError i) {
                super.onAdFailedToLoad(i);
                AppLogger.INSTANCE.e(AzAds.TAG, "onAdFailedToLoad : NativeAd");
            }
        });
    }

    public void loadNativeAd(final Activity activity, String id, final int layoutCustomNative, final FrameLayout adPlaceHolder, final ShimmerFrameLayout containerShimmerLoading) {
        Admob.getInstance().loadNativeAd(activity, id, new AdCallback() { // from class: com.ads.control.ads.AzAds.14
            @Override // com.ads.control.funtion.AdCallback
            public void onUnifiedNativeAdLoaded(@NonNull NativeAd unifiedNativeAd) {
                super.onUnifiedNativeAdLoaded(unifiedNativeAd);
                AzAds.this.populateNativeAdView(activity, new ApNativeAd(layoutCustomNative, unifiedNativeAd), adPlaceHolder, containerShimmerLoading);
            }

            @Override // com.ads.control.funtion.AdCallback
            public void onAdFailedToLoad(@Nullable LoadAdError i) {
                super.onAdFailedToLoad(i);
                AppLogger.INSTANCE.e(AzAds.TAG, "onAdFailedToLoad : NativeAd");
            }
        });
    }

    public void loadNativeAd(final Activity activity, String id, final int layoutCustomNative, final FrameLayout adPlaceHolder, final ShimmerFrameLayout containerShimmerLoading, final AzAdCallback callback) {
        Admob.getInstance().loadNativeAd(activity, id, new AdCallback() { // from class: com.ads.control.ads.AzAds.15
            @Override // com.ads.control.funtion.AdCallback
            public void onUnifiedNativeAdLoaded(@NonNull NativeAd unifiedNativeAd) {
                super.onUnifiedNativeAdLoaded(unifiedNativeAd);
                callback.onNativeAdLoaded(new ApNativeAd(layoutCustomNative, unifiedNativeAd));
                AzAds.this.populateNativeAdView(activity, new ApNativeAd(layoutCustomNative, unifiedNativeAd), adPlaceHolder, containerShimmerLoading);
            }

            @Override // com.ads.control.funtion.AdCallback
            public void onAdImpression() {
                super.onAdImpression();
                callback.onAdImpression();
            }

            @Override // com.ads.control.funtion.AdCallback
            public void onAdFailedToLoad(@Nullable LoadAdError i) {
                super.onAdFailedToLoad(i);
                callback.onAdFailedToLoad(new ApAdError(i));
            }

            @Override // com.ads.control.funtion.AdCallback
            public void onAdFailedToShow(@Nullable AdError adError) {
                super.onAdFailedToShow(adError);
                callback.onAdFailedToShow(new ApAdError(adError));
            }

            @Override // com.ads.control.funtion.AdCallback
            public void onAdClicked() {
                super.onAdClicked();
                callback.onAdClicked();
            }
        });
    }

    public void loadNativeAdResultCallback(Context context, String id, final int layoutCustomNative, final AzAdCallback callback) {
        Context appCtx = context.getApplicationContext();
        Admob.getInstance().loadNativeAd(appCtx, id, new AdCallback() { // from class: com.ads.control.ads.AzAds.16
            @Override // com.ads.control.funtion.AdCallback
            public void onUnifiedNativeAdLoaded(@NonNull NativeAd unifiedNativeAd) {
                super.onUnifiedNativeAdLoaded(unifiedNativeAd);
                callback.onNativeAdLoaded(new ApNativeAd(layoutCustomNative, unifiedNativeAd));
            }

            @Override // com.ads.control.funtion.AdCallback
            public void onAdFailedToLoad(@Nullable LoadAdError i) {
                super.onAdFailedToLoad(i);
                callback.onAdFailedToLoad(new ApAdError(i));
            }

            @Override // com.ads.control.funtion.AdCallback
            public void onAdFailedToShow(@Nullable AdError adError) {
                super.onAdFailedToShow(adError);
                callback.onAdFailedToShow(new ApAdError(adError));
            }

            @Override // com.ads.control.funtion.AdCallback
            public void onAdClicked() {
                super.onAdClicked();
                callback.onAdClicked();
            }

            @Override // com.ads.control.funtion.AdCallback
            public void onAdImpression() {
                super.onAdImpression();
                callback.onAdImpression();
            }
        });
    }

    public void loadNativeAdResultCallback(Activity activity, String id, final int layoutCustomNative, final AzAdCallback callback, int maxNumberOfAds) {
        Admob.getInstance().loadNativeAd(activity, id, new AdCallback() { // from class: com.ads.control.ads.AzAds.17
            @Override // com.ads.control.funtion.AdCallback
            public void onUnifiedNativeAdLoaded(@NonNull NativeAd unifiedNativeAd) {
                super.onUnifiedNativeAdLoaded(unifiedNativeAd);
                callback.onNativeAdLoaded(new ApNativeAd(layoutCustomNative, unifiedNativeAd));
            }

            @Override // com.ads.control.funtion.AdCallback
            public void onAdFailedToLoad(@Nullable LoadAdError i) {
                super.onAdFailedToLoad(i);
                callback.onAdFailedToLoad(new ApAdError(i));
            }

            @Override // com.ads.control.funtion.AdCallback
            public void onAdFailedToShow(@Nullable AdError adError) {
                super.onAdFailedToShow(adError);
                callback.onAdFailedToShow(new ApAdError(adError));
            }

            @Override // com.ads.control.funtion.AdCallback
            public void onAdClicked() {
                super.onAdClicked();
                callback.onAdClicked();
            }

            @Override // com.ads.control.funtion.AdCallback
            public void onAdImpression() {
                super.onAdImpression();
                callback.onAdImpression();
            }
        }, maxNumberOfAds);
    }

    public void populateNativeAdView(Activity activity, ApNativeAd apNativeAd, FrameLayout adPlaceHolder, ShimmerFrameLayout containerShimmerLoading) {
        if (apNativeAd.getAdmobNativeAd() == null && apNativeAd.getNativeView() == null) {
            containerShimmerLoading.setVisibility(8);
            AppLogger.INSTANCE.e(TAG, "populateNativeAdView failed : native is not loaded ");
            return;
        }
        NativeAdView adView = LayoutInflater.from(activity).inflate(apNativeAd.getLayoutCustomNative(), (ViewGroup) null);
        containerShimmerLoading.stopShimmer();
        containerShimmerLoading.setVisibility(8);
        adPlaceHolder.setVisibility(0);
        Admob.getInstance().populateUnifiedNativeAdView(apNativeAd.getAdmobNativeAd(), adView);
        adPlaceHolder.removeAllViews();
        adPlaceHolder.addView(adView);
    }

    public void loadRewardAd(Activity activity, String id, final AzAdCallback callback) {
        Admob.getInstance().initRewardAds(activity, id, new AdCallback() { // from class: com.ads.control.ads.AzAds.18
            @Override // com.ads.control.funtion.AdCallback
            public void onRewardAdLoaded(RewardedAd rewardedAd) {
                super.onRewardAdLoaded(rewardedAd);
                callback.onRewardAdLoaded(new ApRewardAd(rewardedAd));
            }

            @Override // com.ads.control.funtion.AdCallback
            public void onAdFailedToLoad(@Nullable LoadAdError error) {
                super.onAdFailedToLoad(error);
                callback.onAdFailedToLoad(new ApAdError(error));
            }
        });
    }

    public void loadRewardAdList(final Activity activity, final List<String> listId, final AzAdCallback azAdCallback) {
        if (listId == null || listId.isEmpty()) {
            azAdCallback.onAdFailedToLoad(new ApAdError("list id is null or empty"));
            return;
        }
        final int[] index = {0};
        AdCallback adCallback = new AdCallback() { // from class: com.ads.control.ads.AzAds.19
            @Override // com.ads.control.funtion.AdCallback
            public void onRewardAdLoaded(RewardedAd rewardedAd) {
                super.onRewardAdLoaded(rewardedAd);
                AppLogger.INSTANCE.d(AzAds.TAG, "getRewardAdList onRewardAdLoaded: ");
                azAdCallback.onRewardAdLoaded(new ApRewardAd(rewardedAd));
            }

            @Override // com.ads.control.funtion.AdCallback
            public void onAdFailedToLoad(@Nullable LoadAdError loadAdError) {
                super.onAdFailedToLoad(loadAdError);
                AppLogger.INSTANCE.e(AzAds.TAG, "onAdFailedToLoad: " + (loadAdError != null ? loadAdError.getMessage() : null));
                if (index[0] < listId.size() - 1) {
                    index[0] = index[0] + 1;
                    AppLogger.INSTANCE.d(AzAds.TAG, "getRewardAdList: " + index[0] + " id: " + ((String) listId.get(index[0])));
                    Admob.getInstance().initRewardAds(activity, (String) listId.get(index[0]), this);
                    return;
                }
                azAdCallback.onAdFailedToLoad(new ApAdError(loadAdError));
            }
        };
        AppLogger.INSTANCE.d(TAG, "getRewardAdList: " + index[0] + " id: " + listId.get(index[0]));
        Admob.getInstance().initRewardAds(activity, listId.get(index[0]), adCallback);
    }

    public void loadRewardInterstitialAd(Activity activity, String id, final AzAdCallback callback) {
        Admob.getInstance().getRewardInterstitial(activity, id, new AdCallback() { // from class: com.ads.control.ads.AzAds.20
            @Override // com.ads.control.funtion.AdCallback
            public void onRewardAdLoaded(RewardedInterstitialAd rewardedAd) {
                super.onRewardAdLoaded(rewardedAd);
                callback.onAdLoaded();
                callback.onRewardAdLoaded(new ApRewardAd(rewardedAd));
            }

            @Override // com.ads.control.funtion.AdCallback
            public void onAdFailedToLoad(@Nullable LoadAdError error) {
                super.onAdFailedToLoad(error);
                callback.onAdFailedToLoad(new ApAdError(error));
            }
        });
    }

    public void forceShowRewardAd(Activity activity, final ApRewardAd apRewardAd, final AzAdCallback callback) {
        if (!apRewardAd.isReady()) {
            AppLogger.INSTANCE.e(TAG, "forceShowRewardAd fail: reward ad not ready");
            callback.onNextAction();
        } else if (apRewardAd.isRewardInterstitial()) {
            Admob.getInstance().showRewardInterstitial(activity, apRewardAd.getAdmobRewardInter(), new RewardCallback() { // from class: com.ads.control.ads.AzAds.21
                @Override // com.ads.control.funtion.RewardCallback
                public void onUserEarnedReward(RewardItem var1) {
                    callback.onUserEarnedReward(new ApRewardItem(var1));
                }

                @Override // com.ads.control.funtion.RewardCallback
                public void onRewardedAdClosed() {
                    apRewardAd.clean();
                    callback.onNextAction();
                }

                @Override // com.ads.control.funtion.RewardCallback
                public void onRewardedAdFailedToShow(int codeError) {
                    apRewardAd.clean();
                    callback.onAdFailedToShow(new ApAdError(new AdError(codeError, "note msg", "Reward")));
                }

                @Override // com.ads.control.funtion.RewardCallback
                public void onAdClicked() {
                    if (callback != null) {
                        callback.onAdClicked();
                    }
                }

                @Override // com.ads.control.funtion.RewardCallback
                public void onAdImpression() {
                    if (callback != null) {
                        callback.onAdImpression();
                    }
                }
            });
        } else {
            Admob.getInstance().showRewardAds(activity, apRewardAd.getAdmobReward(), new RewardCallback() { // from class: com.ads.control.ads.AzAds.22
                @Override // com.ads.control.funtion.RewardCallback
                public void onUserEarnedReward(RewardItem var1) {
                    callback.onUserEarnedReward(new ApRewardItem(var1));
                }

                @Override // com.ads.control.funtion.RewardCallback
                public void onRewardedAdClosed() {
                    apRewardAd.clean();
                    callback.onNextAction();
                }

                @Override // com.ads.control.funtion.RewardCallback
                public void onRewardedAdFailedToShow(int codeError) {
                    apRewardAd.clean();
                    callback.onAdFailedToShow(new ApAdError(new AdError(codeError, "note msg", "Reward")));
                }

                @Override // com.ads.control.funtion.RewardCallback
                public void onAdClicked() {
                    if (callback != null) {
                        callback.onAdClicked();
                    }
                }

                @Override // com.ads.control.funtion.RewardCallback
                public void onAdImpression() {
                    if (callback != null) {
                        callback.onAdImpression();
                    }
                }
            });
        }
    }

    public void setShowMessageTester(Boolean enable) {
        this.showMessageForTester = enable;
    }

    public Boolean isShowMessageTester() {
        return this.showMessageForTester;
    }
}
