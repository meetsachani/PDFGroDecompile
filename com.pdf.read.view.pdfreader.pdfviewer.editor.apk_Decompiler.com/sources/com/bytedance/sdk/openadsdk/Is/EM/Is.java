package com.bytedance.sdk.openadsdk.Is.EM;

import com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAd;
import com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAdLoadListener;
import com.bytedance.sdk.openadsdk.utils.jT;

public class Is implements PAGAppOpenAdLoadListener {
    /* access modifiers changed from: private */
    public final PAGAppOpenAdLoadListener Is;

    public Is(PAGAppOpenAdLoadListener pAGAppOpenAdLoadListener) {
        this.Is = pAGAppOpenAdLoadListener;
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
    public void onAdLoaded(final PAGAppOpenAd pAGAppOpenAd) {
        if (this.Is != null) {
            jT.Is((Runnable) new Runnable() {
                public void run() {
                    if (Is.this.Is != null) {
                        Is.this.Is.onAdLoaded(pAGAppOpenAd);
                    }
                }
            });
        }
    }
}
