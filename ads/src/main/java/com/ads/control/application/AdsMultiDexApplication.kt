package com.ads.control.application

import androidx.multidex.MultiDexApplication
import com.ads.control.config.AzAdConfig
import com.ads.control.event.FirebaseAnalyticsUtil
import com.ads.control.util.AppUtil
import com.ads.control.util.SharePreferenceUtils

abstract class AdsMultiDexApplication : MultiDexApplication() {
    @JvmField
    protected var azAdConfig: AzAdConfig? = null

    @JvmField
    protected var listTestDevice: List<String>? = null

    override fun onCreate() {
        super.onCreate()
        listTestDevice = ArrayList()
        azAdConfig = AzAdConfig(this)
        if (SharePreferenceUtils.getInstallTime(this) == 0L) {
            SharePreferenceUtils.setInstallTime(this)
        }
        FirebaseAnalyticsUtil.init(this)
        AppUtil.currentTotalRevenue001Ad = SharePreferenceUtils.getCurrentTotalRevenue001Ad(this)
    }
}
