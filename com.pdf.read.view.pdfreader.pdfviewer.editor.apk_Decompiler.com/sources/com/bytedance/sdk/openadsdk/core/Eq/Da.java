package com.bytedance.sdk.openadsdk.core.Eq;

import android.view.View;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdInteractionListener;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdWrapperListener;

public class Da implements PAGBannerAdWrapperListener {
    private final PAGBannerAdInteractionListener Is;

    public Da(PAGBannerAdInteractionListener pAGBannerAdInteractionListener) {
        this.Is = pAGBannerAdInteractionListener;
    }

    public void onAdClicked() {
        PAGBannerAdInteractionListener pAGBannerAdInteractionListener = this.Is;
        if (pAGBannerAdInteractionListener != null) {
            pAGBannerAdInteractionListener.onAdClicked();
        }
    }

    public void onAdDismissed() {
        PAGBannerAdInteractionListener pAGBannerAdInteractionListener = this.Is;
        if (pAGBannerAdInteractionListener != null) {
            pAGBannerAdInteractionListener.onAdDismissed();
        }
    }

    public void onAdShow(View view, int i) {
        PAGBannerAdInteractionListener pAGBannerAdInteractionListener = this.Is;
        if (pAGBannerAdInteractionListener != null) {
            pAGBannerAdInteractionListener.onAdShowed();
        }
    }

    public void onRenderFail(View view, String str, int i) {
    }

    public void onRenderSuccess(View view, float f, float f2) {
    }
}
