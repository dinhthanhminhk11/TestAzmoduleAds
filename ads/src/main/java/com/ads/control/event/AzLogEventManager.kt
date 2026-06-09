package com.ads.control.event

import android.content.Context
import android.os.Bundle
import com.ads.control.funtion.AdType
import com.ads.control.util.AppLogger
import com.ads.control.util.AppUtil
import com.ads.control.util.SharePreferenceUtils
import com.google.android.gms.ads.AdValue
import com.google.android.gms.ads.ResponseInfo

object AzLogEventManager {
    private const val TAG = "AzLogEventManager"

    @JvmStatic
    fun logPaidAdImpression(
        context: Context,
        adValue: AdValue,
        adUnitId: String,
        responseInfo: ResponseInfo,
        adType: AdType
    ) {
        val mediationAdapterClassName = responseInfo.mediationAdapterClassName
        val adSourceName = if (responseInfo.loadedAdapterResponseInfo != null) {
            responseInfo.loadedAdapterResponseInfo!!.adSourceName
        } else {
            ""
        }
        logEventWithAds(context, adValue.valueMicros.toFloat(), adValue.precisionType, adUnitId, mediationAdapterClassName)
        AzAdjust.pushTrackEventAdmob(adValue, adSourceName)
        AzTaichi.onTrackingPaidImpression(context, adValue, adType)
        AzTaichi.onTrackingDailyRevenue(context, adValue, adType)
        if (mediationAdapterClassName != null) {
            AzAppsflyer.getInstance().pushTrackEventAdmobNew(adValue, adUnitId, adType, mediationAdapterClassName)
        }
    }

    private fun logEventWithAds(context: Context, revenue: Float, precision: Int, adUnitId: String, network: String?) {
        AppLogger.d(
            TAG,
            String.format(
                "Paid event of value %.0f microcents in currency USD of precision %s%n occurred for ad unit %s from ad network %s.mediation provider: %n",
                revenue, precision, adUnitId, network
            )
        )
        val params = Bundle()
        params.putDouble("valuemicros", revenue.toDouble())
        params.putString("currency", "USD")
        params.putInt("precision", precision)
        params.putString("adunitid", adUnitId)
        params.putString("network", network)
        logPaidAdImpressionValue(context, revenue / 1000000.0, precision, adUnitId, network)
        FirebaseAnalyticsUtil.logEventWithAds(context, params)
        FacebookEventUtils.logEventWithAds(context, params)
        SharePreferenceUtils.updateCurrentTotalRevenueAd(context, revenue)
        logCurrentTotalRevenueAd(context, "event_current_total_revenue_ad")
        AppUtil.currentTotalRevenue001Ad += revenue
        SharePreferenceUtils.updateCurrentTotalRevenue001Ad(context, AppUtil.currentTotalRevenue001Ad)
        logTotalRevenue001Ad(context)
        logTotalRevenueAdIn3DaysIfNeed(context)
        logTotalRevenueAdIn7DaysIfNeed(context)
    }

    private fun logPaidAdImpressionValue(context: Context, value: Double, precision: Int, adunitid: String, network: String?) {
        val params = Bundle()
        params.putDouble("value", value)
        params.putString("currency", "USD")
        params.putInt("precision", precision)
        params.putString("adunitid", adunitid)
        params.putString("network", network)
        AzAdjust.logPaidAdImpressionValue(value, "USD")
        FirebaseAnalyticsUtil.logPaidAdImpressionValue(context, params)
        FacebookEventUtils.logPaidAdImpressionValue(context, params)
    }

    @JvmStatic
    fun logClickAdsEvent(context: Context, adUnitId: String) {
        AppLogger.d(TAG, String.format("User click ad for ad unit %s.", adUnitId))
        val bundle = Bundle()
        bundle.putString("ad_unit_id", adUnitId)
        FirebaseAnalyticsUtil.logClickAdsEvent(context, bundle)
        FacebookEventUtils.logClickAdsEvent(context, bundle)
    }

    @JvmStatic
    fun logCurrentTotalRevenueAd(context: Context, eventName: String) {
        val currentTotalRevenue = SharePreferenceUtils.getCurrentTotalRevenueAd(context)
        val bundle = Bundle()
        bundle.putFloat("value", currentTotalRevenue)
        FirebaseAnalyticsUtil.logCurrentTotalRevenueAd(context, eventName, bundle)
        FacebookEventUtils.logCurrentTotalRevenueAd(context, eventName, bundle)
    }

