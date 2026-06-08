package com.ads.control.admob;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Application;
import android.app.Notification;
import android.app.NotificationChannel;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Paint;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowMetrics;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RatingBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationManagerCompat;
import com.ads.control.R;
import com.ads.control.ads.AzAdCallback;
import com.ads.control.ads.wrapper.ApAdError;
import com.ads.control.billing.AppPurchase;
import com.ads.control.config.AzAdCode;
import com.ads.control.dialog.PrepareLoadingAdsDialog;
import com.ads.control.event.AzLogEventManager;
import com.ads.control.funtion.AdCallback;
import com.ads.control.funtion.AdType;
import com.ads.control.funtion.RewardCallback;
import com.ads.control.util.AppLogger;
import com.ads.control.util.AppUtil;
import com.ads.control.util.SharePreferenceUtils;
import com.ads.control.util.TimeUtils;
import com.facebook.shimmer.ShimmerFrameLayout;
import com.google.ads.mediation.admob.AdMobAdapter;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.AdListener;
import com.google.android.gms.ads.AdLoader;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.ads.AdView;
import com.google.android.gms.ads.FullScreenContentCallback;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.MobileAds;
import com.google.android.gms.ads.RequestConfiguration;
import com.google.android.gms.ads.ResponseInfo;
import com.google.android.gms.ads.VideoOptions;
import com.google.android.gms.ads.initialization.AdapterStatus;
import com.google.android.gms.ads.interstitial.InterstitialAd;
import com.google.android.gms.ads.interstitial.InterstitialAdLoadCallback;
import com.google.android.gms.ads.nativead.NativeAd;
import com.google.android.gms.ads.nativead.NativeAdOptions;
import com.google.android.gms.ads.nativead.NativeAdView;
import com.google.android.gms.ads.rewarded.RewardedAd;
import com.google.android.gms.ads.rewarded.RewardedAdLoadCallback;
import com.google.android.gms.ads.rewardedinterstitial.RewardedInterstitialAd;
import com.google.android.gms.ads.rewardedinterstitial.RewardedInterstitialAdLoadCallback;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* loaded from: azmoduleads-1.2.6.aar:classes.jar:com/ads/control/admob/Admob.class */
public class Admob {
    private static final String TAG = "AzAdmob";
    private static Admob instance;
    private Handler handlerTimeout;
    private Handler handlerTimeDelay;
    private Runnable rdTimeout;
    private Runnable rdTimeDelay;
    private PrepareLoadingAdsDialog dialog;
    private boolean isTimeout;
    private boolean disableAdResumeWhenClickAds = false;
    private boolean isShowLoadingSplash = false;
    boolean isTimeDelay = false;
    private boolean openActivityAfterShowInterAds = false;
    InterstitialAd mInterstitialSplash;
    InterstitialAd interstitialAd;
    public static final int SPLASH_ADS = 0;
    public static final int RESUME_ADS = 1;
    private static final int BANNER_ADS = 2;
    private static final int INTERS_ADS = 3;
    private static final int REWARD_ADS = 4;
    private static final int NATIVE_ADS = 5;

    /* loaded from: azmoduleads-1.2.6.aar:classes.jar:com/ads/control/admob/Admob$LoadAdsStatus.class */
    enum LoadAdsStatus {
        LOADING,
        FAIL,
        SUCCESS,
        SHOWING
    }

    public static Admob getInstance() {
        if (instance == null) {
            instance = new Admob();
        }
        return instance;
    }

    private Admob() {
    }

    public void setDisableAdResumeWhenClickAds(boolean disableAdResumeWhenClickAds) {
        this.disableAdResumeWhenClickAds = disableAdResumeWhenClickAds;
    }

    public void init(Application application, List<String> testDeviceList) {
        if (Build.VERSION.SDK_INT >= 28) {
            String processName = Application.getProcessName();
            String packageName = application.getPackageName();
            if (!packageName.equals(processName)) {
                WebView.setDataDirectorySuffix(processName);
            }
        }
        MobileAds.initialize(application, initializationStatus -> {
            Map<String, AdapterStatus> statusMap = initializationStatus.getAdapterStatusMap();
            for (String adapterClass : statusMap.keySet()) {
                AdapterStatus status = statusMap.get(adapterClass);
                if (status != null) {
                    AppLogger.INSTANCE.d(TAG, String.format("Adapter name: %s, Description: %s, Latency: %d", adapterClass, status.getDescription(), Integer.valueOf(status.getLatency())));
                }
            }
        });
        MobileAds.setRequestConfiguration(new RequestConfiguration.Builder().setTestDeviceIds(testDeviceList).build());
    }

    public void init(Application application) {
        if (Build.VERSION.SDK_INT >= 28) {
            String processName = Application.getProcessName();
            String packageName = application.getPackageName();
            if (!packageName.equals(processName)) {
                WebView.setDataDirectorySuffix(processName);
            }
        }
        MobileAds.initialize(application, initializationStatus -> {
            Map<String, AdapterStatus> statusMap = initializationStatus.getAdapterStatusMap();
            for (String adapterClass : statusMap.keySet()) {
                AdapterStatus status = statusMap.get(adapterClass);
                if (status != null) {
                    AppLogger.INSTANCE.d(TAG, String.format("Adapter name: %s, Description: %s, Latency: %d", adapterClass, status.getDescription(), Integer.valueOf(status.getLatency())));
                }
            }
        });
    }

    public boolean isShowLoadingSplash() {
        return this.isShowLoadingSplash;
    }

    public void setOpenActivityAfterShowInterAds(boolean openActivityAfterShowInterAds) {
        this.openActivityAfterShowInterAds = openActivityAfterShowInterAds;
    }

    public AdRequest getAdRequest() {
        AdRequest.Builder builder = new AdRequest.Builder();
        return builder.build();
    }

    public boolean interstitialSplashLoaded() {
        return this.mInterstitialSplash != null;
    }

    public InterstitialAd getmInterstitialSplash() {
        return this.mInterstitialSplash;
    }

    public void loadSplashInterstitialAds(Context context, String id, long timeOut, long timeDelay, @NonNull final AdCallback adListener) {
        this.isTimeDelay = false;
        this.isTimeout = false;
        AppLogger.INSTANCE.i(TAG, "loadSplashInterstitialAds start time loading:" + TimeUtils.formatCurrentTime() + "---- id: " + id);
        if (AppPurchase.getInstance().isPurchased(context)) {
            adListener.onNextAction();
            return;
        }
        this.handlerTimeDelay = new Handler(Looper.getMainLooper());
        this.rdTimeDelay = () -> {
            if (this.mInterstitialSplash != null) {
                AppLogger.INSTANCE.i(TAG, "loadSplashInterstitialAds: onAdSplashReady delay ");
                adListener.onAdSplashReady();
            } else {
                AppLogger.INSTANCE.i(TAG, "loadSplashInterstitialAds: delay validate");
                this.isTimeDelay = true;
            }
        };
        this.handlerTimeDelay.postDelayed(this.rdTimeDelay, timeDelay);
        if (timeOut > 0) {
            this.handlerTimeout = new Handler(Looper.getMainLooper());
            this.rdTimeout = () -> {
                AppLogger.INSTANCE.e(TAG, "loadSplashInterstitialAds: on timeout");
                this.isTimeout = true;
                if (this.mInterstitialSplash != null) {
                    AppLogger.INSTANCE.i(TAG, "loadSplashInterstitialAds: onAdSplashReady timeout ");
                    adListener.onAdSplashReady();
                } else {
                    adListener.onNextAction();
                }
            };
            this.handlerTimeout.postDelayed(this.rdTimeout, timeOut);
        }
        getInterstitialAds(context, id, new AdCallback() { // from class: com.ads.control.admob.Admob.1
            @Override // com.ads.control.funtion.AdCallback
            public void onInterstitialLoad(InterstitialAd interstitialAd) {
                super.onInterstitialLoad(interstitialAd);
                AppLogger.INSTANCE.e(Admob.TAG, "loadSplashInterstitialAds  end time loading success:" + TimeUtils.formatCurrentTime() + " isTimeout:" + Admob.this.isTimeout);
                if (!Admob.this.isTimeout && interstitialAd != null) {
                    if (Admob.this.handlerTimeout != null && Admob.this.rdTimeout != null) {
                        Admob.this.handlerTimeout.removeCallbacks(Admob.this.rdTimeout);
                    }
                    Admob.this.mInterstitialSplash = interstitialAd;
                    AppLogger.INSTANCE.e(Admob.TAG, "onInterstitialLoad: isTimeDelay " + Admob.this.isTimeDelay);
                    if (Admob.this.isTimeDelay) {
                        adListener.onAdSplashReady();
                    }
                }
            }

            @Override // com.ads.control.funtion.AdCallback
            public void onAdFailedToLoad(LoadAdError loadAdError) {
                super.onAdFailedToLoad(loadAdError);
                AppLogger.INSTANCE.e(Admob.TAG, "loadSplashInterstitialAds  end time loading error:" + TimeUtils.formatCurrentTime() + " isTimeout:" + Admob.this.isTimeout);
                if (Admob.this.isTimeout) {
                    return;
                }
                if (Admob.this.handlerTimeout != null && Admob.this.rdTimeout != null) {
                    Admob.this.handlerTimeout.removeCallbacks(Admob.this.rdTimeout);
                }
                if (Admob.this.handlerTimeDelay != null && Admob.this.rdTimeDelay != null) {
                    Admob.this.handlerTimeDelay.removeCallbacks(Admob.this.rdTimeDelay);
                }
                if (loadAdError != null) {
                    AppLogger.INSTANCE.e(Admob.TAG, "loadSplashInterstitialAds: load fail " + loadAdError.getMessage());
                }
                adListener.onAdFailedToLoad(loadAdError);
                adListener.onNextAction();
            }
        });
    }

