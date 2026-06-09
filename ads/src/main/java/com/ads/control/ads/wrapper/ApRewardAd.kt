package com.ads.control.ads.wrapper

import com.google.android.gms.ads.rewarded.RewardedAd
import com.google.android.gms.ads.rewardedinterstitial.RewardedInterstitialAd

class ApRewardAd : ApAdBase {
    private var admobReward: RewardedAd? = null
    private var admobRewardInter: RewardedInterstitialAd? = null

    constructor() : super()

    constructor(status: StatusAd) : super(status)

    constructor(admobRewardInter: RewardedInterstitialAd?) {
        this.admobRewardInter = admobRewardInter
        this.status = StatusAd.AD_LOADED
    }

    constructor(admobReward: RewardedAd?) {
        this.admobReward = admobReward
        this.status = StatusAd.AD_LOADED
    }

    fun setAdmobReward(admobReward: RewardedAd?) {
        this.admobReward = admobReward
        this.status = StatusAd.AD_LOADED
    }

    fun setAdmobReward(admobRewardInter: RewardedInterstitialAd?) {
        this.admobRewardInter = admobRewardInter
    }

    fun getAdmobReward(): RewardedAd? = admobReward

    fun getAdmobRewardInter(): RewardedInterstitialAd? = admobRewardInter

    fun clean() {
        admobReward = null
        admobRewardInter = null
    }

    override fun isReady(): Boolean = !(admobReward == null && admobRewardInter == null)

    fun isRewardInterstitial(): Boolean = admobRewardInter != null
}
