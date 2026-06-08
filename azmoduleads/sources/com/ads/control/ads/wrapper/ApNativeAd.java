package com.ads.control.ads.wrapper;

import android.view.View;
import com.google.android.gms.ads.nativead.NativeAd;

/* loaded from: azmoduleads-1.2.6.aar:classes.jar:com/ads/control/ads/wrapper/ApNativeAd.class */
public class ApNativeAd extends ApAdBase {
    private int layoutCustomNative;
    private View nativeView;
    private NativeAd admobNativeAd;

    public ApNativeAd(StatusAd status) {
        super(status);
    }

    public ApNativeAd(int layoutCustomNative, View nativeView) {
        this.layoutCustomNative = layoutCustomNative;
        this.nativeView = nativeView;
        this.status = StatusAd.AD_LOADED;
    }

    public ApNativeAd(int layoutCustomNative, NativeAd admobNativeAd) {
        this.layoutCustomNative = layoutCustomNative;
        this.admobNativeAd = admobNativeAd;
        this.status = StatusAd.AD_LOADED;
    }

    public NativeAd getAdmobNativeAd() {
        return this.admobNativeAd;
    }

    public void setAdmobNativeAd(NativeAd admobNativeAd) {
        this.admobNativeAd = admobNativeAd;
        if (admobNativeAd != null) {
            this.status = StatusAd.AD_LOADED;
        }
    }

    public ApNativeAd() {
    }

    @Override // com.ads.control.ads.wrapper.ApAdBase
    boolean isReady() {
        return (this.nativeView == null && this.admobNativeAd == null) ? false : true;
    }

    public int getLayoutCustomNative() {
        return this.layoutCustomNative;
    }

    public void setLayoutCustomNative(int layoutCustomNative) {
        this.layoutCustomNative = layoutCustomNative;
    }

    public View getNativeView() {
        return this.nativeView;
    }

    public void setNativeView(View nativeView) {
        this.nativeView = nativeView;
    }

    public String toString() {
        return "Status:" + this.status + " == nativeView:" + this.nativeView + " == admobNativeAd:" + this.admobNativeAd;
    }
}