    public void loadSplashListAds(Context context, List<String> listId, long timeOut, long timeDelay, @NonNull AzAdCallback adCallback) {
        this.isTimeDelay = false;
        this.isTimeout = false;
        AppLogger.INSTANCE.i(TAG, "loadSplashListAds start time loading: " + TimeUtils.formatCurrentTime());
        if (AppPurchase.getInstance().isPurchased()) {
            adCallback.onNextAction();
            return;
        }
        new Handler(Looper.getMainLooper()).postDelayed(() -> {
            if (this.mInterstitialSplash != null) {
                adCallback.onAdSplashReady();
            } else {
                AppLogger.INSTANCE.i(TAG, "loadSplashListAds: delay validate");
                this.isTimeDelay = true;
            }
        }, timeDelay);
        if (timeOut > 0) {
            this.handlerTimeout = new Handler(Looper.getMainLooper());
            this.rdTimeout = () -> {
                AppLogger.INSTANCE.e(TAG, "loadSplashListAds: on timeout");
                this.isTimeout = true;
                if (this.mInterstitialSplash != null) {
                    adCallback.onAdSplashReady();
                } else {
                    adCallback.onNextAction();
                }
            };
            this.handlerTimeout.postDelayed(this.rdTimeout, timeOut);
        }
        loadNextAdSplashList(context, listId, 0, adCallback);
    }

    private void loadNextAdSplashList(final Context context, final List<String> listId, final int index, final AzAdCallback adCallback) {
        if (index >= listId.size()) {
            AppLogger.INSTANCE.e(TAG, "loadNextAdSplashList: All ad IDs failed.");
            if (this.handlerTimeout != null && this.rdTimeout != null) {
                this.handlerTimeout.removeCallbacks(this.rdTimeout);
            }
            adCallback.onAdFailedToLoad(new ApAdError("All ad IDs failed."));
            adCallback.onNextAction();
            return;
        }
        AppLogger.INSTANCE.i(TAG, "loadNextAdSplashList: Trying ad ID at index " + index);
        getInterstitialAds(context, listId.get(index), new AdCallback() { // from class: com.ads.control.admob.Admob.2
            @Override // com.ads.control.funtion.AdCallback
            public void onInterstitialLoad(@Nullable InterstitialAd interstitialAd) {
                super.onInterstitialLoad(interstitialAd);
                AppLogger.INSTANCE.e(Admob.TAG, "Ad loaded successfully at index " + index + ": " + TimeUtils.formatCurrentTime() + " Timeout: " + Admob.this.isTimeout);
                if (!Admob.this.isTimeout && interstitialAd != null) {
                    Admob.this.mInterstitialSplash = interstitialAd;
                    if (Admob.this.isTimeDelay) {
                        adCallback.onAdSplashReady();
                    }
                }
            }

            @Override // com.ads.control.funtion.AdCallback
            public void onAdFailedToLoad(@Nullable LoadAdError error) {
                super.onAdFailedToLoad(error);
                AppLogger.INSTANCE.e(Admob.TAG, "Ad failed to load at index " + index + ": " + TimeUtils.formatCurrentTime() + " Timeout: " + Admob.this.isTimeout);
                if (Admob.this.isTimeout) {
                    return;
                }
                Admob.this.loadNextAdSplashList(context, listId, index + 1, adCallback);
            }
        });
    }

    public void onShowSplash(@NonNull final Activity activity, @NonNull final AdCallback adListener) {
        InterstitialAd ad = this.mInterstitialSplash;
        AppLogger.INSTANCE.d(TAG, "onShowSplash: ");
        if (ad == null) {
            adListener.onNextAction();
            return;
        }
        final String adUnitId = ad.getAdUnitId();
        final Context appCtx = activity.getApplicationContext();
        ad.setFullScreenContentCallback(new FullScreenContentCallback() { // from class: com.ads.control.admob.Admob.3
            public void onAdShowedFullScreenContent() {
                AppLogger.INSTANCE.d(Admob.TAG, "Splash:onAdShowedFullScreenContent ");
                AppOpenManager.getInstance().setInterstitialShowing(true);
            }

            public void onAdDismissedFullScreenContent() {
                AppLogger.INSTANCE.d(Admob.TAG, "Splash:onAdDismissedFullScreenContent ");
                AppOpenManager.getInstance().setInterstitialShowing(false);
                Admob.this.safeDismissDialog(activity);
                Admob.this.mInterstitialSplash = null;
                if (!Admob.this.openActivityAfterShowInterAds) {
                    adListener.onNextAction();
                }
                adListener.onAdClosed();
            }

            public void onAdFailedToShowFullScreenContent(@NonNull AdError adError) {
                AppLogger.INSTANCE.e(Admob.TAG, "Splash onAdFailedToShowFullScreenContent: " + adError.getMessage());
                AppOpenManager.getInstance().setInterstitialShowing(false);
                Admob.this.safeDismissDialog(activity);
                Admob.this.mInterstitialSplash = null;
                adListener.onAdFailedToShow(adError);
                if (!Admob.this.openActivityAfterShowInterAds) {
                    adListener.onNextAction();
                }
            }

            public void onAdClicked() {
                super.onAdClicked();
                adListener.onAdClicked();
                if (Admob.this.disableAdResumeWhenClickAds) {
                    AppOpenManager.getInstance().disableAdResumeByClickAction();
                }
                AzLogEventManager.logClickAdsEvent(appCtx, adUnitId);
            }

            public void onAdImpression() {
                super.onAdImpression();
                AzLogEventManager.onTrackImpression();
                adListener.onAdImpression();
            }
        });
        showLoadingDialogSafely(activity);
        new Handler(Looper.getMainLooper()).postDelayed(() -> {
            if (this.openActivityAfterShowInterAds) {
                adListener.onNextAction();
                new Handler(Looper.getMainLooper()).postDelayed(() -> {
                    safeDismissDialog(activity);
                }, 1500L);
            }
            ad.show(activity);
        }, 800L);
    }

    public void onCheckShowSplashWhenFail(Activity activity, AdCallback callback, int timeDelay) {
        new Handler(activity.getMainLooper()).postDelayed(() -> {
            if (interstitialSplashLoaded() && !isShowLoadingSplash()) {
                AppLogger.INSTANCE.i(TAG, "show ad splash when show fail in background");
                onShowSplash(activity, callback);
            }
        }, timeDelay);
    }

    public void loadInterstitialAds(Context context, String id, long timeOut, final AdCallback adListener) {
        this.isTimeout = false;
        if (AppPurchase.getInstance().isPurchased(context)) {
            if (adListener != null) {
                adListener.onNextAction();
                return;
            }
            return;
        }
        this.interstitialAd = null;
        final Context appCtx = context.getApplicationContext();
        getInterstitialAds(context, id, new AdCallback() { // from class: com.ads.control.admob.Admob.4
            @Override // com.ads.control.funtion.AdCallback
            public void onInterstitialLoad(InterstitialAd interstitialAd) {
                Admob.this.interstitialAd = interstitialAd;
                if (interstitialAd == null) {
                    if (adListener != null) {
                        adListener.onAdFailedToLoad(null);
                        return;
                    }
                    return;
                }
                if (Admob.this.handlerTimeout != null && Admob.this.rdTimeout != null) {
                    Admob.this.handlerTimeout.removeCallbacks(Admob.this.rdTimeout);
                }
                if (Admob.this.isTimeout) {
                    return;
                }
                if (adListener != null) {
                    if (Admob.this.handlerTimeout != null && Admob.this.rdTimeout != null) {
                        Admob.this.handlerTimeout.removeCallbacks(Admob.this.rdTimeout);
                    }
                    adListener.onInterstitialLoad(interstitialAd);
                }
                Context context2 = appCtx;
                interstitialAd.setOnPaidEventListener(adValue -> {
                    AppLogger.INSTANCE.d(Admob.TAG, "OnPaidEvent loadInterstitialAds:" + adValue.getValueMicros());
                    AzLogEventManager.logPaidAdImpression(context2, adValue, interstitialAd.getAdUnitId(), interstitialAd.getResponseInfo(), AdType.INTERSTITIAL);
                });
            }

            @Override // com.ads.control.funtion.AdCallback
            public void onAdFailedToLoad(LoadAdError i) {
                if (adListener != null) {
                    if (Admob.this.handlerTimeout != null && Admob.this.rdTimeout != null) {
                        Admob.this.handlerTimeout.removeCallbacks(Admob.this.rdTimeout);
                    }
                    adListener.onAdFailedToLoad(i);
                }
            }
        });
        if (timeOut > 0) {
            this.handlerTimeout = new Handler(Looper.getMainLooper());
            this.rdTimeout = () -> {
                this.isTimeout = true;
                if (this.interstitialAd != null) {
                    adListener.onInterstitialLoad(this.interstitialAd);
                } else if (adListener != null) {
                    adListener.onNextAction();
                }
            };
            this.handlerTimeout.postDelayed(this.rdTimeout, timeOut);
        }
    }

