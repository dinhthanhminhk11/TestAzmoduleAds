package com.ads.control.util;

import android.content.Context;
import android.content.SharedPreferences;
import com.ads.control.admob.Admob;
import com.ads.control.billing.AppPurchase;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: SharePreferenceUtils.kt */
@Metadata(mv = {AppPurchase.TYPE_IAP.SUBSCRIPTION, 3, Admob.SPLASH_ADS}, k = 1, xi = 48, d1 = {"��N\n\u0002\u0018\u0002\n\u0002\u0010��\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0010\t\n��\n\u0002\u0010\u0002\n��\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\bÆ\u0002\u0018��2\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0011\u001a\n \u0013*\u0004\u0018\u00010\u00120\u00122\u0006\u0010\u0014\u001a\u00020\u0015H\u0002J\u0010\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0014\u001a\u00020\u0015H\u0007J\u0010\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u0014\u001a\u00020\u0015H\u0007J\u0010\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u0014\u001a\u00020\u0015H\u0007J\u0018\u0010\u001c\u001a\u00020\u00192\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u001d\u001a\u00020\u001bH\u0007J\u0010\u0010\u001e\u001a\u00020\u001b2\u0006\u0010\u0014\u001a\u00020\u0015H\u0007J\u0018\u0010\u001f\u001a\u00020\u00192\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u001d\u001a\u00020\u001bH\u0007J\u0010\u0010 \u001a\u00020!2\u0006\u0010\u0014\u001a\u00020\u0015H\u0007J\u0010\u0010\"\u001a\u00020\u00192\u0006\u0010\u0014\u001a\u00020\u0015H\u0007J\u0010\u0010#\u001a\u00020!2\u0006\u0010\u0014\u001a\u00020\u0015H\u0007J\u0010\u0010$\u001a\u00020\u00192\u0006\u0010\u0014\u001a\u00020\u0015H\u0007J\u0010\u0010%\u001a\u00020\u00172\u0006\u0010\u0014\u001a\u00020\u0015H\u0007J\u0010\u0010&\u001a\u00020\u00192\u0006\u0010\u0014\u001a\u00020\u0015H\u0007J\u0010\u0010'\u001a\u00020!2\u0006\u0010\u0014\u001a\u00020\u0015H\u0007J\u0018\u0010(\u001a\u00020\u00192\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010)\u001a\u00020!H\u0007J\u0010\u0010*\u001a\u00020!2\u0006\u0010\u0014\u001a\u00020\u0015H\u0007J\u0010\u0010+\u001a\u00020\u00192\u0006\u0010\u0014\u001a\u00020\u0015H\u0007J\u0010\u0010,\u001a\u00020\u00172\u0006\u0010\u0014\u001a\u00020\u0015H\u0007J\u0018\u0010-\u001a\u00020\u00192\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010.\u001a\u00020\u0017H\u0007J\u0010\u0010/\u001a\u0002002\u0006\u0010\u0014\u001a\u00020\u0015H\u0007J\u0018\u00101\u001a\u00020\u00192\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u00102\u001a\u000200H\u0007J\u0010\u00103\u001a\u0002042\u0006\u0010\u0014\u001a\u00020\u0015H\u0007J\u0010\u00105\u001a\u0002042\u0006\u0010\u0014\u001a\u00020\u0015H\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n��R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n��R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n��R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n��R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n��R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n��R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n��R\u000e\u0010\f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n��R\u000e\u0010\r\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n��R\u000e\u0010\u000e\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n��R\u000e\u0010\u000f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n��R\u000e\u0010\u0010\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n��¨\u00066"}, d2 = {"Lcom/ads/control/util/SharePreferenceUtils;", "", "<init>", "()V", "PREF_NAME", "", SharePreferenceUtils.KEY_INSTALL_TIME, SharePreferenceUtils.KEY_CURRENT_TOTAL_REVENUE_AD, SharePreferenceUtils.KEY_CURRENT_TOTAL_REVENUE_001_AD, SharePreferenceUtils.KEY_PUSH_EVENT_REVENUE_3_DAY, SharePreferenceUtils.KEY_PUSH_EVENT_REVENUE_7_DAY, SharePreferenceUtils.KEY_LAST_IMPRESSION_INTERSTITIAL_TIME, SharePreferenceUtils.COMPLETE_RATED, SharePreferenceUtils.KEY_DAILY_ADS_REVENUE_LOGGED, SharePreferenceUtils.KEY_DAILY_ADS_FIRST_IMPRESSION_DAY, SharePreferenceUtils.KEY_DAILY_ADS_DAY1_REVENUE, SharePreferenceUtils.KEY_DAILY_ADS_DAY2_IMPRESSIONS, "getPrefs", "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "context", "Landroid/content/Context;", "getInstallTime", "", "setInstallTime", "", "getCurrentTotalRevenueAd", "", "updateCurrentTotalRevenueAd", "revenue", "getCurrentTotalRevenue001Ad", "updateCurrentTotalRevenue001Ad", "isPushRevenue3Day", "", "setPushedRevenue3Day", "isPushRevenue7Day", "setPushedRevenue7Day", "getLastImpressionInterstitialTime", "setLastImpressionInterstitialTime", "getCompleteRated", "setCompleteRated", "isCompleteRated", "isDailyAdsRevenueLogged", "setDailyAdsRevenueLogged", "getFirstImpressionDay", "setFirstImpressionDay", "dayTimestamp", "getDay1Revenue", "", "addDay1Revenue", "revenueUsd", "getDay2Impressions", "", "incrementDay2Impressions", "ads_release"})
@SourceDebugExtension({"SMAP\nSharePreferenceUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SharePreferenceUtils.kt\ncom/ads/control/util/SharePreferenceUtils\n+ 2 SharedPreferences.kt\nandroidx/core/content/SharedPreferencesKt\n*L\n1#1,142:1\n39#2,12:143\n39#2,12:155\n39#2,12:167\n39#2,12:179\n39#2,12:191\n39#2,12:203\n39#2,12:215\n39#2,12:227\n39#2,12:239\n39#2,12:251\n39#2,12:263\n*S KotlinDebug\n*F\n+ 1 SharePreferenceUtils.kt\ncom/ads/control/util/SharePreferenceUtils\n*L\n30#1:143,12\n41#1:155,12\n50#1:167,12\n59#1:179,12\n68#1:191,12\n77#1:203,12\n91#1:215,12\n101#1:227,12\n110#1:239,12\n122#1:251,12\n138#1:263,12\n*E\n"})
/* loaded from: azmoduleads-1.2.6.aar:classes.jar:com/ads/control/util/SharePreferenceUtils.class */
public final class SharePreferenceUtils {

    @NotNull
    public static final SharePreferenceUtils INSTANCE = new SharePreferenceUtils();

    @NotNull
    private static final String PREF_NAME = "az_ad_pref";

    @NotNull
    private static final String KEY_INSTALL_TIME = "KEY_INSTALL_TIME";

    @NotNull
    private static final String KEY_CURRENT_TOTAL_REVENUE_AD = "KEY_CURRENT_TOTAL_REVENUE_AD";

    @NotNull
    private static final String KEY_CURRENT_TOTAL_REVENUE_001_AD = "KEY_CURRENT_TOTAL_REVENUE_001_AD";

    @NotNull
    private static final String KEY_PUSH_EVENT_REVENUE_3_DAY = "KEY_PUSH_EVENT_REVENUE_3_DAY";

    @NotNull
    private static final String KEY_PUSH_EVENT_REVENUE_7_DAY = "KEY_PUSH_EVENT_REVENUE_7_DAY";

    @NotNull
    private static final String KEY_LAST_IMPRESSION_INTERSTITIAL_TIME = "KEY_LAST_IMPRESSION_INTERSTITIAL_TIME";

    @NotNull
    private static final String COMPLETE_RATED = "COMPLETE_RATED";

    @NotNull
    private static final String KEY_DAILY_ADS_REVENUE_LOGGED = "KEY_DAILY_ADS_REVENUE_LOGGED";

    @NotNull
    private static final String KEY_DAILY_ADS_FIRST_IMPRESSION_DAY = "KEY_DAILY_ADS_FIRST_IMPRESSION_DAY";

    @NotNull
    private static final String KEY_DAILY_ADS_DAY1_REVENUE = "KEY_DAILY_ADS_DAY1_REVENUE";

    @NotNull
    private static final String KEY_DAILY_ADS_DAY2_IMPRESSIONS = "KEY_DAILY_ADS_DAY2_IMPRESSIONS";

    private SharePreferenceUtils() {
    }

    private final SharedPreferences getPrefs(Context context) {
        return context.getSharedPreferences(PREF_NAME, 0);
    }

    @JvmStatic
    public static final long getInstallTime(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return INSTANCE.getPrefs(context).getLong(KEY_INSTALL_TIME, 0L);
    }

    @JvmStatic
    public static final void setInstallTime(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        SharedPreferences $this$edit_u24default$iv = INSTANCE.getPrefs(context);
        Intrinsics.checkNotNullExpressionValue($this$edit_u24default$iv, "getPrefs(...)");
        SharedPreferences.Editor editor$iv = $this$edit_u24default$iv.edit();
        editor$iv.putLong(KEY_INSTALL_TIME, System.currentTimeMillis());
        editor$iv.apply();
    }

    @JvmStatic
    public static final float getCurrentTotalRevenueAd(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return INSTANCE.getPrefs(context).getFloat(KEY_CURRENT_TOTAL_REVENUE_AD, 0.0f);
    }

    @JvmStatic
    public static final void updateCurrentTotalRevenueAd(@NotNull Context context, float revenue) {
        Intrinsics.checkNotNullParameter(context, "context");
        SharedPreferences prefs = INSTANCE.getPrefs(context);
        float currentTotalRevenue = prefs.getFloat(KEY_CURRENT_TOTAL_REVENUE_AD, 0.0f) + (revenue / 1000000.0f);
        Intrinsics.checkNotNull(prefs);
        SharedPreferences.Editor editor$iv = prefs.edit();
        editor$iv.putFloat(KEY_CURRENT_TOTAL_REVENUE_AD, currentTotalRevenue);
        editor$iv.apply();
    }

    @JvmStatic
    public static final float getCurrentTotalRevenue001Ad(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return INSTANCE.getPrefs(context).getFloat(KEY_CURRENT_TOTAL_REVENUE_001_AD, 0.0f);
    }

    @JvmStatic
    public static final void updateCurrentTotalRevenue001Ad(@NotNull Context context, float revenue) {
        Intrinsics.checkNotNullParameter(context, "context");
        SharedPreferences $this$edit_u24default$iv = INSTANCE.getPrefs(context);
        Intrinsics.checkNotNullExpressionValue($this$edit_u24default$iv, "getPrefs(...)");
        SharedPreferences.Editor editor$iv = $this$edit_u24default$iv.edit();
        editor$iv.putFloat(KEY_CURRENT_TOTAL_REVENUE_001_AD, revenue);
        editor$iv.apply();
    }

    @JvmStatic
    public static final boolean isPushRevenue3Day(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return INSTANCE.getPrefs(context).getBoolean(KEY_PUSH_EVENT_REVENUE_3_DAY, false);
    }

    @JvmStatic
    public static final void setPushedRevenue3Day(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        SharedPreferences $this$edit_u24default$iv = INSTANCE.getPrefs(context);
        Intrinsics.checkNotNullExpressionValue($this$edit_u24default$iv, "getPrefs(...)");
        SharedPreferences.Editor editor$iv = $this$edit_u24default$iv.edit();
        editor$iv.putBoolean(KEY_PUSH_EVENT_REVENUE_3_DAY, true);
        editor$iv.apply();
    }

    @JvmStatic
    public static final boolean isPushRevenue7Day(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return INSTANCE.getPrefs(context).getBoolean(KEY_PUSH_EVENT_REVENUE_7_DAY, false);
    }

    @JvmStatic
    public static final void setPushedRevenue7Day(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        SharedPreferences $this$edit_u24default$iv = INSTANCE.getPrefs(context);
        Intrinsics.checkNotNullExpressionValue($this$edit_u24default$iv, "getPrefs(...)");
        SharedPreferences.Editor editor$iv = $this$edit_u24default$iv.edit();
        editor$iv.putBoolean(KEY_PUSH_EVENT_REVENUE_7_DAY, true);
        editor$iv.apply();
    }

    @JvmStatic
    public static final long getLastImpressionInterstitialTime(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return INSTANCE.getPrefs(context).getLong(KEY_LAST_IMPRESSION_INTERSTITIAL_TIME, 0L);
    }

    @JvmStatic
    public static final void setLastImpressionInterstitialTime(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        SharedPreferences $this$edit_u24default$iv = INSTANCE.getPrefs(context);
        Intrinsics.checkNotNullExpressionValue($this$edit_u24default$iv, "getPrefs(...)");
        SharedPreferences.Editor editor$iv = $this$edit_u24default$iv.edit();
        editor$iv.putLong(KEY_LAST_IMPRESSION_INTERSTITIAL_TIME, System.currentTimeMillis());
        editor$iv.apply();
    }

    @JvmStatic
    public static final boolean getCompleteRated(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return INSTANCE.getPrefs(context).getBoolean(COMPLETE_RATED, false);
    }

    @JvmStatic
    public static final void setCompleteRated(@NotNull Context context, boolean isCompleteRated) {
        Intrinsics.checkNotNullParameter(context, "context");
        SharedPreferences $this$edit_u24default$iv = INSTANCE.getPrefs(context);
        Intrinsics.checkNotNullExpressionValue($this$edit_u24default$iv, "getPrefs(...)");
        SharedPreferences.Editor editor$iv = $this$edit_u24default$iv.edit();
        editor$iv.putBoolean(COMPLETE_RATED, isCompleteRated);
        editor$iv.apply();
    }

    @JvmStatic
    public static final boolean isDailyAdsRevenueLogged(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return INSTANCE.getPrefs(context).getBoolean(KEY_DAILY_ADS_REVENUE_LOGGED, false);
    }

    @JvmStatic
    public static final void setDailyAdsRevenueLogged(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        SharedPreferences $this$edit_u24default$iv = INSTANCE.getPrefs(context);
        Intrinsics.checkNotNullExpressionValue($this$edit_u24default$iv, "getPrefs(...)");
        SharedPreferences.Editor editor$iv = $this$edit_u24default$iv.edit();
        editor$iv.putBoolean(KEY_DAILY_ADS_REVENUE_LOGGED, true);
        editor$iv.apply();
    }

    @JvmStatic
    public static final long getFirstImpressionDay(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return INSTANCE.getPrefs(context).getLong(KEY_DAILY_ADS_FIRST_IMPRESSION_DAY, 0L);
    }

    @JvmStatic
    public static final void setFirstImpressionDay(@NotNull Context context, long dayTimestamp) {
        Intrinsics.checkNotNullParameter(context, "context");
        SharedPreferences $this$edit_u24default$iv = INSTANCE.getPrefs(context);
        Intrinsics.checkNotNullExpressionValue($this$edit_u24default$iv, "getPrefs(...)");
        SharedPreferences.Editor editor$iv = $this$edit_u24default$iv.edit();
        editor$iv.putLong(KEY_DAILY_ADS_FIRST_IMPRESSION_DAY, dayTimestamp);
        editor$iv.apply();
    }

    @JvmStatic
    public static final double getDay1Revenue(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return Double.longBitsToDouble(INSTANCE.getPrefs(context).getLong(KEY_DAILY_ADS_DAY1_REVENUE, 0L));
    }

    @JvmStatic
    public static final void addDay1Revenue(@NotNull Context context, double revenueUsd) {
        Intrinsics.checkNotNullParameter(context, "context");
        SharedPreferences prefs = INSTANCE.getPrefs(context);
        double current = Double.longBitsToDouble(prefs.getLong(KEY_DAILY_ADS_DAY1_REVENUE, 0L));
        double newTotal = current + revenueUsd;
        Intrinsics.checkNotNull(prefs);
        SharedPreferences.Editor editor$iv = prefs.edit();
        editor$iv.putLong(KEY_DAILY_ADS_DAY1_REVENUE, Double.doubleToRawLongBits(newTotal));
        editor$iv.apply();
    }

    @JvmStatic
    public static final int getDay2Impressions(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return INSTANCE.getPrefs(context).getInt(KEY_DAILY_ADS_DAY2_IMPRESSIONS, 0);
    }

    @JvmStatic
    public static final int incrementDay2Impressions(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        SharedPreferences prefs = INSTANCE.getPrefs(context);
        int newCount = prefs.getInt(KEY_DAILY_ADS_DAY2_IMPRESSIONS, 0) + 1;
        Intrinsics.checkNotNull(prefs);
        SharedPreferences.Editor editor$iv = prefs.edit();
        editor$iv.putInt(KEY_DAILY_ADS_DAY2_IMPRESSIONS, newCount);
        editor$iv.apply();
        return newCount;
    }
}
