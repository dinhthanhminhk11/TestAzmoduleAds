package com.ads.control.ads.wrapper

abstract class ApAdBase(
    protected var status: StatusAd = StatusAd.AD_INIT
) {
    abstract fun isReady(): Boolean
    val isNotReady: Boolean
        get() = !isReady()

    val isLoading: Boolean
        get() = status == StatusAd.AD_LOADING

    val isLoadFail: Boolean
        get() = status == StatusAd.AD_LOAD_FAIL
}
