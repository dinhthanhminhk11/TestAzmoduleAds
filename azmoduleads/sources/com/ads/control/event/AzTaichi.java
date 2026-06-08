package com.ads.control.event;

import android.content.Context;
import android.os.Bundle;
import com.ads.control.admob.Admob;
import com.ads.control.billing.AppPurchase;
import com.ads.control.funtion.AdType;
import com.ads.control.util.AppLogger;
import com.ads.control.util.SharePreferenceUtils;
import com.google.android.gms.ads.AdValue;
import java.util.Calendar;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: AzTaichi.kt */
@Metadata(mv = {AppPurchase.TYPE_IAP.SUBSCRIPTION, 3, Admob.SPLASH_ADS}, k = 1, xi = 48, d1 = {"��L\n\u0002\u0018\u0002\n\u0002\u0010��\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0006\n��\n\u0002\u0010\b\n��\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0004\bÆ\u0002\u0018��2\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\bH\u0007J\b\u0010\u0011\u001a\u00020\fH\u0007J \u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018H\u0007J \u0010\u0019\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018H\u0007J \u0010\u001a\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u001b\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u0018H\u0002J \u0010\u001c\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u001b\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u0018H\u0002J \u0010\u001d\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u001e\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u0018H\u0002J\b\u0010\u001f\u001a\u00020 H\u0002J\u0018\u0010!\u001a\u00020\n2\u0006\u0010\"\u001a\u00020 2\u0006\u0010#\u001a\u00020 H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n��R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n��R\u000e\u0010\u0007\u001a\u00020\bX\u0082T¢\u0006\u0002\n��R\u000e\u0010\t\u001a\u00020\nX\u0082T¢\u0006\u0002\n��R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n��R\u000e\u0010\r\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n��R\u000e\u0010\u000e\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n��¨\u0006$"}, d2 = {"Lcom/ads/control/event/AzTaichi;", "", "<init>", "()V", "TAG", "", "EVENT_DAILY_ADS_REVENUE", "DEFAULT_REVENUE_THRESHOLD_USD", "", "DEFAULT_DAY2_IMPRESSION_THRESHOLD", "", "enableTaichi", "", "revenueThresholdUsd", "day2ImpressionThreshold", "configure", "", "isEnabled", "onTrackingPaidImpression", "context", "Landroid/content/Context;", "adValue", "Lcom/google/android/gms/ads/AdValue;", "adFormat", "Lcom/ads/control/funtion/AdType;", "onTrackingDailyRevenue", "handleDay1", "revenueUsd", "handleDay2", "logDailyAdsRevenueEvent", "totalRevenueUsd", "getLocalDayTimestamp", "", "getDayNumber", "firstDayTimestamp", "currentDayTimestamp", "ads_release"})
/* loaded from: azmoduleads-1.2.6.aar:classes.jar:com/ads/control/event/AzTaichi.class */
public final class AzTaichi {

    @NotNull
    private static final String TAG = "AzTaichi";

    @NotNull
    private static final String EVENT_DAILY_ADS_REVENUE = "Daily_Ads_Revenue";
    private static boolean enableTaichi;

    @NotNull
    public static final AzTaichi INSTANCE = new AzTaichi();
    private static final double DEFAULT_REVENUE_THRESHOLD_USD = 0.01d;
    private static double revenueThresholdUsd = DEFAULT_REVENUE_THRESHOLD_USD;
    private static final int DEFAULT_DAY2_IMPRESSION_THRESHOLD = 10;
    private static int day2ImpressionThreshold = DEFAULT_DAY2_IMPRESSION_THRESHOLD;

    @JvmStatic
    @JvmOverloads
    public static final void configure(boolean enableTaichi2, int day2ImpressionThreshold2) {
        configure$default(enableTaichi2, day2ImpressionThreshold2, 0.0d, 4, null);
    }

    @JvmStatic
    @JvmOverloads
    public static final void configure(boolean enableTaichi2) {
        configure$default(enableTaichi2, 0, 0.0d, 6, null);
    }

    private AzTaichi() {
    }

