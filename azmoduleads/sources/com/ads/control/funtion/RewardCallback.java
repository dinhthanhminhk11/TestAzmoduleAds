package com.ads.control.funtion;

import com.google.android.gms.ads.rewarded.RewardItem;

/* loaded from: azmoduleads-1.2.6.aar:classes.jar:com/ads/control/funtion/RewardCallback.class */
public interface RewardCallback {
    void onUserEarnedReward(RewardItem rewardItem);

    void onRewardedAdClosed();

    void onRewardedAdFailedToShow(int i);

    void onAdClicked();

    void onAdImpression();
}
