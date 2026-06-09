package com.ads.control.ads.wrapper

import com.google.android.gms.ads.interstitial.InterstitialAd

class ApInterstitialAd : ApAdBase {
    private var interstitialAd: InterstitialAd? = null

    constructor(status: StatusAd) : super(status)

    constructor() : super()

    constructor(interstitialAd: InterstitialAd?) {
        this.interstitialAd = interstitialAd
        this.status = StatusAd.AD_LOADED
    }

    fun setInterstitialAd(interstitialAd: InterstitialAd?) {
        this.interstitialAd = interstitialAd
        this.status = StatusAd.AD_LOADED
    }

    override fun isReady(): Boolean = interstitialAd != null

    fun getInterstitialAd(): InterstitialAd? = interstitialAd
}
