package com.ads.control.event

import android.content.Context
import com.adjust.sdk.Adjust
import com.adjust.sdk.AdjustAdRevenue
import com.adjust.sdk.AdjustEvent
import com.adjust.sdk.AdjustPlayStoreSubscription
import com.ads.control.ads.AzAds
import com.ads.control.util.AppLogger
import com.google.android.gms.ads.AdValue

object AzAdjust {
    @JvmStatic
    fun trackAdRevenue(id: String) {
        val adjustAdRevenue = AdjustAdRevenue(id)
        Adjust.trackAdRevenue(adjustAdRevenue)
    }

    @JvmStatic
    fun pushTrackTokenFcm(token: String, context: Context) {
        Adjust.setPushToken(token, context)
    }

    @JvmStatic
    fun onTrackEvent(eventName: String) {
        val event = AdjustEvent(eventName)
        Adjust.trackEvent(event)
    }

    @JvmStatic
    fun onTrackEvent(eventName: String, id: String) {
        val event = AdjustEvent(eventName)
        event.setCallbackId(id)
        Adjust.trackEvent(event)
    }

    @JvmStatic
    fun onTrackRevenue(eventName: String, revenue: Float, currency: String) {
        val event = AdjustEvent(eventName)
        event.setRevenue(revenue.toDouble(), currency)
        Adjust.trackEvent(event)
    }

    @Deprecated("")
    @JvmStatic
    fun onTrackRevenuePurchase(revenue: Float, currency: String) {
        onTrackRevenue(
            AzAds.getInstance().getAdConfig()!!.adjustConfig!!.eventNamePurchase!!,
            revenue,
            currency
        )
    }

    @JvmStatic
    fun onTrackRevenuePurchase(revenue: Float, currency: String, productId: String, purchaseToken: String) {
        val eventName = AzAds.getInstance().getAdConfig()!!.adjustConfig!!.eventNamePurchase
        val event = AdjustEvent(eventName)
        event.setRevenue(revenue.toDouble(), currency)
        event.setProductId(productId)
        event.setPurchaseToken(purchaseToken)
        Adjust.trackEvent(event)
        Adjust.verifyAndTrackPlayStorePurchase(event) { result ->
            AppLogger.d(
                AzAds.TAG_ADJUST,
                "purchase verify: status=" + result.verificationStatus + " code=" + result.code + " message=" + result.message
            )
        }
    }

    @JvmStatic
    fun onTrackRevenueSubscription(
        priceMicros: Long,
        currency: String,
        productId: String,
        orderId: String,
        signature: String,
        purchaseToken: String
    ) {
        val subscription = AdjustPlayStoreSubscription(priceMicros, currency, productId, orderId, signature, purchaseToken)
        subscription.setPurchaseTime(System.currentTimeMillis())
        Adjust.trackPlayStoreSubscription(subscription)
        AppLogger.d(AzAds.TAG_ADJUST, "trackPlayStoreSubscription: productId=$productId orderId=$orderId")
    }

    @JvmStatic
    fun onTrackImpression() {
        val eventName = AzAds.getInstance().getAdConfig()!!.adjustConfig!!.eventAdImpression
        if (eventName.isNullOrEmpty()) {
            return
        }
        val event = AdjustEvent(eventName)
        Adjust.trackEvent(event)
    }

    @JvmStatic
    fun pushTrackEventAdmob(adValue: AdValue, adSourceName: String) {
        val adRevenue = AdjustAdRevenue("admob_sdk")
        adRevenue.setRevenue(adValue.valueMicros / 1000000.0, adValue.currencyCode)
        adRevenue.setAdRevenueNetwork(adSourceName)
        Adjust.trackAdRevenue(adRevenue)
    }

    @JvmStatic
    internal fun logPaidAdImpressionValue(revenue: Double, currency: String) {
        val event = AdjustEvent(AzAds.getInstance().getAdConfig()!!.adjustConfig!!.eventAdImpressionValue)
        event.setRevenue(revenue, currency)
        Adjust.trackEvent(event)
    }
}
