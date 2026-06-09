package com.ads.control.helper.adnative.preload

import androidx.annotation.LayoutRes

data class SingleNativeAdPreloadParam(
    val idAd: String,
    @param:LayoutRes val layoutId: Int
) : NativeAdPreloadParam
