package com.bytedance.sdk.openadsdk.Is.eV;

import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAd;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAdLoadListener;
import com.bytedance.sdk.openadsdk.utils.jT;

public class vDE implements PAGRewardedAdLoadListener {
    /* access modifiers changed from: private */
    public final PAGRewardedAdLoadListener Is;

    public vDE(PAGRewardedAdLoadListener pAGRewardedAdLoadListener) {
        this.Is = pAGRewardedAdLoadListener;
    }

    public void onError(final int i, final String str) {
        if (this.Is != null) {
            if (str == null) {
                str = "Unknown exception.";
            }
            jT.Is((Runnable) new Runnable() {
                public void run() {
                    if (vDE.this.Is != null) {
                        vDE.this.Is.onError(i, str);
                    }
                }
            });
        }
    }

    /* renamed from: Is */
    public void onAdLoaded(final PAGRewardedAd pAGRewardedAd) {
        if (this.Is != null) {
            jT.Is((Runnable) new Runnable() {
                public void run() {
                    if (vDE.this.Is != null) {
                        vDE.this.Is.onAdLoaded(pAGRewardedAd);
                    }
                }
            });
        }
    }
}
