package com.ads.control.event

import android.app.Application
import android.content.Context
import com.ads.control.funtion.AdType
import com.ads.control.util.AppLogger
import com.appsflyer.AFAdRevenueData
import com.appsflyer.AppsFlyerLib
import com.appsflyer.MediationNetwork
import com.appsflyer.attribution.AppsFlyerRequestListener
import com.google.android.gms.ads.AdValue

class AzAppsflyer {
    private var context: Context? = null

    fun init(context: Application, devKey: String) {
        init(context, devKey, false)
    }

    fun init(context: Application, devKey: String, enableDebugLog: Boolean) {
        this.context = context
        AppsFlyerLib.getInstance().init(devKey, null, context)
        AppsFlyerLib.getInstance().start(context)
        AppsFlyerLib.getInstance().setDebugLog(enableDebugLog)
    }

    fun onTrackEventAddToCard(contentId: String) {
        val eventValues = HashMap<String, Any>()
        eventValues["af_content_id"] = contentId
        AppsFlyerLib.getInstance().logEvent(context!!, "af_add_to_cart", eventValues, object : AppsFlyerRequestListener {
            override fun onSuccess() {
                AppLogger.i(TAG, "onTrackEventAddToCard contentId:$contentId success ")
            }

            override fun onError(i: Int, s: String) {
                AppLogger.i(TAG, "onTrackEventAddToCard contentId:$contentId error: $s")
            }
        })
    }

    internal fun onTrackRevenuePurchase(price: Float, currency: String, contentId: String, typeIAP: Int) {
        val type = if (typeIAP == 1) "inapp" else "subs"
        val eventValues = HashMap<String, Any>()
        eventValues["af_revenue"] = price
        eventValues["af_content_id"] = contentId
        eventValues["af_currency"] = currency
        eventValues["af_content_type"] = type
        AppsFlyerLib.getInstance().logEvent(context!!, "af_purchase", eventValues, object : AppsFlyerRequestListener {
            override fun onSuccess() {
                AppLogger.i(TAG, "onTrackRevenuePurchase contentId:$contentId success ")
            }

            override fun onError(i: Int, s: String) {
                AppLogger.i(TAG, "onTrackRevenuePurchase contentId:$contentId error: $s")
            }
        })
    }

    fun pushTrackEventAdmobNew(adValue: AdValue, idAd: String, adType: AdType, adMediationNetwork: String) {
        val monetization: String = when (adMediationNetwork) {
            "com.google.ads.mediation.applovin.ApplovinAdapter",
            "com.google.ads.mediation.applovin.AppLovinMediationAdapter" -> "applovin"
            "com.google.ads.mediation.fyber.FyberMediationAdapter" -> "fyber"
            "com.google.ads.mediation.inmobi.InMobiAdapter" -> "inmobi"
            "com.google.ads.mediation.ironsource.IronSourceAdapter",
            "com.google.ads.mediation.ironsource.IronSourceRewardedAdapter" -> "ironsource"
            "com.vungle.mediation.VungleInterstitialAdapter",
            "com.vungle.mediation.VungleAdapter" -> "vungle"
            "com.google.ads.mediation.facebook.FacebookAdapter",
            "com.google.ads.mediation.facebook.FacebookMediationAdapter" -> "facebook"
            "com.mbridge.msdk",
            "com.google.ads.mediation.mintegral.MintegralMediationAdapter" -> "mintegral"
            "com.pangle.ads",
            "com.google.ads.mediation.pangle.PangleMediationAdapter" -> "pangle"
            "com.google.ads.mediation.unity.UnityAdapter",
            "com.google.ads.mediation.unity.UnityMediationAdapter" -> "unity"
            else -> "admob"
        }
        AppLogger.i(
            TAG,
            "pushTrackEventAdmob  enableAppsflyer:" + enableAppsflyer + " --- value: " + (adValue.valueMicros / 1000000.0) + " -- adType: " + adType.toString() + " -- monetization: " + monetization
        )
        if (enableAppsflyer) {
            val customParams = HashMap<String, String>()
            customParams["ad_type"] = adType.toString()
            val adRevenueData = AFAdRevenueData(
                monetization,
                MediationNetwork.GOOGLE_ADMOB,
                "USD",
                adValue.valueMicros / 1000000.0
            )
            AppsFlyerLib.getInstance().logAdRevenue(adRevenueData, customParams)
        }
    }

    fun updateServerUninstallToken(context: Application, token: String) {
        AppsFlyerLib.getInstance().updateServerUninstallToken(context, token)
    }

    fun onTrackRevenue(context: Context, eventName: String, revenue: Float, currency: String) {
    }

    fun onTrackRevenuePurchase(revenue: Float, currency: String) {
    }

    companion object {
        private const val TAG = "AzAppsflyer"
        private var azAppsflyer: AzAppsflyer? = null

        @JvmField
        var enableAppsflyer = false

        @JvmStatic
        fun getInstance(): AzAppsflyer {
            if (azAppsflyer == null) {
                azAppsflyer = AzAppsflyer()
            }
            return azAppsflyer!!
        }
    }
}
