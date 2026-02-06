package com.bytedance.sdk.openadsdk.component.Eq;

import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAd;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAdLoadListener;
import com.bytedance.sdk.openadsdk.utils.jT;

public class vDE implements PAGInterstitialAdLoadListener {
    final PAGInterstitialAdLoadListener Is;

    public vDE(PAGInterstitialAdLoadListener pAGInterstitialAdLoadListener) {
        this.Is = pAGInterstitialAdLoadListener;
    }

    /* renamed from: Is */
    public void onAdLoaded(final PAGInterstitialAd pAGInterstitialAd) {
        if (this.Is != null) {
            jT.Is((Runnable) new Runnable() {
                public void run() {
                    PAGInterstitialAdLoadListener pAGInterstitialAdLoadListener = vDE.this.Is;
                    if (pAGInterstitialAdLoadListener != null) {
                        pAGInterstitialAdLoadListener.onAdLoaded(pAGInterstitialAd);
                    }
                }
            });
        }
    }

    public void onError(final int i, final String str) {
        if (this.Is != null) {
            jT.Is((Runnable) new Runnable() {
                public void run() {
                    PAGInterstitialAdLoadListener pAGInterstitialAdLoadListener = vDE.this.Is;
                    if (pAGInterstitialAdLoadListener != null) {
                        pAGInterstitialAdLoadListener.onError(i, str);
                    }
                }
            });
        }
    }
}
