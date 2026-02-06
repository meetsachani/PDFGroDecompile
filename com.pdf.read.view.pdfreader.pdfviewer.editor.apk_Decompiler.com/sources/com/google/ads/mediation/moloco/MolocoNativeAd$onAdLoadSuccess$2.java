package com.google.ads.mediation.moloco;

import com.google.android.gms.ads.mediation.MediationNativeAdCallback;
import com.moloco.sdk.publisher.NativeAd;

public final class MolocoNativeAd$onAdLoadSuccess$2 implements NativeAd.InteractionListener {
    final /* synthetic */ MediationNativeAdCallback $showCallback;

    public MolocoNativeAd$onAdLoadSuccess$2(MediationNativeAdCallback mediationNativeAdCallback) {
        this.$showCallback = mediationNativeAdCallback;
    }

    public void onGeneralClickHandled() {
        this.$showCallback.reportAdClicked();
    }

    public void onImpressionHandled() {
    }
}