    public void getInterstitialAds(Context context, final String id, final AdCallback adCallback) {
        if (Arrays.asList(context.getResources().getStringArray(R.array.list_id_test)).contains(id)) {
            showTestIdAlert(context, INTERS_ADS, id);
        }
        if (AppPurchase.getInstance().isPurchased(context)) {
            adCallback.onInterstitialLoad(null);
        } else {
            final Context appCtx = context.getApplicationContext();
            InterstitialAd.load(context, id, getAdRequest(), new InterstitialAdLoadCallback() { // from class: com.ads.control.admob.Admob.5
                public void onAdLoaded(@NonNull InterstitialAd interstitialAd) {
                    AppLogger.INSTANCE.i(Admob.TAG, "InterstitialAds onAdLoaded---- id: " + id);
                    interstitialAd.setImmersiveMode(true);
                    if (adCallback != null) {
                        adCallback.onInterstitialLoad(interstitialAd);
                    }
                    Context context2 = appCtx;
                    interstitialAd.setOnPaidEventListener(adValue -> {
                        AppLogger.INSTANCE.d(Admob.TAG, "OnPaidEvent getInterstitialAds:" + adValue.getValueMicros());
                        AzLogEventManager.logPaidAdImpression(context2, adValue, interstitialAd.getAdUnitId(), interstitialAd.getResponseInfo(), AdType.INTERSTITIAL);
                    });
                }

                public void onAdFailedToLoad(@NonNull LoadAdError loadAdError) {
                    AppLogger.INSTANCE.i(Admob.TAG, loadAdError.getMessage() + "---- id: " + id);
                    if (adCallback != null) {
                        adCallback.onAdFailedToLoad(loadAdError);
                    }
                }
            });
        }
    }