    public static /* synthetic */ void configure$default(boolean z, int i, double d, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = DEFAULT_DAY2_IMPRESSION_THRESHOLD;
        }
        if ((i2 & 4) != 0) {
            d = 0.01d;
        }
        configure(z, i, d);
    }

    @JvmStatic
    @JvmOverloads
    public static final void configure(boolean enableTaichi2, int day2ImpressionThreshold2, double revenueThresholdUsd2) {
        enableTaichi = enableTaichi2;
        day2ImpressionThreshold = day2ImpressionThreshold2;
        revenueThresholdUsd = revenueThresholdUsd2;
    }

    @JvmStatic
    public static final boolean isEnabled() {
        return enableTaichi;
    }

    @JvmStatic
    public static final void onTrackingPaidImpression(@NotNull Context context, @NotNull AdValue adValue, @NotNull AdType adFormat) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(adValue, "adValue");
        Intrinsics.checkNotNullParameter(adFormat, "adFormat");
        if (enableTaichi) {
            double revenueUsd = adValue.getValueMicros() / 1000000.0d;
            Bundle $this$onTrackingPaidImpression_u24lambda_u240 = new Bundle();
            $this$onTrackingPaidImpression_u24lambda_u240.putString("ad_platform", "Admob");
            $this$onTrackingPaidImpression_u24lambda_u240.putString("ad_format", adFormat.toString());
            $this$onTrackingPaidImpression_u24lambda_u240.putString("currency", "USD");
            $this$onTrackingPaidImpression_u24lambda_u240.putDouble("value", revenueUsd);
            FirebaseAnalyticsUtil.logEventTracking(context, "azura_paid_ad_impression", $this$onTrackingPaidImpression_u24lambda_u240);
        }
    }

    @JvmStatic
    public static final void onTrackingDailyRevenue(@NotNull Context context, @NotNull AdValue adValue, @NotNull AdType adFormat) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(adValue, "adValue");
        Intrinsics.checkNotNullParameter(adFormat, "adFormat");
        if (enableTaichi) {
            if (SharePreferenceUtils.isDailyAdsRevenueLogged(context)) {
                AppLogger.INSTANCE.d(TAG, "Daily_Ads_Revenue event already logged, skipping");
                return;
            }
            double revenueUsd = adValue.getValueMicros() / 1000000.0d;
            long currentDayTimestamp = INSTANCE.getLocalDayTimestamp();
            long firstImpressionDay = SharePreferenceUtils.getFirstImpressionDay(context);
            if (firstImpressionDay == 0) {
                SharePreferenceUtils.setFirstImpressionDay(context, currentDayTimestamp);
                firstImpressionDay = currentDayTimestamp;
                AppLogger.INSTANCE.d(TAG, "First impression day set: " + firstImpressionDay);
            }
            int dayNumber = INSTANCE.getDayNumber(firstImpressionDay, currentDayTimestamp);
            AppLogger appLogger = AppLogger.INSTANCE;
            appLogger.d(TAG, "Current day number: " + dayNumber + ", revenue: " + revenueUsd + " USD, format: " + appLogger);
            switch (dayNumber) {
                case 1:
                    INSTANCE.handleDay1(context, revenueUsd, adFormat);
                    break;
                case AppPurchase.TYPE_IAP.SUBSCRIPTION /* 2 */:
                    INSTANCE.handleDay2(context, revenueUsd, adFormat);
                    break;
            }
        }
    }

    private final void handleDay1(Context context, double revenueUsd, AdType adFormat) {
        SharePreferenceUtils.addDay1Revenue(context, revenueUsd);
        double totalRevenue = SharePreferenceUtils.getDay1Revenue(context);
        AppLogger.INSTANCE.d(TAG, "Day 1 - Total accumulated revenue: " + totalRevenue + " USD");
        if (totalRevenue > revenueThresholdUsd) {
            logDailyAdsRevenueEvent(context, totalRevenue, adFormat);
        }
    }

    private final void handleDay2(Context context, double revenueUsd, AdType adFormat) {
        int impressionCount = SharePreferenceUtils.incrementDay2Impressions(context);
        double day1Revenue = SharePreferenceUtils.getDay1Revenue(context);
        AppLogger.INSTANCE.d(TAG, "Day 2+ - Impression count: " + impressionCount + ", Day 1 revenue: " + day1Revenue + " USD");
        if (impressionCount >= day2ImpressionThreshold) {
            double totalRevenue = day1Revenue + revenueUsd;
            logDailyAdsRevenueEvent(context, totalRevenue, adFormat);
        }
    }

    private final void logDailyAdsRevenueEvent(Context context, double totalRevenueUsd, AdType adFormat) {
        if (SharePreferenceUtils.isDailyAdsRevenueLogged(context)) {
            AppLogger.INSTANCE.d(TAG, "Event already logged (race condition prevented)");
            return;
        }
        SharePreferenceUtils.setDailyAdsRevenueLogged(context);
        Bundle $this$logDailyAdsRevenueEvent_u24lambda_u240 = new Bundle();
        $this$logDailyAdsRevenueEvent_u24lambda_u240.putString("ad_platform", "Admob");
        $this$logDailyAdsRevenueEvent_u24lambda_u240.putString("ad_format", adFormat.toString());
        $this$logDailyAdsRevenueEvent_u24lambda_u240.putString("currency", "USD");
        $this$logDailyAdsRevenueEvent_u24lambda_u240.putDouble("value", totalRevenueUsd);
        FirebaseAnalyticsUtil.logEventTracking(context, EVENT_DAILY_ADS_REVENUE, $this$logDailyAdsRevenueEvent_u24lambda_u240);
        AppLogger.INSTANCE.d(TAG, "Daily_Ads_Revenue event logged, value: " + totalRevenueUsd + " USD");
    }

    private final long getLocalDayTimestamp() {
        Calendar $this$getLocalDayTimestamp_u24lambda_u240 = Calendar.getInstance(TimeZone.getDefault());
        $this$getLocalDayTimestamp_u24lambda_u240.set(11, 0);
        $this$getLocalDayTimestamp_u24lambda_u240.set(12, 0);
        $this$getLocalDayTimestamp_u24lambda_u240.set(13, 0);
        $this$getLocalDayTimestamp_u24lambda_u240.set(14, 0);
        return $this$getLocalDayTimestamp_u24lambda_u240.getTimeInMillis();
    }

    private final int getDayNumber(long firstDayTimestamp, long currentDayTimestamp) {
        long diffMillis = currentDayTimestamp - firstDayTimestamp;
        int diffDays = (int) (diffMillis / 86400000);
        return diffDays + 1;
    }
}
