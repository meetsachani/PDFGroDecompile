package com.applovin.mediation;

public interface MaxRewardedAdListener extends MaxAdListener {
    void onUserRewarded(MaxAd maxAd, MaxReward maxReward);
}
