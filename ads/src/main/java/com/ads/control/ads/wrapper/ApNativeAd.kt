package com.ads.control.ads.wrapper

import android.view.View
import com.google.android.gms.ads.nativead.NativeAd

class ApNativeAd : ApAdBase {
    private var layoutCustomNative: Int = 0
    private var nativeView: View? = null
    private var admobNativeAd: NativeAd? = null

    constructor(status: StatusAd) : super(status)

    constructor(layoutCustomNative: Int, nativeView: View?) {
        this.layoutCustomNative = layoutCustomNative
        this.nativeView = nativeView
        this.status = StatusAd.AD_LOADED
    }

    constructor(layoutCustomNative: Int, admobNativeAd: NativeAd?) {
        this.layoutCustomNative = layoutCustomNative
        this.admobNativeAd = admobNativeAd
        this.status = StatusAd.AD_LOADED
    }

    constructor() : super()

    fun getAdmobNativeAd(): NativeAd? = admobNativeAd

    fun setAdmobNativeAd(admobNativeAd: NativeAd?) {
        this.admobNativeAd = admobNativeAd
        if (admobNativeAd != null) {
            this.status = StatusAd.AD_LOADED
        }
    }

    override fun isReady(): Boolean = !(nativeView == null && admobNativeAd == null)

    fun getLayoutCustomNative(): Int = layoutCustomNative

    fun setLayoutCustomNative(layoutCustomNative: Int) {
        this.layoutCustomNative = layoutCustomNative
    }

    fun getNativeView(): View? = nativeView

    fun setNativeView(nativeView: View?) {
        this.nativeView = nativeView
    }

    override fun toString(): String {
        return "Status:$status == nativeView:$nativeView == admobNativeAd:$admobNativeAd"
    }
}
