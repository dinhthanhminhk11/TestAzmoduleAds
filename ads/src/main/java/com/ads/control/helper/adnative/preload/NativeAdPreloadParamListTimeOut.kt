package com.ads.control.helper.adnative.preload

import androidx.annotation.LayoutRes

data class NativeAdPreloadParamListTimeOut(
    val listId: List<String>,
    val listTimeOut: List<Long>,
    @param:LayoutRes val layoutId: Int
) : NativeAdPreloadParam
