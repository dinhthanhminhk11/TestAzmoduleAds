package com.ads.control.event;

import android.content.Context;
import com.adjust.sdk.Adjust;
import com.adjust.sdk.AdjustAdRevenue;
import com.adjust.sdk.AdjustEvent;
import com.adjust.sdk.AdjustPlayStoreSubscription;
import com.ads.control.ads.AzAds;
import com.ads.control.util.AppLogger;
import com.google.android.gms.ads.AdValue;

/* loaded from: azmoduleads-1.2.6.aar:classes.jar:com/ads/control/event/AzAdjust.class */
public class AzAdjust {
    public static void trackAdRevenue(String id) {
        AdjustAdRevenue adjustAdRevenue = new AdjustAdRevenue(id);
        Adjust.trackAdRevenue(adjustAdRevenue);
    }

    public static void pushTrackTokenFcm(String token, Context context) {
        Adjust.setPushToken(token, context);
    }

    public static void onTrackEvent(String eventName) {
        AdjustEvent event = new AdjustEvent(eventName);
        Adjust.trackEvent(event);
    }

    public static void onTrackEvent(String eventName, String id) {
        AdjustEvent event = new AdjustEvent(eventName);
        event.setCallbackId(id);
        Adjust.trackEvent(event);
    }

    public static void onTrackRevenue(String eventName, float revenue, String currency) {
        AdjustEvent event = new AdjustEvent(eventName);
        event.setRevenue(revenue, currency);
        Adjust.trackEvent(event);
    }

    @Deprecated
    public static void onTrackRevenuePurchase(float revenue, String currency) {
        onTrackRevenue(AzAds.getInstance().getAdConfig().getAdjustConfig().getEventNamePurchase(), revenue, currency);
    }

    public static void onTrackRevenuePurchase(float revenue, String currency, String productId, String purchaseToken) {
        String eventName = AzAds.getInstance().getAdConfig().getAdjustConfig().getEventNamePurchase();
        AdjustEvent event = new AdjustEvent(eventName);
        event.setRevenue(revenue, currency);
        event.setProductId(productId);
        event.setPurchaseToken(purchaseToken);
        Adjust.trackEvent(event);
        Adjust.verifyAndTrackPlayStorePurchase(event, result -> {
            AppLogger.INSTANCE.d(AzAds.TAG_ADJUST, "purchase verify: status=" + result.getVerificationStatus() + " code=" + result.getCode() + " message=" + result.getMessage());
        });
    }

    public static void onTrackRevenueSubscription(long priceMicros, String currency, String productId, String orderId, String signature, String purchaseToken) {
        AdjustPlayStoreSubscription subscription = new AdjustPlayStoreSubscription(priceMicros, currency, productId, orderId, signature, purchaseToken);
        subscription.setPurchaseTime(System.currentTimeMillis());
        Adjust.trackPlayStoreSubscription(subscription);
        AppLogger.INSTANCE.d(AzAds.TAG_ADJUST, "trackPlayStoreSubscription: productId=" + productId + " orderId=" + orderId);
    }

    public static void onTrackImpression() {
        String eventName = AzAds.getInstance().getAdConfig().getAdjustConfig().getEventAdImpression();
        if (eventName.isEmpty()) {
            return;
        }
        AdjustEvent event = new AdjustEvent(eventName);
        Adjust.trackEvent(event);
    }

    public static void pushTrackEventAdmob(AdValue adValue, String adSourceName) {
        AdjustAdRevenue adRevenue = new AdjustAdRevenue("admob_sdk");
        adRevenue.setRevenue(Double.valueOf(adValue.getValueMicros() / 1000000.0d), adValue.getCurrencyCode());
        adRevenue.setAdRevenueNetwork(adSourceName);
        Adjust.trackAdRevenue(adRevenue);
    }

    static void logPaidAdImpressionValue(double revenue, String currency) {
        AdjustEvent event = new AdjustEvent(AzAds.getInstance().getAdConfig().getAdjustConfig().getEventAdImpressionValue());
        event.setRevenue(revenue, currency);
        Adjust.trackEvent(event);
    }
}
