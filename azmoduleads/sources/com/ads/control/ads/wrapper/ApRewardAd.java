package com.ads.control.ads.wrapper;

import com.google.android.gms.ads.rewarded.RewardedAd;
import com.google.android.gms.ads.rewardedinterstitial.RewardedInterstitialAd;

/* loaded from: azmoduleads-1.2.6.aar:classes.jar:com/ads/control/ads/wrapper/ApRewardAd.class */
public class ApRewardAd extends ApAdBase {
    private RewardedAd admobReward;
    private RewardedInterstitialAd admobRewardInter;

    public ApRewardAd() {
    }

    public ApRewardAd(StatusAd status) {
        super(status);
    }

    public void setAdmobReward(RewardedAd admobReward) {
        this.admobReward = admobReward;
        this.status = StatusAd.AD_LOADED;
    }

    public void setAdmobReward(RewardedInterstitialAd admobRewardInter) {
        this.admobRewardInter = admobRewardInter;
    }

    public ApRewardAd(RewardedInterstitialAd admobRewardInter) {
        this.admobRewardInter = admobRewardInter;
        this.status = StatusAd.AD_LOADED;
    }

    public ApRewardAd(RewardedAd admobReward) {
        this.admobReward = admobReward;
        this.status = StatusAd.AD_LOADED;
    }

    public RewardedAd getAdmobReward() {
        return this.admobReward;
    }

    public RewardedInterstitialAd getAdmobRewardInter() {
        return this.admobRewardInter;
    }

    public void clean() {
        this.admobReward = null;
        this.admobRewardInter = null;
    }

    @Override // com.ads.control.ads.wrapper.ApAdBase
    public boolean isReady() {
        return (this.admobReward == null && this.admobRewardInter == null) ? false : true;
    }

    public boolean isRewardInterstitial() {
        return this.admobRewardInter != null;
    }
}
