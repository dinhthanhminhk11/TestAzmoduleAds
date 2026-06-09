package com.ads.control.ads

import com.ads.control.ads.wrapper.ApAdError
import com.ads.control.ads.wrapper.ApInterstitialAd
import com.ads.control.ads.wrapper.ApNativeAd
import com.ads.control.ads.wrapper.ApRewardAd
import com.ads.control.ads.wrapper.ApRewardItem

open class AzAdCallback {
    open fun onNextAction() {}

    open fun onAdClosed() {}

    open fun onAdFailedToLoad(adError: ApAdError?) {}

    open fun onAdFailedToShow(adError: ApAdError?) {}

    open fun onAdLoaded() {}

    open fun onRewardAdLoaded(apRewardAd: ApRewardAd) {}

    open fun onAdSplashReady() {}

    open fun onInterstitialLoad(interstitialAd: ApInterstitialAd?) {}

    open fun onAdClicked() {}

    open fun onAdImpression() {}

    open fun onNativeAdLoaded(nativeAd: ApNativeAd) {}

    open fun onUserEarnedReward(rewardItem: ApRewardItem) {}

    open fun onInterstitialShow() {}
}
