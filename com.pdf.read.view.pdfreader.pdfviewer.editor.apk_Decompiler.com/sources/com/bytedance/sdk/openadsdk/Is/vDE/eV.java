package com.bytedance.sdk.openadsdk.Is.vDE;

import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdLoadListener;
import com.bytedance.sdk.openadsdk.utils.jT;

public class eV implements PAGNativeAdLoadListener {
    /* access modifiers changed from: private */
    public final PAGNativeAdLoadListener Is;

    public eV(PAGNativeAdLoadListener pAGNativeAdLoadListener) {
        this.Is = pAGNativeAdLoadListener;
    }

    public void onError(final int i, final String str) {
        if (this.Is != null) {
            if (str == null) {
                str = "Unknown exception.";
            }
            jT.Is((Runnable) new Runnable() {
                public void run() {
                    if (eV.this.Is != null) {
                        eV.this.Is.onError(i, str);
                    }
                }
            });
        }
    }

    /* renamed from: Is */
    public void onAdLoaded(final PAGNativeAd pAGNativeAd) {
        if (this.Is != null) {
            jT.Is((Runnable) new Runnable() {
                public void run() {
                    if (eV.this.Is != null) {
                        eV.this.Is.onAdLoaded(pAGNativeAd);
                    }
                }
            });
        }
    }
}
