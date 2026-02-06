package com.bytedance.sdk.openadsdk.Is.Eq;

import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAd;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAdLoadListener;
import com.bytedance.sdk.openadsdk.utils.jT;

public class Is implements PAGInterstitialAdLoadListener {
    /* access modifiers changed from: private */
    public final PAGInterstitialAdLoadListener Is;

    public Is(PAGInterstitialAdLoadListener pAGInterstitialAdLoadListener) {
        this.Is = pAGInterstitialAdLoadListener;
    }

    public void onError(final int i, final String str) {
        if (this.Is != null) {
            if (str == null) {
                str = "Unknown exception.";
            }
            jT.Is((Runnable) new Runnable() {
                public void run() {
                    if (Is.this.Is != null) {
                        Is.this.Is.onError(i, str);
                    }
                }
            });
        }
    }

    /* renamed from: Is */
    public void onAdLoaded(final PAGInterstitialAd pAGInterstitialAd) {
        if (this.Is != null) {
            jT.Is((Runnable) new Runnable() {
                public void run() {
                    if (Is.this.Is != null) {
                        Is.this.Is.onAdLoaded(pAGInterstitialAd);
                    }
                }
            });
        }
    }
}
