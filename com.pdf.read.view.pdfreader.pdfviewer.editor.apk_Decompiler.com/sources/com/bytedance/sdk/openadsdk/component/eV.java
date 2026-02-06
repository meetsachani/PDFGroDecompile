package com.bytedance.sdk.openadsdk.component;

import com.bytedance.sdk.openadsdk.Is.EM.vDE;
import com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAdInteractionListener;
import java.util.concurrent.atomic.AtomicBoolean;

public class eV implements vDE {
    private final PAGAppOpenAdInteractionListener Is;
    private final AtomicBoolean vDE = new AtomicBoolean(false);

    public eV(PAGAppOpenAdInteractionListener pAGAppOpenAdInteractionListener) {
        this.Is = pAGAppOpenAdInteractionListener;
    }

    public void Eq() {
        PAGAppOpenAdInteractionListener pAGAppOpenAdInteractionListener;
        if (!this.vDE.getAndSet(true) && (pAGAppOpenAdInteractionListener = this.Is) != null) {
            pAGAppOpenAdInteractionListener.onAdDismissed();
        }
    }

    public void Is() {
        PAGAppOpenAdInteractionListener pAGAppOpenAdInteractionListener = this.Is;
        if (pAGAppOpenAdInteractionListener != null) {
            pAGAppOpenAdInteractionListener.onAdShowed();
        }
    }

    public void onAdClicked() {
        PAGAppOpenAdInteractionListener pAGAppOpenAdInteractionListener = this.Is;
        if (pAGAppOpenAdInteractionListener != null) {
            pAGAppOpenAdInteractionListener.onAdClicked();
        }
    }

    public void vDE() {
        PAGAppOpenAdInteractionListener pAGAppOpenAdInteractionListener;
        if (!this.vDE.getAndSet(true) && (pAGAppOpenAdInteractionListener = this.Is) != null) {
            pAGAppOpenAdInteractionListener.onAdDismissed();
        }
    }
}
