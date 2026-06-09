package com.ads.control.funtion

import com.google.android.gms.ads.rewarded.RewardItem

interface RewardCallback {
    fun onUserEarnedReward(rewardItem: RewardItem)

    fun onRewardedAdClosed()

    fun onRewardedAdFailedToShow(i: Int)

    fun onAdClicked()

    fun onAdImpression()
}
