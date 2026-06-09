package com.ads.control.event

import android.content.Context
import android.os.Bundle
import com.ads.control.funtion.AdType
import com.ads.control.util.AppLogger
import com.ads.control.util.SharePreferenceUtils
import com.google.android.gms.ads.AdValue
import java.util.Calendar
import java.util.TimeZone

object AzTaichi {
    private const val TAG = "AzTaichi"
    private const val EVENT_DAILY_ADS_REVENUE = "Daily_Ads_Revenue"
    private const val DEFAULT_REVENUE_THRESHOLD_USD = 0.01
    private const val DEFAULT_DAY2_IMPRESSION_THRESHOLD = 10

    private var enableTaichi = false
    private var revenueThresholdUsd = DEFAULT_REVENUE_THRESHOLD_USD
    private var day2ImpressionThreshold = DEFAULT_DAY2_IMPRESSION_THRESHOLD

    @JvmStatic
    @JvmOverloads
    fun configure(
        enableTaichi: Boolean,
        day2ImpressionThreshold: Int = DEFAULT_DAY2_IMPRESSION_THRESHOLD,
        revenueThresholdUsd: Double = DEFAULT_REVENUE_THRESHOLD_USD
    ) {
        this.enableTaichi = enableTaichi
        this.day2ImpressionThreshold = day2ImpressionThreshold
        this.revenueThresholdUsd = revenueThresholdUsd
    }

    @JvmStatic
    fun isEnabled(): Boolean = enableTaichi

    @JvmStatic
    fun onTrackingPaidImpression(context: Context, adValue: AdValue, adFormat: AdType) {
        if (enableTaichi) {
            val revenueUsd = adValue.valueMicros / 1000000.0
            val bundle = Bundle()
            bundle.putString("ad_platform", "Admob")
            bundle.putString("ad_format", adFormat.toString())
            bundle.putString("currency", "USD")
            bundle.putDouble("value", revenueUsd)
            FirebaseAnalyticsUtil.logEventTracking(context, "azura_paid_ad_impression", bundle)
        }
    }

    @JvmStatic
    fun onTrackingDailyRevenue(context: Context, adValue: AdValue, adFormat: AdType) {
        if (enableTaichi) {
            if (SharePreferenceUtils.isDailyAdsRevenueLogged(context)) {
                AppLogger.d(TAG, "Daily_Ads_Revenue event already logged, skipping")
                return
            }
            val revenueUsd = adValue.valueMicros / 1000000.0
            val currentDayTimestamp = getLocalDayTimestamp()
            var firstImpressionDay = SharePreferenceUtils.getFirstImpressionDay(context)
            if (firstImpressionDay == 0L) {
                SharePreferenceUtils.setFirstImpressionDay(context, currentDayTimestamp)
                firstImpressionDay = currentDayTimestamp
                AppLogger.d(TAG, "First impression day set: $firstImpressionDay")
            }
            val dayNumber = getDayNumber(firstImpressionDay, currentDayTimestamp)
            AppLogger.d(TAG, "Current day number: $dayNumber, revenue: $revenueUsd USD, format: $AppLogger")
            when (dayNumber) {
                1 -> handleDay1(context, revenueUsd, adFormat)
                2 -> handleDay2(context, revenueUsd, adFormat)
            }
        }
    }

    private fun handleDay1(context: Context, revenueUsd: Double, adFormat: AdType) {
        SharePreferenceUtils.addDay1Revenue(context, revenueUsd)
        val totalRevenue = SharePreferenceUtils.getDay1Revenue(context)
        AppLogger.d(TAG, "Day 1 - Total accumulated revenue: $totalRevenue USD")
        if (totalRevenue > revenueThresholdUsd) {
            logDailyAdsRevenueEvent(context, totalRevenue, adFormat)
        }
    }

    private fun handleDay2(context: Context, revenueUsd: Double, adFormat: AdType) {
        val impressionCount = SharePreferenceUtils.incrementDay2Impressions(context)
        val day1Revenue = SharePreferenceUtils.getDay1Revenue(context)
        AppLogger.d(TAG, "Day 2+ - Impression count: $impressionCount, Day 1 revenue: $day1Revenue USD")
        if (impressionCount >= day2ImpressionThreshold) {
            val totalRevenue = day1Revenue + revenueUsd
            logDailyAdsRevenueEvent(context, totalRevenue, adFormat)
        }
    }

    private fun logDailyAdsRevenueEvent(context: Context, totalRevenueUsd: Double, adFormat: AdType) {
        if (SharePreferenceUtils.isDailyAdsRevenueLogged(context)) {
            AppLogger.d(TAG, "Event already logged (race condition prevented)")
            return
        }
        SharePreferenceUtils.setDailyAdsRevenueLogged(context)
        val bundle = Bundle()
        bundle.putString("ad_platform", "Admob")
        bundle.putString("ad_format", adFormat.toString())
        bundle.putString("currency", "USD")
        bundle.putDouble("value", totalRevenueUsd)
        FirebaseAnalyticsUtil.logEventTracking(context, EVENT_DAILY_ADS_REVENUE, bundle)
        AppLogger.d(TAG, "Daily_Ads_Revenue event logged, value: $totalRevenueUsd USD")
    }

    private fun getLocalDayTimestamp(): Long {
        val calendar = Calendar.getInstance(TimeZone.getDefault())
        calendar.set(Calendar.HOUR_OF_DAY, 0)
        calendar.set(Calendar.MINUTE, 0)
        calendar.set(Calendar.SECOND, 0)
        calendar.set(Calendar.MILLISECOND, 0)
        return calendar.timeInMillis
    }

    private fun getDayNumber(firstDayTimestamp: Long, currentDayTimestamp: Long): Int {
        val diffMillis = currentDayTimestamp - firstDayTimestamp
        val diffDays = (diffMillis / 86400000).toInt()
        return diffDays + 1
    }
}
