package com.ads.control.event;

import android.content.Context;
import android.os.Bundle;
import com.ads.control.util.AppLogger;
import com.google.firebase.analytics.FirebaseAnalytics;

/* loaded from: azmoduleads-1.2.6.aar:classes.jar:com/ads/control/event/FirebaseAnalyticsUtil.class */
public class FirebaseAnalyticsUtil {
    private static final String TAG = "FirebaseAnalyticsUtil";
    private static FirebaseAnalytics fireBaseAnalytics;

    public static void init(Context context) {
        fireBaseAnalytics = FirebaseAnalytics.getInstance(context);
    }

    public static void logEventWithAds(Context context, Bundle params) {
        FirebaseAnalytics.getInstance(context).logEvent("paid_ad_impression", params);
    }

    static void logPaidAdImpressionValue(Context context, Bundle bundle) {
        FirebaseAnalytics.getInstance(context).logEvent("paid_ad_impression_value", bundle);
    }

    public static void logClickAdsEvent(Context context, Bundle bundle) {
        FirebaseAnalytics.getInstance(context).logEvent("event_user_click_ads", bundle);
    }

    public static void logCurrentTotalRevenueAd(Context context, String eventName, Bundle bundle) {
        FirebaseAnalytics.getInstance(context).logEvent(eventName, bundle);
    }

    public static void logEventTracking(Context context, String eventName, Bundle bundle) {
        FirebaseAnalytics.getInstance(context).logEvent(eventName, bundle);
    }

    public static void logTotalRevenue001Ad(Context context, Bundle bundle) {
        FirebaseAnalytics.getInstance(context).logEvent("paid_ad_impression_value_001", bundle);
    }

    public static void logConfirmPurchaseGoogle(String orderId, String purchaseId, String purchaseToken) {
        String tokenPart1;
        String tokenPart2;
        if (purchaseToken.length() > 100) {
            tokenPart1 = purchaseToken.substring(0, 100);
            tokenPart2 = purchaseToken.substring(100);
        } else {
            tokenPart1 = purchaseToken;
            tokenPart2 = "EMPTY";
        }
        Bundle bundle = new Bundle();
        bundle.putString("purchase_order_id", orderId);
        bundle.putString("purchase_package_id", purchaseId);
        bundle.putString("purchase_token_part_1", tokenPart1);
        bundle.putString("purchase_token_part_2", tokenPart2);
        fireBaseAnalytics.logEvent("confirm_purchased_with_google", bundle);
        AppLogger.INSTANCE.d(TAG, "logConfirmPurchaseGoogle: tracked");
    }

    public static void logRevenuePurchase(double value) {
        Bundle bundle = new Bundle();
        bundle.putDouble("value", value);
        bundle.putString("currency", "USD");
        fireBaseAnalytics.logEvent("user_purchased_value", bundle);
    }
}