    public void showInterstitialAdByTimes(Activity activity, final InterstitialAd mInterstitialAd, final AdCallback callback) {
        if (AppPurchase.getInstance().isPurchased()) {
            callback.onNextAction();
            return;
        }
        if (mInterstitialAd == null) {
            if (callback != null) {
                callback.onNextAction();
            }
        } else {
            final Context appCtx = activity.getApplicationContext();
            mInterstitialAd.setFullScreenContentCallback(new FullScreenContentCallback() { // from class: com.ads.control.admob.Admob.6
                public void onAdDismissedFullScreenContent() {
                    super.onAdDismissedFullScreenContent();
                    AppOpenManager.getInstance().setInterstitialShowing(false);
                    if (callback != null) {
                        if (!Admob.this.openActivityAfterShowInterAds) {
                            callback.onNextAction();
                        }
                        callback.onAdClosed();
                    }
                    if (Admob.this.dialog != null) {
                        try {
                            Admob.this.dialog.dismiss();
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                    AppLogger.INSTANCE.e(Admob.TAG, "onAdDismissedFullScreenContent");
                }

                public void onAdFailedToShowFullScreenContent(@NonNull AdError adError) {
                    super.onAdFailedToShowFullScreenContent(adError);
                    AppLogger.INSTANCE.e(Admob.TAG, "onAdFailedToShowFullScreenContent: " + adError.getMessage());
                    if (callback != null) {
                        callback.onAdFailedToShow(adError);
                        if (!Admob.this.openActivityAfterShowInterAds) {
                            callback.onNextAction();
                        }
                        if (Admob.this.dialog != null) {
                            try {
                                Admob.this.dialog.dismiss();
                            } catch (Exception e) {
                                e.printStackTrace();
                            }
                        }
                    }
                }

                public void onAdShowedFullScreenContent() {
                    super.onAdShowedFullScreenContent();
                    AppLogger.INSTANCE.e(Admob.TAG, "onAdShowedFullScreenContent ");
                    SharePreferenceUtils.setLastImpressionInterstitialTime(appCtx);
                    AppOpenManager.getInstance().setInterstitialShowing(true);
                }

                public void onAdClicked() {
                    super.onAdClicked();
                    if (Admob.this.disableAdResumeWhenClickAds) {
                        AppOpenManager.getInstance().disableAdResumeByClickAction();
                    }
                    if (callback != null) {
                        callback.onAdClicked();
                    }
                    AzLogEventManager.logClickAdsEvent(appCtx, mInterstitialAd.getAdUnitId());
                }

                public void onAdImpression() {
                    super.onAdImpression();
                    AzLogEventManager.onTrackImpression();
                    if (callback != null) {
                        callback.onAdImpression();
                    }
                }
            });
            showInterstitialAd(activity, mInterstitialAd, callback);
        }
    }

    public void forceShowInterstitial(Activity activity, InterstitialAd mInterstitialAd, AdCallback callback) {
        showInterstitialAdByTimes(activity, mInterstitialAd, callback);
    }

    private void showInterstitialAd(@NonNull Activity activity, InterstitialAd mInterstitialAd, AdCallback callback) {
        if (mInterstitialAd != null) {
            try {
                if (this.dialog != null && this.dialog.isShowing()) {
                    try {
                        this.dialog.dismiss();
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
                this.dialog = new PrepareLoadingAdsDialog(activity);
                this.dialog.setCancelable(false);
                try {
                    callback.onInterstitialShow();
                    this.dialog.show();
                } catch (Exception e2) {
                    callback.onNextAction();
                    return;
                }
            } catch (Exception e3) {
                this.dialog = null;
                e3.printStackTrace();
            }
            new Handler(Looper.getMainLooper()).postDelayed(() -> {
                if (this.openActivityAfterShowInterAds && callback != null) {
                    callback.onNextAction();
                    new Handler(Looper.getMainLooper()).postDelayed(() -> {
                        if (this.dialog != null && this.dialog.isShowing() && !activity.isDestroyed()) {
                            try {
                                this.dialog.dismiss();
                            } catch (Exception e4) {
                                e4.printStackTrace();
                            }
                        }
                    }, 1500L);
                }
                mInterstitialAd.show(activity);
            }, 800L);
            return;
        }
        if (callback != null) {
            if (this.dialog != null) {
                try {
                    this.dialog.dismiss();
                } catch (Exception e4) {
                    e4.printStackTrace();
                }
            }
            callback.onNextAction();
        }
    }

    public void loadBanner(Activity mActivity, String id) {
        FrameLayout adContainer = (FrameLayout) mActivity.findViewById(R.id.banner_container);
        ShimmerFrameLayout containerShimmer = (ShimmerFrameLayout) mActivity.findViewById(R.id.shimmer_container_banner);
        loadBanner(mActivity, id, adContainer, containerShimmer, null, false);
    }

    public void loadBanner(Activity mActivity, String id, AdCallback callback) {
        FrameLayout adContainer = (FrameLayout) mActivity.findViewById(R.id.banner_container);
        ShimmerFrameLayout containerShimmer = (ShimmerFrameLayout) mActivity.findViewById(R.id.shimmer_container_banner);
        loadBanner(mActivity, id, adContainer, containerShimmer, callback, false);
    }

    @Deprecated
    public void loadBanner(Activity mActivity, String id, Boolean useInlineAdaptive) {
        FrameLayout adContainer = (FrameLayout) mActivity.findViewById(R.id.banner_container);
        ShimmerFrameLayout containerShimmer = (ShimmerFrameLayout) mActivity.findViewById(R.id.shimmer_container_banner);
        loadBanner(mActivity, id, adContainer, containerShimmer, null, useInlineAdaptive);
    }

    public void loadInlineBanner(Activity activity, String id) {
        FrameLayout adContainer = (FrameLayout) activity.findViewById(R.id.banner_container);
        ShimmerFrameLayout containerShimmer = (ShimmerFrameLayout) activity.findViewById(R.id.shimmer_container_banner);
        loadBanner(activity, id, adContainer, containerShimmer, null, true);
    }

    @Deprecated
    public void loadBanner(Activity mActivity, String id, AdCallback callback, Boolean useInlineAdaptive) {
        FrameLayout adContainer = (FrameLayout) mActivity.findViewById(R.id.banner_container);
        ShimmerFrameLayout containerShimmer = (ShimmerFrameLayout) mActivity.findViewById(R.id.shimmer_container_banner);
        loadBanner(mActivity, id, adContainer, containerShimmer, callback, useInlineAdaptive);
    }

    public void loadInlineBanner(Activity activity, String id, AdCallback callback) {
        FrameLayout adContainer = (FrameLayout) activity.findViewById(R.id.banner_container);
        ShimmerFrameLayout containerShimmer = (ShimmerFrameLayout) activity.findViewById(R.id.shimmer_container_banner);
        loadBanner(activity, id, adContainer, containerShimmer, callback, true);
    }

    public void loadCollapsibleBanner(Activity mActivity, String id, String gravity, AdCallback callback) {
        FrameLayout adContainer = (FrameLayout) mActivity.findViewById(R.id.banner_container);
        ShimmerFrameLayout containerShimmer = (ShimmerFrameLayout) mActivity.findViewById(R.id.shimmer_container_banner);
        loadCollapsibleBanner(mActivity, id, gravity, adContainer, containerShimmer, callback);
    }

    public void loadBannerFragment(Activity mActivity, String id, View rootView) {
        FrameLayout adContainer = (FrameLayout) rootView.findViewById(R.id.banner_container);
        ShimmerFrameLayout containerShimmer = (ShimmerFrameLayout) rootView.findViewById(R.id.shimmer_container_banner);
        loadBanner(mActivity, id, adContainer, containerShimmer, null, false);
    }

    public void loadBannerFragment(Activity mActivity, String id, View rootView, AdCallback callback) {
        FrameLayout adContainer = (FrameLayout) rootView.findViewById(R.id.banner_container);
        ShimmerFrameLayout containerShimmer = (ShimmerFrameLayout) rootView.findViewById(R.id.shimmer_container_banner);
        loadBanner(mActivity, id, adContainer, containerShimmer, callback, false);
    }

    @Deprecated
    public void loadBannerFragment(Activity mActivity, String id, View rootView, Boolean useInlineAdaptive) {
        FrameLayout adContainer = (FrameLayout) rootView.findViewById(R.id.banner_container);
        ShimmerFrameLayout containerShimmer = (ShimmerFrameLayout) rootView.findViewById(R.id.shimmer_container_banner);
        loadBanner(mActivity, id, adContainer, containerShimmer, null, useInlineAdaptive);
    }

    public void loadInlineBannerFragment(Activity activity, String id, View rootView) {
        FrameLayout adContainer = (FrameLayout) rootView.findViewById(R.id.banner_container);
        ShimmerFrameLayout containerShimmer = (ShimmerFrameLayout) rootView.findViewById(R.id.shimmer_container_banner);
        loadBanner(activity, id, adContainer, containerShimmer, null, true);
    }

    @Deprecated
    public void loadBannerFragment(Activity mActivity, String id, View rootView, AdCallback callback, Boolean useInlineAdaptive) {
        FrameLayout adContainer = (FrameLayout) rootView.findViewById(R.id.banner_container);
        ShimmerFrameLayout containerShimmer = (ShimmerFrameLayout) rootView.findViewById(R.id.shimmer_container_banner);
        loadBanner(mActivity, id, adContainer, containerShimmer, callback, useInlineAdaptive);
    }

    public void loadInlineBannerFragment(Activity activity, String id, View rootView, AdCallback callback) {
        FrameLayout adContainer = (FrameLayout) rootView.findViewById(R.id.banner_container);
        ShimmerFrameLayout containerShimmer = (ShimmerFrameLayout) rootView.findViewById(R.id.shimmer_container_banner);
        loadBanner(activity, id, adContainer, containerShimmer, callback, true);
    }

    public void loadCollapsibleBannerFragment(Activity mActivity, String id, View rootView, String gravity, AdCallback callback) {
        FrameLayout adContainer = (FrameLayout) rootView.findViewById(R.id.banner_container);
        ShimmerFrameLayout containerShimmer = (ShimmerFrameLayout) rootView.findViewById(R.id.shimmer_container_banner);
        loadCollapsibleBanner(mActivity, id, gravity, adContainer, containerShimmer, callback);
    }

    public void loadBanner(Activity mActivity, final String id, final FrameLayout adContainer, final ShimmerFrameLayout containerShimmer, final AdCallback callback, Boolean useInlineAdaptive) {
        if (Arrays.asList(mActivity.getResources().getStringArray(R.array.list_id_test)).contains(id)) {
            showTestIdAlert(mActivity, 2, id);
        }
        if (AppPurchase.getInstance().isPurchased(mActivity)) {
            containerShimmer.setVisibility(8);
            return;
        }
        final Context appCtx = mActivity.getApplicationContext();
        containerShimmer.setVisibility(0);
        containerShimmer.startShimmer();
        try {
            final AdView adView = new AdView(mActivity);
            adView.setAdUnitId(id);
            adContainer.addView(getAdView(adView));
            AdSize adSize = getAdSize(mActivity, useInlineAdaptive, (String) null);
            int adHeight = adSize.getHeight();
            containerShimmer.getLayoutParams().height = (int) ((adHeight * Resources.getSystem().getDisplayMetrics().density) + 0.5f);
            adView.setAdSize(adSize);
            adView.setLayerType(1, (Paint) null);
            adView.setAdListener(new AdListener() { // from class: com.ads.control.admob.Admob.7
                public void onAdFailedToLoad(@NonNull LoadAdError loadAdError) {
                    containerShimmer.stopShimmer();
                    adContainer.setVisibility(8);
                    containerShimmer.setVisibility(8);
                    if (callback != null) {
                        callback.onAdFailedToLoad(loadAdError);
                    }
                }

                public void onAdLoaded() {
                    if (adView.getResponseInfo() != null) {
                        AppLogger.INSTANCE.d(Admob.TAG, "Banner adapter class name: " + adView.getResponseInfo().getMediationAdapterClassName());
                    }
                    containerShimmer.stopShimmer();
                    containerShimmer.setVisibility(8);
                    adContainer.setVisibility(0);
                    AdView adView2 = adView;
                    AdView adView3 = adView;
                    Context context = appCtx;
                    adView2.setOnPaidEventListener(adValue -> {
                        AppLogger.INSTANCE.d(Admob.TAG, "OnPaidEvent banner:" + adValue.getValueMicros());
                        if (adView3.getResponseInfo() != null) {
                            AzLogEventManager.logPaidAdImpression(context, adValue, adView3.getAdUnitId(), adView3.getResponseInfo(), AdType.BANNER);
                        }
                    });
                    if (callback != null) {
                        callback.onAdLoaded();
                    }
                }

                public void onAdClicked() {
                    super.onAdClicked();
                    if (Admob.this.disableAdResumeWhenClickAds) {
                        AppOpenManager.getInstance().disableAdResumeByClickAction();
                    }
                    if (callback != null) {
                        callback.onAdClicked();
                        AppLogger.INSTANCE.d(Admob.TAG, "onAdClicked");
                    }
                    AzLogEventManager.logClickAdsEvent(appCtx, id);
                }

                public void onAdImpression() {
                    super.onAdImpression();
                    AzLogEventManager.onTrackImpression();
                    if (callback != null) {
                        callback.onAdImpression();
                    }
                }
            });
            adView.loadAd(getAdRequest());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static AdView getAdView(AdView adView) {
        return adView;
    }

    public void populateUnifiedBannerAdView(Activity mActivity, AdView adView, FrameLayout adContainer) {
        if (Arrays.asList(mActivity.getResources().getStringArray(R.array.list_id_test)).contains(adView.getAdUnitId())) {
            showTestIdAlert(mActivity, 2, adView.getAdUnitId());
        }
        try {
            adContainer.addView(adView);
            adContainer.setVisibility(0);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void requestLoadBanner(Activity mActivity, final String id, String collapsibleGravity, final AdCallback callback, Boolean useInlineAdaptive) {
        if (Arrays.asList(mActivity.getResources().getStringArray(R.array.list_id_test)).contains(id)) {
            showTestIdAlert(mActivity, 2, id);
        }
        if (AppPurchase.getInstance().isPurchased(mActivity)) {
            callback.onAdFailedToLoad(new LoadAdError(AzAdCode.PURCHASED, "App isPurchased", "", (AdError) null, (ResponseInfo) null));
            return;
        }
        final Context appCtx = mActivity.getApplicationContext();
        try {
            final AdView adView = new AdView(mActivity);
            adView.setAdUnitId(id);
            AdSize adSize = getAdSize(mActivity, useInlineAdaptive, collapsibleGravity);
            adView.setAdSize(adSize);
            adView.setLayerType(1, (Paint) null);
            if (collapsibleGravity != null && !collapsibleGravity.isEmpty()) {
                adView.loadAd(getAdRequestForCollapsibleBanner(collapsibleGravity));
            }
            adView.setAdListener(new AdListener() { // from class: com.ads.control.admob.Admob.8
                public void onAdFailedToLoad(@NonNull LoadAdError loadAdError) {
                    callback.onAdFailedToLoad(loadAdError);
                }

                public void onAdLoaded() {
                    if (adView.getResponseInfo() != null) {
                        AppLogger.INSTANCE.d(Admob.TAG, "Banner adapter class name: " + adView.getResponseInfo().getMediationAdapterClassName());
                    }
                    callback.onBannerLoaded(adView);
                    AdView adView2 = adView;
                    AdView adView3 = adView;
                    Context context = appCtx;
                    adView2.setOnPaidEventListener(adValue -> {
                        AppLogger.INSTANCE.d(Admob.TAG, "OnPaidEvent banner:" + adValue.getValueMicros());
                        if (adView3.getResponseInfo() != null) {
                            AzLogEventManager.logPaidAdImpression(context, adValue, adView3.getAdUnitId(), adView3.getResponseInfo(), AdType.BANNER);
                        }
                    });
                }

                public void onAdClicked() {
                    super.onAdClicked();
                    if (Admob.this.disableAdResumeWhenClickAds) {
                        AppOpenManager.getInstance().disableAdResumeByClickAction();
                    }
                    if (callback != null) {
                        callback.onAdClicked();
                        AppLogger.INSTANCE.d(Admob.TAG, "onAdClicked");
                    }
                    AzLogEventManager.logClickAdsEvent(appCtx, id);
                }

                public void onAdImpression() {
                    super.onAdImpression();
                    AzLogEventManager.onTrackImpression();
                    if (callback != null) {
                        callback.onAdImpression();
                    }
                }
            });
            adView.loadAd(getAdRequest());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void requestLoadBanner(Activity mActivity, String id, String collapsibleGravity, Boolean useInlineAdaptive, int maxHeight, AdCallback callback) {
        requestLoadBanner(mActivity, id, collapsibleGravity, useInlineAdaptive, maxHeight, true, callback);
    }

    public void requestLoadBanner(Activity mActivity, final String id, String collapsibleGravity, Boolean useInlineAdaptive, int maxHeight, Boolean useLargeAnchored, final AdCallback callback) {
        if (Arrays.asList(mActivity.getResources().getStringArray(R.array.list_id_test)).contains(id)) {
            showTestIdAlert(mActivity, 2, id);
        }
        if (AppPurchase.getInstance().isPurchased(mActivity)) {
            callback.onAdFailedToLoad(new LoadAdError(AzAdCode.PURCHASED, "App isPurchased", "", (AdError) null, (ResponseInfo) null));
            return;
        }
        final Context appCtx = mActivity.getApplicationContext();
        try {
            final AdView adView = new AdView(mActivity);
            adView.setAdUnitId(id);
            AdSize adSize = getAdSizeFull(mActivity, useInlineAdaptive, maxHeight, collapsibleGravity, useLargeAnchored);
            adView.setAdSize(adSize);
            adView.setLayerType(1, (Paint) null);
            adView.setAdListener(new AdListener() { // from class: com.ads.control.admob.Admob.9
                public void onAdFailedToLoad(@NonNull LoadAdError loadAdError) {
                    callback.onAdFailedToLoad(loadAdError);
                }

                public void onAdLoaded() {
                    if (adView.getResponseInfo() != null) {
                        AppLogger.INSTANCE.d(Admob.TAG, "Banner adapter class name: " + adView.getResponseInfo().getMediationAdapterClassName());
                    }
                    callback.onBannerLoaded(adView);
                    AdView adView2 = adView;
                    AdView adView3 = adView;
                    Context context = appCtx;
                    adView2.setOnPaidEventListener(adValue -> {
                        AppLogger.INSTANCE.d(Admob.TAG, "OnPaidEvent banner:" + adValue.getValueMicros());
                        if (adView3.getResponseInfo() != null) {
                            AzLogEventManager.logPaidAdImpression(context, adValue, adView3.getAdUnitId(), adView3.getResponseInfo(), AdType.BANNER);
                        }
                    });
                }

                public void onAdClicked() {
                    super.onAdClicked();
                    if (Admob.this.disableAdResumeWhenClickAds) {
                        AppOpenManager.getInstance().disableAdResumeByClickAction();
                    }
                    if (callback != null) {
                        callback.onAdClicked();
                        AppLogger.INSTANCE.d(Admob.TAG, "onAdClicked");
                    }
                    AzLogEventManager.logClickAdsEvent(appCtx, id);
                }

                public void onAdImpression() {
                    super.onAdImpression();
                    AzLogEventManager.onTrackImpression();
                    if (callback != null) {
                        callback.onAdImpression();
                    }
                }
            });
            if (collapsibleGravity != null && !collapsibleGravity.isEmpty()) {
                adView.loadAd(getAdRequestForCollapsibleBanner(collapsibleGravity));
            } else {
                adView.loadAd(getAdRequest());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void loadCollapsibleBanner(Activity mActivity, final String id, String gravity, final FrameLayout adContainer, final ShimmerFrameLayout containerShimmer, final AdCallback callback) {
        if (Arrays.asList(mActivity.getResources().getStringArray(R.array.list_id_test)).contains(id)) {
            showTestIdAlert(mActivity, 2, id);
        }
        if (AppPurchase.getInstance().isPurchased(mActivity)) {
            containerShimmer.setVisibility(8);
            return;
        }
        final Context appCtx = mActivity.getApplicationContext();
        containerShimmer.setVisibility(0);
        containerShimmer.startShimmer();
        try {
            final AdView adView = new AdView(mActivity);
            adView.setAdUnitId(id);
            adContainer.addView(adView);
            AdSize adSize = getAdSize(mActivity, false, gravity);
            containerShimmer.getLayoutParams().height = (int) ((adSize.getHeight() * Resources.getSystem().getDisplayMetrics().density) + 0.5f);
            adView.setAdSize(adSize);
            adView.setLayerType(1, (Paint) null);
            adView.loadAd(getAdRequestForCollapsibleBanner(gravity));
            adView.setAdListener(new AdListener() { // from class: com.ads.control.admob.Admob.10
                public void onAdFailedToLoad(@NonNull LoadAdError loadAdError) {
                    super.onAdFailedToLoad(loadAdError);
                    containerShimmer.stopShimmer();
                    adContainer.setVisibility(8);
                    containerShimmer.setVisibility(8);
                    if (callback != null) {
                        callback.onAdFailedToLoad(loadAdError);
                    }
                }

                public void onAdLoaded() {
                    if (adView.getResponseInfo() != null) {
                        AppLogger.INSTANCE.d(Admob.TAG, "Banner adapter class name: " + adView.getResponseInfo().getMediationAdapterClassName());
                    }
                    containerShimmer.stopShimmer();
                    containerShimmer.setVisibility(8);
                    adContainer.setVisibility(0);
                    AdView adView2 = adView;
                    AdView adView3 = adView;
                    Context context = appCtx;
                    adView2.setOnPaidEventListener(adValue -> {
                        AppLogger.INSTANCE.d(Admob.TAG, "OnPaidEvent banner:" + adValue.getValueMicros());
                        if (adView3.getResponseInfo() != null) {
                            AzLogEventManager.logPaidAdImpression(context, adValue, adView3.getAdUnitId(), adView3.getResponseInfo(), AdType.BANNER);
                        }
                    });
                    if (callback != null) {
                        callback.onAdLoaded();
                    }
                }

                public void onAdClicked() {
                    super.onAdClicked();
                    if (Admob.this.disableAdResumeWhenClickAds) {
                        AppOpenManager.getInstance().disableAdResumeByClickAction();
                    }
                    AzLogEventManager.logClickAdsEvent(appCtx, id);
                    if (callback != null) {
                        callback.onAdClicked();
                    }
                }
            });
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private AdSize getAdSize(Activity mActivity, Boolean useInlineAdaptive, int maxHeight, String collapsibleGravity) {
        int deviceWidthPixels;
        DisplayMetrics displayMetrics = mActivity.getResources().getDisplayMetrics();
        if (Build.VERSION.SDK_INT >= 30) {
            WindowMetrics windowMetrics = mActivity.getWindowManager().getCurrentWindowMetrics();
            deviceWidthPixels = windowMetrics.getBounds().width();
        } else {
            deviceWidthPixels = displayMetrics.widthPixels;
        }
        float density = displayMetrics.density;
        int deviceWidth = (int) (deviceWidthPixels / density);
        if (useInlineAdaptive.booleanValue()) {
            return AdSize.getInlineAdaptiveBannerAdSize(deviceWidth, maxHeight);
        }
        if (collapsibleGravity != null && !collapsibleGravity.isEmpty()) {
            return AdSize.getCurrentOrientationAnchoredAdaptiveBannerAdSize(mActivity, deviceWidth);
        }
        return AdSize.getLargeAnchoredAdaptiveBannerAdSize(mActivity, deviceWidth);
    }

    private AdSize getAdSize(Activity mActivity, Boolean useInlineAdaptive, String collapsibleGravity) {
        int deviceWidthPixels;
        DisplayMetrics displayMetrics = mActivity.getResources().getDisplayMetrics();
        if (Build.VERSION.SDK_INT >= 30) {
            WindowMetrics windowMetrics = mActivity.getWindowManager().getCurrentWindowMetrics();
            deviceWidthPixels = windowMetrics.getBounds().width();
        } else {
            deviceWidthPixels = displayMetrics.widthPixels;
        }
        float density = displayMetrics.density;
        int deviceWidth = (int) (deviceWidthPixels / density);
        if (useInlineAdaptive.booleanValue()) {
            return AdSize.getCurrentOrientationInlineAdaptiveBannerAdSize(mActivity, deviceWidth);
        }
        if (collapsibleGravity != null && !collapsibleGravity.isEmpty()) {
            return AdSize.getCurrentOrientationAnchoredAdaptiveBannerAdSize(mActivity, deviceWidth);
        }
        return AdSize.getLargeAnchoredAdaptiveBannerAdSize(mActivity, deviceWidth);
    }

    private AdSize getAdSizeFull(Activity mActivity, Boolean useInlineAdaptive, int maxHeight, String collapsibleGravity, Boolean useLargeAnchored) {
        int deviceWidthPixels;
        DisplayMetrics displayMetrics = mActivity.getResources().getDisplayMetrics();
        if (Build.VERSION.SDK_INT >= 30) {
            WindowMetrics windowMetrics = mActivity.getWindowManager().getCurrentWindowMetrics();
            deviceWidthPixels = windowMetrics.getBounds().width();
        } else {
            deviceWidthPixels = displayMetrics.widthPixels;
        }
        int deviceWidth = (int) (deviceWidthPixels / displayMetrics.density);
        if (useInlineAdaptive.booleanValue()) {
            if (maxHeight > 0) {
                return AdSize.getInlineAdaptiveBannerAdSize(deviceWidth, maxHeight);
            }
            return AdSize.getCurrentOrientationInlineAdaptiveBannerAdSize(mActivity, deviceWidth);
        }
        if (collapsibleGravity != null && !collapsibleGravity.isEmpty()) {
            return AdSize.getCurrentOrientationAnchoredAdaptiveBannerAdSize(mActivity, deviceWidth);
        }
        if (useLargeAnchored.booleanValue()) {
            return AdSize.getLargeAnchoredAdaptiveBannerAdSize(mActivity, deviceWidth);
        }
        return AdSize.getCurrentOrientationAnchoredAdaptiveBannerAdSize(mActivity, deviceWidth);
    }

    private AdRequest getAdRequestForCollapsibleBanner(String gravity) {
        AdRequest.Builder builder = new AdRequest.Builder();
        Bundle admobExtras = new Bundle();
        admobExtras.putString("collapsible", gravity);
        builder.addNetworkExtrasBundle(AdMobAdapter.class, admobExtras);
        return builder.build();
    }

    public void loadNative(Activity mActivity, String id) {
        FrameLayout frameLayout = (FrameLayout) mActivity.findViewById(R.id.fl_adplaceholder);
        ShimmerFrameLayout containerShimmer = (ShimmerFrameLayout) mActivity.findViewById(R.id.shimmer_container_native);
        loadNative(mActivity, containerShimmer, frameLayout, id, R.layout.custom_native_admob_free_size);
    }

    public void loadNativeFragment(Activity mActivity, String id, View parent) {
        FrameLayout frameLayout = (FrameLayout) parent.findViewById(R.id.fl_adplaceholder);
        ShimmerFrameLayout containerShimmer = (ShimmerFrameLayout) parent.findViewById(R.id.shimmer_container_native);
        loadNative(mActivity, containerShimmer, frameLayout, id, R.layout.custom_native_admob_free_size);
    }

    public void loadSmallNative(Activity mActivity, String adUnitId) {
        FrameLayout frameLayout = (FrameLayout) mActivity.findViewById(R.id.fl_adplaceholder);
        ShimmerFrameLayout containerShimmer = (ShimmerFrameLayout) mActivity.findViewById(R.id.shimmer_container_native);
        loadNative(mActivity, containerShimmer, frameLayout, adUnitId, R.layout.custom_native_admod_medium);
    }

    public void loadSmallNativeFragment(Activity mActivity, String adUnitId, View parent) {
        FrameLayout frameLayout = (FrameLayout) parent.findViewById(R.id.fl_adplaceholder);
        ShimmerFrameLayout containerShimmer = (ShimmerFrameLayout) parent.findViewById(R.id.shimmer_container_native);
        loadNative(mActivity, containerShimmer, frameLayout, adUnitId, R.layout.custom_native_admod_medium);
    }

    public void loadNativeAd(Context context, final String id, final AdCallback callback) {
        if (Arrays.asList(context.getResources().getStringArray(R.array.list_id_test)).contains(id)) {
            showTestIdAlert(context, NATIVE_ADS, id);
        }
        if (AppPurchase.getInstance().isPurchased(context)) {
            return;
        }
        final Context appCtx = context.getApplicationContext();
        VideoOptions videoOptions = new VideoOptions.Builder().setStartMuted(true).build();
        NativeAdOptions adOptions = new NativeAdOptions.Builder().setVideoOptions(videoOptions).build();
        AdLoader adLoader = new AdLoader.Builder(context, id).forNativeAd(nativeAd -> {
            callback.onUnifiedNativeAdLoaded(nativeAd);
            nativeAd.setOnPaidEventListener(adValue -> {
                AppLogger.INSTANCE.d(TAG, "OnPaidEvent loadNativeAd:" + adValue.getValueMicros());
                if (nativeAd.getResponseInfo() != null) {
                    AzLogEventManager.logPaidAdImpression(appCtx, adValue, id, nativeAd.getResponseInfo(), AdType.NATIVE);
                }
            });
        }).withAdListener(new AdListener() { // from class: com.ads.control.admob.Admob.11
            public void onAdFailedToLoad(@NonNull LoadAdError error) {
                AppLogger.INSTANCE.e(Admob.TAG, "NativeAd onAdFailedToLoad: " + error.getMessage());
                callback.onAdFailedToLoad(error);
            }

            public void onAdImpression() {
                super.onAdImpression();
                AzLogEventManager.onTrackImpression();
                AppLogger.INSTANCE.d(Admob.TAG, "native onAdImpression");
                if (callback != null) {
                    callback.onAdImpression();
                }
            }

            public void onAdClicked() {
                super.onAdClicked();
                if (Admob.this.disableAdResumeWhenClickAds) {
                    AppOpenManager.getInstance().disableAdResumeByClickAction();
                }
                if (callback != null) {
                    callback.onAdClicked();
                    AppLogger.INSTANCE.d(Admob.TAG, "onAdClicked");
                }
                AzLogEventManager.logClickAdsEvent(appCtx, id);
            }
        }).withNativeAdOptions(adOptions).build();
        adLoader.loadAd(getAdRequest());
    }

    public void loadNativeAd(Context context, final String id, final AdCallback callback, int maxNumberOfAds) {
        if (Arrays.asList(context.getResources().getStringArray(R.array.list_id_test)).contains(id)) {
            showTestIdAlert(context, NATIVE_ADS, id);
        }
        if (AppPurchase.getInstance().isPurchased(context)) {
            return;
        }
        final Context appCtx = context.getApplicationContext();
        VideoOptions videoOptions = new VideoOptions.Builder().setStartMuted(true).build();
        NativeAdOptions adOptions = new NativeAdOptions.Builder().setVideoOptions(videoOptions).build();
        AdLoader adLoader = new AdLoader.Builder(context, id).forNativeAd(nativeAd -> {
            callback.onUnifiedNativeAdLoaded(nativeAd);
            nativeAd.setOnPaidEventListener(adValue -> {
                AppLogger.INSTANCE.d(TAG, "OnPaidEvent loadNativeAd:" + adValue.getValueMicros());
                if (nativeAd.getResponseInfo() != null) {
                    AzLogEventManager.logPaidAdImpression(appCtx, adValue, id, nativeAd.getResponseInfo(), AdType.NATIVE);
                }
            });
        }).withAdListener(new AdListener() { // from class: com.ads.control.admob.Admob.12
            public void onAdFailedToLoad(@NonNull LoadAdError error) {
                AppLogger.INSTANCE.e(Admob.TAG, "NativeAd onAdFailedToLoad: " + error.getMessage());
                callback.onAdFailedToLoad(error);
            }

            public void onAdImpression() {
                super.onAdImpression();
                AzLogEventManager.onTrackImpression();
                AppLogger.INSTANCE.d(Admob.TAG, "native onAdImpression");
                if (callback != null) {
                    callback.onAdImpression();
                }
            }

            public void onAdClicked() {
                super.onAdClicked();
                if (Admob.this.disableAdResumeWhenClickAds) {
                    AppOpenManager.getInstance().disableAdResumeByClickAction();
                }
                if (callback != null) {
                    callback.onAdClicked();
                    AppLogger.INSTANCE.d(Admob.TAG, "onAdClicked");
                }
                AzLogEventManager.logClickAdsEvent(appCtx, id);
            }
        }).withNativeAdOptions(adOptions).build();
        adLoader.loadAds(getAdRequest(), maxNumberOfAds);
    }

    public void loadNativeFullScreen(Context context, final String id, final AdCallback callback) {
        if (Arrays.asList(context.getResources().getStringArray(R.array.list_id_test)).contains(id)) {
            showTestIdAlert(context, NATIVE_ADS, id);
        }
        if (AppPurchase.getInstance().isPurchased(context)) {
            return;
        }
        final Context appCtx = context.getApplicationContext();
        VideoOptions videoOptions = new VideoOptions.Builder().setStartMuted(false).build();
        NativeAdOptions adOptions = new NativeAdOptions.Builder().setMediaAspectRatio(INTERS_ADS).setVideoOptions(videoOptions).build();
        AdLoader adLoader = new AdLoader.Builder(context, id).forNativeAd(nativeAd -> {
            callback.onUnifiedNativeAdLoaded(nativeAd);
            nativeAd.setOnPaidEventListener(adValue -> {
                AppLogger.INSTANCE.d(TAG, "OnPaidEvent loadNativeFullScreen:" + adValue.getValueMicros());
                if (nativeAd.getResponseInfo() != null) {
                    AzLogEventManager.logPaidAdImpression(appCtx, adValue, id, nativeAd.getResponseInfo(), AdType.NATIVE);
                }
            });
        }).withAdListener(new AdListener() { // from class: com.ads.control.admob.Admob.13
            public void onAdFailedToLoad(@NonNull LoadAdError error) {
                AppLogger.INSTANCE.e(Admob.TAG, "loadNativeFullScreen onAdFailedToLoad: " + error.getMessage());
                callback.onAdFailedToLoad(error);
            }

            public void onAdImpression() {
                super.onAdImpression();
                AzLogEventManager.onTrackImpression();
                AppLogger.INSTANCE.d(Admob.TAG, "loadNativeFullScreen onAdImpression");
                if (callback != null) {
                    callback.onAdImpression();
                }
            }

            public void onAdClicked() {
                super.onAdClicked();
                if (Admob.this.disableAdResumeWhenClickAds) {
                    AppOpenManager.getInstance().disableAdResumeByClickAction();
                }
                if (callback != null) {
                    callback.onAdClicked();
                    AppLogger.INSTANCE.d(Admob.TAG, "loadNativeFullScreen onAdClicked");
                }
                AzLogEventManager.logClickAdsEvent(appCtx, id);
            }
        }).withNativeAdOptions(adOptions).build();
        adLoader.loadAd(getAdRequest());
    }

    public void loadNativeAds(Context context, final String id, final AdCallback callback, int countAd) {
        if (Arrays.asList(context.getResources().getStringArray(R.array.list_id_test)).contains(id)) {
            showTestIdAlert(context, NATIVE_ADS, id);
        }
        if (AppPurchase.getInstance().isPurchased(context)) {
            callback.onAdClosed();
            return;
        }
        final Context appCtx = context.getApplicationContext();
        VideoOptions videoOptions = new VideoOptions.Builder().setStartMuted(true).build();
        NativeAdOptions adOptions = new NativeAdOptions.Builder().setVideoOptions(videoOptions).build();
        AdLoader adLoader = new AdLoader.Builder(context, id).forNativeAd(nativeAd -> {
            callback.onUnifiedNativeAdLoaded(nativeAd);
            nativeAd.setOnPaidEventListener(adValue -> {
                AppLogger.INSTANCE.d(TAG, "OnPaidEvent loadNativeAds:" + adValue.getValueMicros());
                if (nativeAd.getResponseInfo() != null) {
                    AzLogEventManager.logPaidAdImpression(appCtx, adValue, id, nativeAd.getResponseInfo(), AdType.NATIVE);
                }
            });
        }).withAdListener(new AdListener() { // from class: com.ads.control.admob.Admob.14
            public void onAdFailedToLoad(@NonNull LoadAdError error) {
                AppLogger.INSTANCE.e(Admob.TAG, "NativeAd onAdFailedToLoad: " + error.getMessage());
                callback.onAdFailedToLoad(error);
            }

            public void onAdClicked() {
                super.onAdClicked();
                if (Admob.this.disableAdResumeWhenClickAds) {
                    AppOpenManager.getInstance().disableAdResumeByClickAction();
                }
                if (callback != null) {
                    callback.onAdClicked();
                    AppLogger.INSTANCE.d(Admob.TAG, "onAdClicked");
                }
                AzLogEventManager.logClickAdsEvent(appCtx, id);
            }
        }).withNativeAdOptions(adOptions).build();
        adLoader.loadAds(getAdRequest(), countAd);
    }

    private void loadNative(Context context, final ShimmerFrameLayout containerShimmer, final FrameLayout frameLayout, final String id, int layout) {
        if (Arrays.asList(context.getResources().getStringArray(R.array.list_id_test)).contains(id)) {
            showTestIdAlert(context, NATIVE_ADS, id);
        }
        if (AppPurchase.getInstance().isPurchased(context)) {
            containerShimmer.setVisibility(8);
            return;
        }
        final Context appCtx = context.getApplicationContext();
        frameLayout.removeAllViews();
        frameLayout.setVisibility(8);
        containerShimmer.setVisibility(0);
        containerShimmer.startShimmer();
        VideoOptions videoOptions = new VideoOptions.Builder().setStartMuted(true).build();
        NativeAdOptions adOptions = new NativeAdOptions.Builder().setVideoOptions(videoOptions).build();
        AdLoader adLoader = new AdLoader.Builder(context, id).forNativeAd(nativeAd -> {
            containerShimmer.stopShimmer();
            containerShimmer.setVisibility(8);
            frameLayout.setVisibility(0);
            NativeAdView adView = LayoutInflater.from(context).inflate(layout, (ViewGroup) null);
            nativeAd.setOnPaidEventListener(adValue -> {
                AppLogger.INSTANCE.d(TAG, "OnPaidEvent loadNative:" + adValue.getValueMicros());
                if (nativeAd.getResponseInfo() != null) {
                    AzLogEventManager.logPaidAdImpression(appCtx, adValue, id, nativeAd.getResponseInfo(), AdType.NATIVE);
                }
            });
            populateUnifiedNativeAdView(nativeAd, adView);
            frameLayout.removeAllViews();
            frameLayout.addView(adView);
        }).withAdListener(new AdListener() { // from class: com.ads.control.admob.Admob.15
            public void onAdFailedToLoad(@NonNull LoadAdError error) {
                AppLogger.INSTANCE.e(Admob.TAG, "onAdFailedToLoad: " + error.getMessage());
                containerShimmer.stopShimmer();
                containerShimmer.setVisibility(8);
                frameLayout.setVisibility(8);
            }

            public void onAdClicked() {
                super.onAdClicked();
                if (Admob.this.disableAdResumeWhenClickAds) {
                    AppOpenManager.getInstance().disableAdResumeByClickAction();
                }
                AzLogEventManager.logClickAdsEvent(appCtx, id);
            }
        }).withNativeAdOptions(adOptions).build();
        adLoader.loadAd(getAdRequest());
    }

    private void loadNative(Context context, final ShimmerFrameLayout containerShimmer, final FrameLayout frameLayout, final String id, int layout, final AdCallback callback) {
        if (Arrays.asList(context.getResources().getStringArray(R.array.list_id_test)).contains(id)) {
            showTestIdAlert(context, NATIVE_ADS, id);
        }
        if (AppPurchase.getInstance().isPurchased(context)) {
            containerShimmer.setVisibility(8);
            return;
        }
        final Context appCtx = context.getApplicationContext();
        frameLayout.removeAllViews();
        frameLayout.setVisibility(8);
        containerShimmer.setVisibility(0);
        containerShimmer.startShimmer();
        VideoOptions videoOptions = new VideoOptions.Builder().setStartMuted(true).build();
        NativeAdOptions adOptions = new NativeAdOptions.Builder().setVideoOptions(videoOptions).build();
        AdLoader adLoader = new AdLoader.Builder(context, id).forNativeAd(nativeAd -> {
            containerShimmer.stopShimmer();
            containerShimmer.setVisibility(8);
            frameLayout.setVisibility(0);
            NativeAdView adView = LayoutInflater.from(context).inflate(layout, (ViewGroup) null);
            nativeAd.setOnPaidEventListener(adValue -> {
                AppLogger.INSTANCE.d(TAG, "OnPaidEvent Native:" + adValue.getValueMicros());
                if (nativeAd.getResponseInfo() != null) {
                    AzLogEventManager.logPaidAdImpression(appCtx, adValue, id, nativeAd.getResponseInfo(), AdType.NATIVE);
                }
            });
            populateUnifiedNativeAdView(nativeAd, adView);
            frameLayout.removeAllViews();
            frameLayout.addView(adView);
        }).withAdListener(new AdListener() { // from class: com.ads.control.admob.Admob.16
            public void onAdFailedToLoad(@NonNull LoadAdError error) {
                AppLogger.INSTANCE.e(Admob.TAG, "onAdFailedToLoad: " + error.getMessage());
                containerShimmer.stopShimmer();
                containerShimmer.setVisibility(8);
                frameLayout.setVisibility(8);
            }

            public void onAdClicked() {
                super.onAdClicked();
                if (Admob.this.disableAdResumeWhenClickAds) {
                    AppOpenManager.getInstance().disableAdResumeByClickAction();
                }
                if (callback != null) {
                    callback.onAdClicked();
                    AppLogger.INSTANCE.d(Admob.TAG, "onAdClicked");
                }
                AzLogEventManager.logClickAdsEvent(appCtx, id);
            }
        }).withNativeAdOptions(adOptions).build();
        adLoader.loadAd(getAdRequest());
    }

    public void populateUnifiedNativeAdView(NativeAd nativeAd, NativeAdView adView) {
        adView.setMediaView(adView.findViewById(R.id.ad_media));
        adView.setHeadlineView(adView.findViewById(R.id.ad_headline));
        adView.setBodyView(adView.findViewById(R.id.ad_body));
        adView.setCallToActionView(adView.findViewById(R.id.ad_call_to_action));
        adView.setIconView(adView.findViewById(R.id.ad_app_icon));
        adView.setPriceView(adView.findViewById(R.id.ad_price));
        adView.setStarRatingView(adView.findViewById(R.id.ad_stars));
        adView.setAdvertiserView(adView.findViewById(R.id.ad_advertiser));
        try {
            if (adView.getHeadlineView() != null) {
                ((TextView) adView.getHeadlineView()).setText(nativeAd.getHeadline());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        try {
            if (nativeAd.getBody() == null) {
                if (adView.getBodyView() != null) {
                    adView.getBodyView().setVisibility(REWARD_ADS);
                }
            } else if (adView.getBodyView() != null) {
                adView.getBodyView().setVisibility(0);
                ((TextView) adView.getBodyView()).setText(nativeAd.getBody());
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        try {
            if (nativeAd.getCallToAction() == null) {
                ((View) Objects.requireNonNull(adView.getCallToActionView())).setVisibility(REWARD_ADS);
            } else {
                ((View) Objects.requireNonNull(adView.getCallToActionView())).setVisibility(0);
                ((TextView) adView.getCallToActionView()).setText(nativeAd.getCallToAction());
            }
        } catch (Exception e3) {
            e3.printStackTrace();
        }
        try {
            if (nativeAd.getIcon() == null) {
                ((View) Objects.requireNonNull(adView.getIconView())).setVisibility(8);
            } else if (adView.getIconView() != null) {
                ((ImageView) adView.getIconView()).setImageDrawable(nativeAd.getIcon().getDrawable());
                adView.getIconView().setVisibility(0);
            }
        } catch (Exception e4) {
            e4.printStackTrace();
        }
        try {
            if (nativeAd.getPrice() == null) {
                ((View) Objects.requireNonNull(adView.getPriceView())).setVisibility(REWARD_ADS);
            } else {
                ((View) Objects.requireNonNull(adView.getPriceView())).setVisibility(0);
                ((TextView) adView.getPriceView()).setText(nativeAd.getPrice());
            }
        } catch (Exception e5) {
            e5.printStackTrace();
        }
        try {
            if (nativeAd.getStarRating() == null) {
                ((View) Objects.requireNonNull(adView.getStarRatingView())).setVisibility(REWARD_ADS);
            } else {
                ((RatingBar) Objects.requireNonNull(adView.getStarRatingView())).setRating(nativeAd.getStarRating().floatValue());
                adView.getStarRatingView().setVisibility(0);
            }
        } catch (Exception e6) {
            e6.printStackTrace();
        }
        try {
            if (nativeAd.getAdvertiser() == null) {
                if (adView.getAdvertiserView() != null) {
                    adView.getAdvertiserView().setVisibility(REWARD_ADS);
                }
            } else if (adView.getAdvertiserView() != null) {
                ((TextView) adView.getAdvertiserView()).setText(nativeAd.getAdvertiser());
                adView.getAdvertiserView().setVisibility(0);
            }
        } catch (Exception e7) {
            e7.printStackTrace();
        }
        adView.setNativeAd(nativeAd);
    }

    public void initRewardAds(Context context, String id, @NonNull final AdCallback callback) {
        if (Arrays.asList(context.getResources().getStringArray(R.array.list_id_test)).contains(id)) {
            showTestIdAlert(context, REWARD_ADS, id);
        }
        if (AppPurchase.getInstance().isPurchased(context) || AppPurchase.getInstance().isPurchased(context)) {
            return;
        }
        final Context appCtx = context.getApplicationContext();
        RewardedAd.load(context, id, getAdRequest(), new RewardedAdLoadCallback() { // from class: com.ads.control.admob.Admob.17
            public void onAdLoaded(@NonNull RewardedAd rewardedAd) {
                rewardedAd.setImmersiveMode(true);
                AppLogger.INSTANCE.d(Admob.TAG, "RewardedAd onAdLoaded: ");
                Context context2 = appCtx;
                rewardedAd.setOnPaidEventListener(adValue -> {
                    AppLogger.INSTANCE.d(Admob.TAG, "OnPaidEvent Reward:" + adValue.getValueMicros());
                    AzLogEventManager.logPaidAdImpression(context2, adValue, rewardedAd.getAdUnitId(), rewardedAd.getResponseInfo(), AdType.REWARDED);
                });
                callback.onRewardAdLoaded(rewardedAd);
            }

            public void onAdFailedToLoad(@NonNull LoadAdError loadAdError) {
                callback.onAdFailedToLoad(loadAdError);
                AppLogger.INSTANCE.e(Admob.TAG, "RewardedAd onAdFailedToLoad: " + loadAdError.getMessage());
            }
        });
    }

    public void getRewardInterstitial(Context context, String id, @NonNull final AdCallback callback) {
        if (Arrays.asList(context.getResources().getStringArray(R.array.list_id_test)).contains(id)) {
            showTestIdAlert(context, REWARD_ADS, id);
        }
        if (AppPurchase.getInstance().isPurchased(context) || AppPurchase.getInstance().isPurchased(context)) {
            return;
        }
        final Context appCtx = context.getApplicationContext();
        RewardedInterstitialAd.load(context, id, getAdRequest(), new RewardedInterstitialAdLoadCallback() { // from class: com.ads.control.admob.Admob.18
            public void onAdLoaded(@NonNull RewardedInterstitialAd rewardedAd) {
                rewardedAd.setImmersiveMode(true);
                callback.onRewardAdLoaded(rewardedAd);
                AppLogger.INSTANCE.i(Admob.TAG, "RewardInterstitial onAdLoaded ");
                Context context2 = appCtx;
                rewardedAd.setOnPaidEventListener(adValue -> {
                    AppLogger.INSTANCE.d(Admob.TAG, "OnPaidEvent Reward:" + adValue.getValueMicros());
                    AzLogEventManager.logPaidAdImpression(context2, adValue, rewardedAd.getAdUnitId(), rewardedAd.getResponseInfo(), AdType.REWARDED);
                });
            }

            public void onAdFailedToLoad(@NonNull LoadAdError loadAdError) {
                callback.onAdFailedToLoad(loadAdError);
                AppLogger.INSTANCE.e(Admob.TAG, "RewardInterstitial onAdFailedToLoad: " + loadAdError.getMessage());
            }
        });
    }

    public void showRewardInterstitial(Activity activity, final RewardedInterstitialAd rewardedInterstitialAd, final RewardCallback adCallback) {
        if (AppPurchase.getInstance().isPurchased(activity)) {
            adCallback.onUserEarnedReward(null);
            return;
        }
        final Context appCtx = activity.getApplicationContext();
        if (rewardedInterstitialAd == null) {
            adCallback.onRewardedAdFailedToShow(0);
        } else {
            rewardedInterstitialAd.setFullScreenContentCallback(new FullScreenContentCallback() { // from class: com.ads.control.admob.Admob.19
                public void onAdDismissedFullScreenContent() {
                    super.onAdDismissedFullScreenContent();
                    if (adCallback != null) {
                        adCallback.onRewardedAdClosed();
                    }
                    AppOpenManager.getInstance().setInterstitialShowing(false);
                }

                public void onAdFailedToShowFullScreenContent(@NonNull AdError adError) {
                    super.onAdFailedToShowFullScreenContent(adError);
                    if (adCallback != null) {
                        adCallback.onRewardedAdFailedToShow(adError.getCode());
                    }
                }

                public void onAdShowedFullScreenContent() {
                    super.onAdShowedFullScreenContent();
                    AppOpenManager.getInstance().setInterstitialShowing(true);
                }

                public void onAdClicked() {
                    super.onAdClicked();
                    AzLogEventManager.logClickAdsEvent(appCtx, rewardedInterstitialAd.getAdUnitId());
                    if (Admob.this.disableAdResumeWhenClickAds) {
                        AppOpenManager.getInstance().disableAdResumeByClickAction();
                    }
                }
            });
            rewardedInterstitialAd.show(activity, rewardItem -> {
                if (adCallback != null) {
                    adCallback.onUserEarnedReward(rewardItem);
                }
            });
        }
    }

    public void showRewardAds(Activity activity, final RewardedAd rewardedAd, final RewardCallback adCallback) {
        if (AppPurchase.getInstance().isPurchased()) {
            adCallback.onUserEarnedReward(null);
            return;
        }
        final Context appCtx = activity.getApplicationContext();
        if (rewardedAd == null) {
            adCallback.onRewardedAdFailedToShow(0);
        } else {
            rewardedAd.setFullScreenContentCallback(new FullScreenContentCallback() { // from class: com.ads.control.admob.Admob.20
                public void onAdDismissedFullScreenContent() {
                    super.onAdDismissedFullScreenContent();
                    if (adCallback != null) {
                        adCallback.onRewardedAdClosed();
                    }
                    AppOpenManager.getInstance().setInterstitialShowing(false);
                }

                public void onAdFailedToShowFullScreenContent(@NonNull AdError adError) {
                    super.onAdFailedToShowFullScreenContent(adError);
                    if (adCallback != null) {
                        adCallback.onRewardedAdFailedToShow(adError.getCode());
                    }
                }

                public void onAdShowedFullScreenContent() {
                    super.onAdShowedFullScreenContent();
                    AppOpenManager.getInstance().setInterstitialShowing(true);
                }

                public void onAdClicked() {
                    super.onAdClicked();
                    if (Admob.this.disableAdResumeWhenClickAds) {
                        AppOpenManager.getInstance().disableAdResumeByClickAction();
                    }
                    if (adCallback != null) {
                        adCallback.onAdClicked();
                    }
                    AzLogEventManager.logClickAdsEvent(appCtx, rewardedAd.getAdUnitId());
                }

                public void onAdImpression() {
                    AzLogEventManager.onTrackImpression();
                    super.onAdImpression();
                    adCallback.onAdImpression();
                }
            });
            rewardedAd.show(activity, rewardItem -> {
                if (adCallback != null) {
                    adCallback.onUserEarnedReward(rewardItem);
                }
            });
        }
    }

    private void showLoadingDialogSafely(Activity activity) {
        this.isShowLoadingSplash = true;
        try {
            if (this.dialog != null && this.dialog.isShowing()) {
                this.dialog.dismiss();
                this.dialog = null;
            }
            this.dialog = new PrepareLoadingAdsDialog(activity);
            this.dialog.show();
        } catch (Exception e) {
        }
    }

    private void safeDismissDialog(Activity activity) {
        this.isShowLoadingSplash = false;
        if (this.dialog != null && this.dialog.isShowing() && !activity.isDestroyed()) {
            try {
                this.dialog.dismiss();
                this.dialog = null;
            } catch (Exception e) {
            }
        }
    }

    @SuppressLint({"HardwareIds"})
    public String getDeviceId(Activity activity) {
        String android_id = Settings.Secure.getString(activity.getContentResolver(), "android_id");
        return md5(android_id).toUpperCase();
    }

    private String md5(String s) throws NoSuchAlgorithmException {
        try {
            MessageDigest digest = MessageDigest.getInstance("MD5");
            digest.update(s.getBytes());
            byte[] messageDigest = digest.digest();
            StringBuilder hexString = new StringBuilder();
            for (byte b : messageDigest) {
                StringBuilder h = new StringBuilder(Integer.toHexString(255 & b));
                while (h.length() < 2) {
                    h.insert(0, "0");
                }
                hexString.append((CharSequence) h);
            }
            return hexString.toString();
        } catch (NoSuchAlgorithmException e) {
            e.printStackTrace();
            return "";
        }
    }

    private void showTestIdAlert(Context context, int typeAds, String id) {
        String str;
        switch (typeAds) {
            case 2:
                str = "Banner Ads: ";
                break;
            case INTERS_ADS /* 3 */:
                str = "Interstitial Ads: ";
                break;
            case REWARD_ADS /* 4 */:
                str = "Rewarded Ads: ";
                break;
            case NATIVE_ADS /* 5 */:
                str = "Native Ads: ";
                break;
            default:
                str = "";
                break;
        }
        String content = str;
        Notification notification = new NotificationCompat.Builder(context, "warning_ads").setContentTitle("Found test ad id").setContentText(content + id).setSmallIcon(R.drawable.ic_warning).build();
        NotificationManagerCompat notificationManager = NotificationManagerCompat.from(context);
        notification.flags |= 16;
        if (Build.VERSION.SDK_INT >= 26) {
            NotificationChannel channel = new NotificationChannel("warning_ads", "Warning Ads", 2);
            notificationManager.createNotificationChannel(channel);
        }
        notificationManager.notify(typeAds, notification);
        AppLogger.INSTANCE.e(TAG, "Found test ad id on debug : " + AppUtil.VARIANT_DEV);
        if (!AppUtil.VARIANT_DEV.booleanValue()) {
            AppLogger.INSTANCE.e(TAG, "Found test ad id on environment production. use test id only for develop environment ");
            throw new RuntimeException("Found test ad id on environment production. Id found: " + id);
        }
    }
}
