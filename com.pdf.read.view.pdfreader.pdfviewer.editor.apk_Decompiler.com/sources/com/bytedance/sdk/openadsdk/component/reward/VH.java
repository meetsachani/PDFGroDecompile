package com.bytedance.sdk.openadsdk.component.reward;

import com.bytedance.sdk.openadsdk.Is.eV.Is;
import com.bytedance.sdk.openadsdk.api.model.PAGErrorModel;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardItem;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAdInteractionCallback;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAdInteractionListener;
import java.util.concurrent.atomic.AtomicBoolean;

public class VH implements Is {
    private final AtomicBoolean EM = new AtomicBoolean(false);
    private final AtomicBoolean Eq = new AtomicBoolean(false);
    private final PAGRewardedAdInteractionListener Is;
    private final AtomicBoolean eV = new AtomicBoolean(false);
    private final PAGRewardedAdInteractionCallback vDE;

    public VH(PAGRewardedAdInteractionListener pAGRewardedAdInteractionListener) {
        this.Is = pAGRewardedAdInteractionListener;
        this.vDE = null;
    }

    public void Is() {
        if (this.Eq.compareAndSet(false, true)) {
            PAGRewardedAdInteractionListener pAGRewardedAdInteractionListener = this.Is;
            if (pAGRewardedAdInteractionListener != null) {
                pAGRewardedAdInteractionListener.onAdShowed();
                return;
            }
            PAGRewardedAdInteractionCallback pAGRewardedAdInteractionCallback = this.vDE;
            if (pAGRewardedAdInteractionCallback != null) {
                pAGRewardedAdInteractionCallback.onAdShowed();
            }
        }
    }

    public void onAdClicked() {
        PAGRewardedAdInteractionListener pAGRewardedAdInteractionListener = this.Is;
        if (pAGRewardedAdInteractionListener != null) {
            pAGRewardedAdInteractionListener.onAdClicked();
            return;
        }
        PAGRewardedAdInteractionCallback pAGRewardedAdInteractionCallback = this.vDE;
        if (pAGRewardedAdInteractionCallback != null) {
            pAGRewardedAdInteractionCallback.onAdClicked();
        }
    }

    public void vDE() {
        if (this.EM.compareAndSet(false, true)) {
            PAGRewardedAdInteractionListener pAGRewardedAdInteractionListener = this.Is;
            if (pAGRewardedAdInteractionListener != null) {
                pAGRewardedAdInteractionListener.onAdDismissed();
                return;
            }
            PAGRewardedAdInteractionCallback pAGRewardedAdInteractionCallback = this.vDE;
            if (pAGRewardedAdInteractionCallback != null) {
                pAGRewardedAdInteractionCallback.onAdDismissed();
            }
        }
    }

    public void Is(boolean z, int i, String str, int i2, String str2) {
        if (this.eV.compareAndSet(false, true)) {
            PAGRewardedAdInteractionListener pAGRewardedAdInteractionListener = this.Is;
            if (pAGRewardedAdInteractionListener == null) {
                PAGRewardedAdInteractionCallback pAGRewardedAdInteractionCallback = this.vDE;
                if (pAGRewardedAdInteractionCallback == null) {
                    return;
                }
                if (z) {
                    pAGRewardedAdInteractionCallback.onUserEarnedReward(new PAGRewardItem(i, str));
                } else {
                    pAGRewardedAdInteractionCallback.onUserEarnedRewardFail(new PAGErrorModel(i2, str2));
                }
            } else if (z) {
                pAGRewardedAdInteractionListener.onUserEarnedReward(new PAGRewardItem(i, str));
            } else {
                pAGRewardedAdInteractionListener.onUserEarnedRewardFail(i2, str2);
            }
        }
    }

    public VH(PAGRewardedAdInteractionCallback pAGRewardedAdInteractionCallback) {
        this.vDE = pAGRewardedAdInteractionCallback;
        this.Is = null;
    }
}
