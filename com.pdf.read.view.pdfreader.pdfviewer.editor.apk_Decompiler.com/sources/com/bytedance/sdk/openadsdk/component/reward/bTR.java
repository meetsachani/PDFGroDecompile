package com.bytedance.sdk.openadsdk.component.reward;

import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAd;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAdLoadListener;
import com.bytedance.sdk.openadsdk.utils.jT;

public class bTR implements PAGRewardedAdLoadListener {
    final PAGRewardedAdLoadListener Is;

    public bTR(PAGRewardedAdLoadListener pAGRewardedAdLoadListener) {
        this.Is = pAGRewardedAdLoadListener;
    }

    /* renamed from: Is */
    public void onAdLoaded(final PAGRewardedAd pAGRewardedAd) {
        if (this.Is != null) {
            jT.Is((Runnable) new Runnable() {
                public void run() {
                    PAGRewardedAdLoadListener pAGRewardedAdLoadListener = bTR.this.Is;
                    if (pAGRewardedAdLoadListener != null) {
                        pAGRewardedAdLoadListener.onAdLoaded(pAGRewardedAd);
                    }
                }
            });
        }
    }

    public void onError(final int i, final String str) {
        if (this.Is != null) {
            jT.Is((Runnable) new Runnable() {
                public void run() {
                    PAGRewardedAdLoadListener pAGRewardedAdLoadListener = bTR.this.Is;
                    if (pAGRewardedAdLoadListener != null) {
                        pAGRewardedAdLoadListener.onError(i, str);
                    }
                }
            });
        }
    }
}
