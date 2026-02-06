package com.bytedance.sdk.openadsdk.Is.vDE;

import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdInteractionListener;
import com.bytedance.sdk.openadsdk.utils.jT;

public class bTR implements rJU {
    /* access modifiers changed from: private */
    public final PAGNativeAdInteractionListener Is;

    public bTR(PAGNativeAdInteractionListener pAGNativeAdInteractionListener) {
        this.Is = pAGNativeAdInteractionListener;
    }

    public void onAdClicked() {
        jT.Is((Runnable) new Runnable() {
            public void run() {
                if (bTR.this.Is != null) {
                    bTR.this.Is.onAdClicked();
                }
            }
        });
    }

    public boolean vDE() {
        return this.Is != null;
    }

    public void Is(PAGNativeAd pAGNativeAd) {
        jT.Is((Runnable) new Runnable() {
            public void run() {
                if (bTR.this.Is != null) {
                    bTR.this.Is.onAdShowed();
                }
            }
        });
    }

    public void Is() {
        jT.Is((Runnable) new Runnable() {
            public void run() {
                if (bTR.this.Is != null) {
                    bTR.this.Is.onAdDismissed();
                }
            }
        });
    }
}
