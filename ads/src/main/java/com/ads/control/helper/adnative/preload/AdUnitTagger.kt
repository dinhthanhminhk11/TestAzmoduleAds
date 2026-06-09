package com.ads.control.helper.adnative.preload

import com.ads.control.ads.wrapper.ApNativeAd
import java.util.Collections
import java.util.WeakHashMap

object AdUnitTagger {

    private val map: MutableMap<Any, String> = Collections.synchronizedMap(WeakHashMap())

    fun tag(nativeAd: ApNativeAd, adUnit: String) {
        map[nativeAd] = adUnit
    }

    fun idOf(ad: ApNativeAd): String? = map[ad]
}
