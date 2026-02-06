package com.bytedance.sdk.openadsdk.Is.Is;

import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAd;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdLoadListener;
import com.bytedance.sdk.openadsdk.utils.jT;

public class Is implements PAGBannerAdLoadListener {
    /* access modifiers changed from: private */
    public final PAGBannerAdLoadListener Is;

    public Is(PAGBannerAdLoadListener pAGBannerAdLoadListener) {
        this.Is = pAGBannerAdLoadListener;
    }

    public void onError(final int i, final String str) {
        if (this.Is != null) {
            if (str == null) {
                str = "Unknown exception.";
            }
            jT.Is((Runnable) new Runnable() {
                public void run() {
                    Is.this.Is.onError(i, str);
                }
            });
        }
    }

    /* renamed from: Is */
    public void onAdLoaded(final PAGBannerAd pAGBannerAd) {
        if (this.Is != null) {
            jT.Is((Runnable) new Runnable() {
                public void run() {
                    Is.this.Is.onAdLoaded(pAGBannerAd);
                }
            });
        }
    }
}
