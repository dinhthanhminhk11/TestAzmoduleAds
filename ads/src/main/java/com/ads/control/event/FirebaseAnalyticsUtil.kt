package com.ads.control.event

import android.content.Context
import android.os.Bundle
import com.ads.control.util.AppLogger
import com.google.firebase.analytics.FirebaseAnalytics

object FirebaseAnalyticsUtil {
    private const val TAG = "FirebaseAnalyticsUtil"
    private var fireBaseAnalytics: FirebaseAnalytics? = null

    @JvmStatic
    fun init(context: Context) {
        fireBaseAnalytics = FirebaseAnalytics.getInstance(context)
    }

    @JvmStatic
    fun logEventWithAds(context: Context, params: Bundle) {
        FirebaseAnalytics.getInstance(context).logEvent("paid_ad_impression", params)
    }

    @JvmStatic
    internal fun logPaidAdImpressionValue(context: Context, bundle: Bundle) {
        FirebaseAnalytics.getInstance(context).logEvent("paid_ad_impression_value", bundle)
    }

    @JvmStatic
    fun logClickAdsEvent(context: Context, bundle: Bundle) {
        FirebaseAnalytics.getInstance(context).logEvent("event_user_click_ads", bundle)
    }

    @JvmStatic
    fun logCurrentTotalRevenueAd(context: Context, eventName: String, bundle: Bundle) {
        FirebaseAnalytics.getInstance(context).logEvent(eventName, bundle)
    }

    @JvmStatic
    fun logEventTracking(context: Context, eventName: String, bundle: Bundle) {
        FirebaseAnalytics.getInstance(context).logEvent(eventName, bundle)
    }

    @JvmStatic
    fun logTotalRevenue001Ad(context: Context, bundle: Bundle) {
        FirebaseAnalytics.getInstance(context).logEvent("paid_ad_impression_value_001", bundle)
    }

    @JvmStatic
    fun logConfirmPurchaseGoogle(orderId: String?, purchaseId: String?, purchaseToken: String) {
        val tokenPart1: String
        val tokenPart2: String
        if (purchaseToken.length > 100) {
            tokenPart1 = purchaseToken.substring(0, 100)
            tokenPart2 = purchaseToken.substring(100)
        } else {
            tokenPart1 = purchaseToken
            tokenPart2 = "EMPTY"
        }
        val bundle = Bundle()
        bundle.putString("purchase_order_id", orderId)
        bundle.putString("purchase_package_id", purchaseId)
        bundle.putString("purchase_token_part_1", tokenPart1)
        bundle.putString("purchase_token_part_2", tokenPart2)
        fireBaseAnalytics?.logEvent("confirm_purchased_with_google", bundle)
        AppLogger.d(TAG, "logConfirmPurchaseGoogle: tracked")
    }

    @JvmStatic
    fun logRevenuePurchase(value: Double) {
        val bundle = Bundle()
        bundle.putDouble("value", value)
        bundle.putString("currency", "USD")
        fireBaseAnalytics?.logEvent("user_purchased_value", bundle)
    }
}
