package com.bytedance.sdk.openadsdk.component.Eq;

import com.bytedance.sdk.openadsdk.Is.Eq.vDE;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAdInteractionListener;
import java.util.concurrent.atomic.AtomicBoolean;

public class Is implements vDE {
    private final AtomicBoolean Eq = new AtomicBoolean(false);
    private final PAGInterstitialAdInteractionListener Is;
    private final AtomicBoolean vDE = new AtomicBoolean(false);

    public Is(PAGInterstitialAdInteractionListener pAGInterstitialAdInteractionListener) {
        this.Is = pAGInterstitialAdInteractionListener;
    }

    public void Is() {
        PAGInterstitialAdInteractionListener pAGInterstitialAdInteractionListener;
        if (this.vDE.compareAndSet(false, true) && (pAGInterstitialAdInteractionListener = this.Is) != null) {
            pAGInterstitialAdInteractionListener.onAdShowed();
        }
    }

    public void onAdClicked() {
        PAGInterstitialAdInteractionListener pAGInterstitialAdInteractionListener = this.Is;
        if (pAGInterstitialAdInteractionListener != null) {
            pAGInterstitialAdInteractionListener.onAdClicked();
        }
    }

    public void vDE() {
        PAGInterstitialAdInteractionListener pAGInterstitialAdInteractionListener;
        if (this.Eq.compareAndSet(false, true) && (pAGInterstitialAdInteractionListener = this.Is) != null) {
            pAGInterstitialAdInteractionListener.onAdDismissed();
        }
    }
}
