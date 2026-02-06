package com.applovin.impl;

import com.applovin.impl.mediation.ads.a;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxAdListener;
import com.applovin.mediation.MaxAdRequestListener;
import com.applovin.mediation.MaxAdRevenueListener;
import com.applovin.mediation.MaxAdViewAdListener;
import com.applovin.mediation.MaxError;
import com.applovin.mediation.MaxReward;
import com.applovin.mediation.MaxRewardedAdListener;

public abstract class z2 implements MaxAdListener, MaxRewardedAdListener, MaxAdViewAdListener, MaxAdRevenueListener, a.C0012a {
    private final a.C0012a a;

    public z2(a.C0012a aVar) {
        this.a = aVar;
    }

    public void onAdClicked(MaxAd maxAd) {
        l2.a((MaxAdListener) this.a, maxAd);
    }

    public void onAdCollapsed(MaxAd maxAd) {
        l2.b((MaxAdListener) this.a, maxAd);
    }

    public void onAdDisplayFailed(MaxAd maxAd, MaxError maxError) {
        l2.a((MaxAdListener) this.a, maxAd, maxError);
    }

    public void onAdDisplayed(MaxAd maxAd) {
        l2.c((MaxAdListener) this.a, maxAd);
    }

    public void onAdExpanded(MaxAd maxAd) {
        l2.d((MaxAdListener) this.a, maxAd);
    }

    public void onAdHidden(MaxAd maxAd) {
        l2.e(this.a, maxAd);
    }

    public void onAdRequestStarted(String str) {
        l2.a((MaxAdRequestListener) this.a, str);
    }

    public void onAdRevenuePaid(MaxAd maxAd) {
        l2.a((MaxAdRevenueListener) this.a, maxAd);
    }

    public void onUserRewarded(MaxAd maxAd, MaxReward maxReward) {
        l2.a((MaxAdListener) this.a, maxAd, maxReward);
    }
}
