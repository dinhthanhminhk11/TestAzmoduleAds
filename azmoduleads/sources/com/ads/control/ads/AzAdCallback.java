package com.ads.control.ads;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.ads.control.ads.wrapper.ApAdError;
import com.ads.control.ads.wrapper.ApInterstitialAd;
import com.ads.control.ads.wrapper.ApNativeAd;
import com.ads.control.ads.wrapper.ApRewardAd;
import com.ads.control.ads.wrapper.ApRewardItem;

/* loaded from: azmoduleads-1.2.6.aar:classes.jar:com/ads/control/ads/AzAdCallback.class */
public class AzAdCallback {
    public void onNextAction() {
    }

    public void onAdClosed() {
    }

    public void onAdFailedToLoad(@Nullable ApAdError adError) {
    }

    public void onAdFailedToShow(@Nullable ApAdError adError) {
    }

    public void onAdLoaded() {
    }

    public void onRewardAdLoaded(ApRewardAd apRewardAd) {
    }

    public void onAdSplashReady() {
    }

    public void onInterstitialLoad(@Nullable ApInterstitialAd interstitialAd) {
    }

    public void onAdClicked() {
    }

    public void onAdImpression() {
    }

    public void onNativeAdLoaded(@NonNull ApNativeAd nativeAd) {
    }

    public void onUserEarnedReward(@NonNull ApRewardItem rewardItem) {
    }

    public void onInterstitialShow() {
    }
}
