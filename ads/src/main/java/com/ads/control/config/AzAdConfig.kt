package com.ads.control.config

import android.app.Application

class AzAdConfig {
    companion object {
        const val ENVIRONMENT_DEVELOP = "develop"
        const val ENVIRONMENT_PRODUCTION = "production"
        const val DEFAULT_TOKEN_FACEBOOK_SDK = "client_token"
    }

    var numberOfTimesReloadAds: Int = 0
    private var isVariantDev: Boolean = false
    var adjustConfig: AdjustConfig? = null
    var adsConsentConfig: AdsConsentConfig? = null
    var appsflyerConfig: AppsflyerConfig? = null
    var taichiConfig: TaichiConfig? = null
    var eventNamePurchase: String? = ""
    var idAdResume: String? = null
        set(value) {
            field = value
            enableAdResume = true
        }
    var listIdAdResume: List<String>? = null
        set(value) {
            field = value
            enableAdResume = true
        }
    var listDeviceTest: List<String> = ArrayList()
    val application: Application
    private var enableAdResume: Boolean = false
    var facebookClientToken: String? = DEFAULT_TOKEN_FACEBOOK_SDK
    var intervalInterstitialAd: Int = 0

    constructor(application: Application) {
        this.application = application
    }

    constructor(application: Application, environment: String) {
        this.isVariantDev = environment == ENVIRONMENT_DEVELOP
        this.application = application
    }

    fun setEnvironment(environment: String) {
        this.isVariantDev = environment == ENVIRONMENT_DEVELOP
    }

    fun isVariantDev(): Boolean = isVariantDev

    fun isEnableAdResume(): Boolean = enableAdResume

    fun isEnableAppsflyer(): Boolean = appsflyerConfig?.isEnableAppsflyer ?: false
}
