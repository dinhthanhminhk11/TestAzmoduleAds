package com.ads.control.helper.adnative.params

import com.google.android.gms.ads.nativead.NativeAd

enum class AdNativeMediation(val clazz: String) {
    ADMOB("AdMobAdapter"),
    FACEBOOK("FacebookMediationAdapter"),
    APPLOVIN("AppLovinMediationAdapter"),
    MINTEGRAL("MintegralMediationAdapter"),
    PANGLE("PangleMediationAdapter"),
    VUNGLE("VungleMediationAdapter");

    companion object {
        fun get(nativeAd: NativeAd): AdNativeMediation? {
            val adapterClassName =
                nativeAd.responseInfo?.mediationAdapterClassName ?: return null
            return entries.firstOrNull { adapterClassName.contains(it.clazz) }
        }
    }
}
