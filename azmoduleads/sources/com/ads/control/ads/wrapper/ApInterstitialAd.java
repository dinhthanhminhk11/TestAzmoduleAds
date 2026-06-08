package com.ads.control.ads.wrapper;

import com.google.android.gms.ads.interstitial.InterstitialAd;

/* loaded from: azmoduleads-1.2.6.aar:classes.jar:com/ads/control/ads/wrapper/ApInterstitialAd.class */
public class ApInterstitialAd extends ApAdBase {
    private InterstitialAd interstitialAd;

    public ApInterstitialAd(StatusAd status) {
        super(status);
    }

    public ApInterstitialAd() {
    }

    public ApInterstitialAd(InterstitialAd interstitialAd) {
        this.interstitialAd = interstitialAd;
        this.status = StatusAd.AD_LOADED;
    }

    public void setInterstitialAd(InterstitialAd interstitialAd) {
        this.interstitialAd = interstitialAd;
        this.status = StatusAd.AD_LOADED;
    }

    @Override // com.ads.control.ads.wrapper.ApAdBase
    public boolean isReady() {
        return this.interstitialAd != null;
    }

    public InterstitialAd getInterstitialAd() {
        return this.interstitialAd;
    }
}