    @JvmStatic
    fun logTotalRevenue001Ad(context: Context) {
        val revenue = AppUtil.currentTotalRevenue001Ad
        if (revenue / 1000000.0f >= 0.01) {
            AppUtil.currentTotalRevenue001Ad = 0.0f
            SharePreferenceUtils.updateCurrentTotalRevenue001Ad(context, 0.0f)
            val bundle = Bundle()
            bundle.putFloat("value", revenue / 1000000.0f)
            FirebaseAnalyticsUtil.logTotalRevenue001Ad(context, bundle)
            FacebookEventUtils.logTotalRevenue001Ad(context, bundle)
        }
    }

    @JvmStatic
    fun logTotalRevenueAdIn3DaysIfNeed(context: Context) {
        val installTime = SharePreferenceUtils.getInstallTime(context)
        if (!SharePreferenceUtils.isPushRevenue3Day(context) && System.currentTimeMillis() - installTime >= 259200000) {
            AppLogger.d(TAG, "logTotalRevenueAdAt3DaysIfNeed: ")
            logCurrentTotalRevenueAd(context, "event_total_revenue_ad_in_3_days")
            SharePreferenceUtils.setPushedRevenue3Day(context)
        }
    }

    @JvmStatic
    fun logTotalRevenueAdIn7DaysIfNeed(context: Context) {
        val installTime = SharePreferenceUtils.getInstallTime(context)
        if (!SharePreferenceUtils.isPushRevenue7Day(context) && System.currentTimeMillis() - installTime >= 604800000) {
            AppLogger.d(TAG, "logTotalRevenueAdAt7DaysIfNeed: ")
            logCurrentTotalRevenueAd(context, "event_total_revenue_ad_in_7_days")
            SharePreferenceUtils.setPushedRevenue7Day(context)
        }
    }

    @JvmStatic
    fun trackAdRevenue(id: String) {
        AzAdjust.trackAdRevenue(id)
    }

    @JvmStatic
    fun onTrackEvent(eventName: String) {
        AzAdjust.onTrackEvent(eventName)
    }

    @JvmStatic
    fun onTrackTokenFcm(token: String, context: Context) {
        AzAdjust.pushTrackTokenFcm(token, context)
    }

    @JvmStatic
    fun onTrackEvent(eventName: String, id: String) {
        AzAdjust.onTrackEvent(eventName, id)
    }

    @JvmStatic
    fun onTrackRevenue(eventName: String, revenue: Float, currency: String) {
        AzAdjust.onTrackRevenue(eventName, revenue, currency)
    }

    @Deprecated("")
    @JvmStatic
    fun onTrackRevenuePurchase(revenue: Float, currency: String, idPurchase: String, typeIAP: Int) {
        AzAdjust.onTrackRevenuePurchase(revenue, currency)
        AzAppsflyer.getInstance().onTrackRevenuePurchase(revenue, currency, idPurchase, typeIAP)
    }

    @JvmStatic
    fun onTrackRevenuePurchase(revenue: Float, currency: String, idPurchase: String, typeIAP: Int, purchaseToken: String) {
        AzAdjust.onTrackRevenuePurchase(revenue, currency, idPurchase, purchaseToken)
        AzAppsflyer.getInstance().onTrackRevenuePurchase(revenue, currency, idPurchase, typeIAP)
    }

    @JvmStatic
    fun onTrackRevenuePurchase(
        revenue: Float,
        currency: String,
        idPurchase: String,
        typeIAP: Int,
        purchaseToken: String,
        orderId: String,
        signature: String,
        priceMicros: Long
    ) {
        AzAdjust.onTrackRevenueSubscription(priceMicros, currency, idPurchase, orderId, signature, purchaseToken)
        AzAppsflyer.getInstance().onTrackRevenuePurchase(revenue, currency, idPurchase, typeIAP)
    }

    @JvmStatic
    fun pushTrackEventAdmob(adValue: AdValue, adSourceName: String) {
        AzAdjust.pushTrackEventAdmob(adValue, adSourceName)
    }

    @JvmStatic
    fun onTrackImpression() {
        AzAdjust.onTrackImpression()
    }
}
