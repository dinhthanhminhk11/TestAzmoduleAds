package com.ads.control.helper.adnative.params

import com.ads.control.ads.wrapper.ApNativeAd
import com.ads.control.helper.params.IAdsParam

sealed class NativeAdParam : IAdsParam {

    data class Ready(val nativeAd: ApNativeAd) : NativeAdParam()

    sealed class Request : NativeAdParam() {

        object CreateRequest : Request()

        object ResumeRequest : Request()

        companion object {
            @JvmStatic
            fun create(): Request = CreateRequest
        }
    }
}
