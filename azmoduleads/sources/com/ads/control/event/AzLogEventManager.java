package com.ads.control.event;

import android.content.Context;
import android.os.Bundle;
import com.ads.control.funtion.AdType;
import com.ads.control.util.AppLogger;
import com.ads.control.util.AppUtil;
import com.ads.control.util.SharePreferenceUtils;
import com.google.android.gms.ads.AdValue;
import com.google.android.gms.ads.ResponseInfo;

/* loaded from: azmoduleads-1.2.6.aar:classes.jar:com/ads/control/event/AzLogEventManager.class */
public class AzLogEventManager {
    private static final String TAG = "AzLogEventManager";

    public static void logPaidAdImpression(Context context, AdValue adValue, String adUnitId, ResponseInfo responseInfo, AdType adType) {
        String adSourceName;
        String mediationAdapterClassName = responseInfo.getMediationAdapterClassName();
        if (responseInfo.getLoadedAdapterResponseInfo() != null) {
            adSourceName = responseInfo.getLoadedAdapterResponseInfo().getAdSourceName();
        } else {
            adSourceName = "";
        }
        logEventWithAds(context, adValue.getValueMicros(), adValue.getPrecisionType(), adUnitId, mediationAdapterClassName);
        AzAdjust.pushTrackEventAdmob(adValue, adSourceName);
        AzTaichi.onTrackingPaidImpression(context, adValue, adType);
        AzTaichi.onTrackingDailyRevenue(context, adValue, adType);
        if (mediationAdapterClassName != null) {
            AzAppsflyer.getInstance().pushTrackEventAdmobNew(adValue, adUnitId, adType, mediationAdapterClassName);
        }
    }

    private static void logEventWithAds(Context context, float revenue, int precision, String adUnitId, String network) {
        AppLogger.INSTANCE.d(TAG, String.format("Paid event of value %.0f microcents in currency USD of precision %s%n occurred for ad unit %s from ad network %s.mediation provider: %n", Float.valueOf(revenue), Integer.valueOf(precision), adUnitId, network));
        Bundle params = new Bundle();
        params.putDouble("valuemicros", revenue);
        params.putString("currency", "USD");
        params.putInt("precision", precision);
        params.putString("adunitid", adUnitId);
        params.putString("network", network);
        logPaidAdImpressionValue(context, revenue / 1000000.0d, precision, adUnitId, network);
        FirebaseAnalyticsUtil.logEventWithAds(context, params);
        FacebookEventUtils.logEventWithAds(context, params);
        SharePreferenceUtils.updateCurrentTotalRevenueAd(context, revenue);
        logCurrentTotalRevenueAd(context, "event_current_total_revenue_ad");
        AppUtil.currentTotalRevenue001Ad += revenue;
        SharePreferenceUtils.updateCurrentTotalRevenue001Ad(context, AppUtil.currentTotalRevenue001Ad);
        logTotalRevenue001Ad(context);
        logTotalRevenueAdIn3DaysIfNeed(context);
        logTotalRevenueAdIn7DaysIfNeed(context);
    }

    private static void logPaidAdImpressionValue(Context context, double value, int precision, String adunitid, String network) {
        Bundle params = new Bundle();
        params.putDouble("value", value);
        params.putString("currency", "USD");
        params.putInt("precision", precision);
        params.putString("adunitid", adunitid);
        params.putString("network", network);
        AzAdjust.logPaidAdImpressionValue(value, "USD");
        FirebaseAnalyticsUtil.logPaidAdImpressionValue(context, params);
        FacebookEventUtils.logPaidAdImpressionValue(context, params);
    }

    public static void logClickAdsEvent(Context context, String adUnitId) {
        AppLogger.INSTANCE.d(TAG, String.format("User click ad for ad unit %s.", adUnitId));
        Bundle bundle = new Bundle();
        bundle.putString("ad_unit_id", adUnitId);
        FirebaseAnalyticsUtil.logClickAdsEvent(context, bundle);
        FacebookEventUtils.logClickAdsEvent(context, bundle);
    }

