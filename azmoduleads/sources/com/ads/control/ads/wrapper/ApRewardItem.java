package com.ads.control.ads.wrapper;

import com.google.android.gms.ads.rewarded.RewardItem;

/* loaded from: azmoduleads-1.2.6.aar:classes.jar:com/ads/control/ads/wrapper/ApRewardItem.class */
public class ApRewardItem {
    private RewardItem admobRewardItem;

    public ApRewardItem(RewardItem admobRewardItem) {
        this.admobRewardItem = admobRewardItem;
    }

    public RewardItem getAdmobRewardItem() {
        return this.admobRewardItem;
    }

    public void setAdmobRewardItem(RewardItem admobRewardItem) {
        this.admobRewardItem = admobRewardItem;
    }
}
