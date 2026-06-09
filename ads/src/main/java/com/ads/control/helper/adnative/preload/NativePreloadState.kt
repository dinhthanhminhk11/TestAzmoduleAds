package com.ads.control.helper.adnative.preload

import com.ads.control.ads.wrapper.ApNativeAd

sealed class NativePreloadState {

    object None : NativePreloadState()

    object Start : NativePreloadState()

    data class Consume(val apNativeAd: ApNativeAd) : NativePreloadState()

    object Complete : NativePreloadState()

    object Error : NativePreloadState()
}