    public static void logCurrentTotalRevenueAd(Context context, String eventName) {
        float currentTotalRevenue = SharePreferenceUtils.getCurrentTotalRevenueAd(context);
        Bundle bundle = new Bundle();
        bundle.putFloat("value", currentTotalRevenue);
        FirebaseAnalyticsUtil.logCurrentTotalRevenueAd(context, eventName, bundle);
        FacebookEventUtils.logCurrentTotalRevenueAd(context, eventName, bundle);
    }

    public static void logTotalRevenue001Ad(Context context) {
        float revenue = AppUtil.currentTotalRevenue001Ad;
        if (revenue / 1000000.0f >= 0.01d) {
            AppUtil.currentTotalRevenue001Ad = 0.0f;
            SharePreferenceUtils.updateCurrentTotalRevenue001Ad(context, 0.0f);
            Bundle bundle = new Bundle();
            bundle.putFloat("value", revenue / 1000000.0f);
            FirebaseAnalyticsUtil.logTotalRevenue001Ad(context, bundle);
            FacebookEventUtils.logTotalRevenue001Ad(context, bundle);
        }
    }

    public static void logTotalRevenueAdIn3DaysIfNeed(Context context) {
        long installTime = SharePreferenceUtils.getInstallTime(context);
        if (!SharePreferenceUtils.isPushRevenue3Day(context) && System.currentTimeMillis() - installTime >= 259200000) {
            AppLogger.INSTANCE.d(TAG, "logTotalRevenueAdAt3DaysIfNeed: ");
            logCurrentTotalRevenueAd(context, "event_total_revenue_ad_in_3_days");
            SharePreferenceUtils.setPushedRevenue3Day(context);
        }
    }

    public static void logTotalRevenueAdIn7DaysIfNeed(Context context) {
        long installTime = SharePreferenceUtils.getInstallTime(context);
        if (!SharePreferenceUtils.isPushRevenue7Day(context) && System.currentTimeMillis() - installTime >= 604800000) {
            AppLogger.INSTANCE.d(TAG, "logTotalRevenueAdAt7DaysIfNeed: ");
            logCurrentTotalRevenueAd(context, "event_total_revenue_ad_in_7_days");
            SharePreferenceUtils.setPushedRevenue7Day(context);
        }
    }

    public static void trackAdRevenue(String id) {
        AzAdjust.trackAdRevenue(id);
    }

    public static void onTrackEvent(String eventName) {
        AzAdjust.onTrackEvent(eventName);
    }

    public static void onTrackTokenFcm(String token, Context context) {
        AzAdjust.pushTrackTokenFcm(token, context);
    }

    public static void onTrackEvent(String eventName, String id) {
        AzAdjust.onTrackEvent(eventName, id);
    }

    public static void onTrackRevenue(String eventName, float revenue, String currency) {
        AzAdjust.onTrackRevenue(eventName, revenue, currency);
    }

    @Deprecated
    public static void onTrackRevenuePurchase(float revenue, String currency, String idPurchase, int typeIAP) {
        AzAdjust.onTrackRevenuePurchase(revenue, currency);
        AzAppsflyer.getInstance().onTrackRevenuePurchase(revenue, currency, idPurchase, typeIAP);
    }

    public static void onTrackRevenuePurchase(float revenue, String currency, String idPurchase, int typeIAP, String purchaseToken) {
        AzAdjust.onTrackRevenuePurchase(revenue, currency, idPurchase, purchaseToken);
        AzAppsflyer.getInstance().onTrackRevenuePurchase(revenue, currency, idPurchase, typeIAP);
    }

    public static void onTrackRevenuePurchase(float revenue, String currency, String idPurchase, int typeIAP, String purchaseToken, String orderId, String signature, long priceMicros) {
        AzAdjust.onTrackRevenueSubscription(priceMicros, currency, idPurchase, orderId, signature, purchaseToken);
        AzAppsflyer.getInstance().onTrackRevenuePurchase(revenue, currency, idPurchase, typeIAP);
    }

    public static void pushTrackEventAdmob(AdValue adValue, String adSourceName) {
        AzAdjust.pushTrackEventAdmob(adValue, adSourceName);
    }

    public static void onTrackImpression() {
        AzAdjust.onTrackImpression();
    }
}
