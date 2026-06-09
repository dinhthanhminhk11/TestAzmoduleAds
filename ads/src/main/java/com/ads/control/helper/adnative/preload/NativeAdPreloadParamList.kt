package com.ads.control.helper.adnative.preload

import androidx.annotation.LayoutRes

data class NativeAdPreloadParamList(
    val listId: List<String>,
    @param:LayoutRes val layoutId: Int
) : NativeAdPreloadParam
