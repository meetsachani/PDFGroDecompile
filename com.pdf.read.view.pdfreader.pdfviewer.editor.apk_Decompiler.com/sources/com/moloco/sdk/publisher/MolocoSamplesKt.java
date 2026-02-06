package com.moloco.sdk.publisher;

import android.content.Context;
import android.widget.FrameLayout;
import com.moloco.sdk.publisher.init.MolocoInitParams;

public final class MolocoSamplesKt {
    private static final void MolocoCreateBanner(FrameLayout frameLayout) {
        Moloco.createBanner$default("MOLOCO_ADUNIT_ID", (String) null, new MolocoSamplesKt$MolocoCreateBanner$1(frameLayout), 2, (Object) null);
    }

    private static final void MolocoCreateBannerTablet(FrameLayout frameLayout) {
        Moloco.createBannerTablet$default("MOLOCO_ADUNIT_ID", (String) null, new MolocoSamplesKt$MolocoCreateBannerTablet$1(frameLayout), 2, (Object) null);
    }

    private static final void MolocoCreateInterstitialAd() {
        Moloco.createInterstitial$default("MOLOCO_ADUNIT_ID", (String) null, MolocoSamplesKt$MolocoCreateInterstitialAd$1.INSTANCE, 2, (Object) null);
    }

    private static final void MolocoCreateMREC(FrameLayout frameLayout) {
        Moloco.createMREC$default("MOLOCO_ADUNIT_ID", (String) null, new MolocoSamplesKt$MolocoCreateMREC$1(frameLayout), 2, (Object) null);
    }

    private static final void MolocoCreateNativeAd(String str) {
        Moloco.createNativeAd$default("MOLOCO_ADUNIT_ID", (String) null, MolocoSamplesKt$MolocoCreateNativeAd$1.INSTANCE, 2, (Object) null);
    }

    private static final void MolocoCreateRewardedInterstitialAd() {
        Moloco.createRewardedInterstitial$default("MOLOCO_ADUNIT_ID", (String) null, MolocoSamplesKt$MolocoCreateRewardedInterstitialAd$1.INSTANCE, 2, (Object) null);
    }

    private static final void MolocoInitializeSample(Context context) {
        Moloco.initialize(new MolocoInitParams(context, "YOUR_APP_KEY", new MediationInfo("<YourMediationName>")), new MolocoSamplesKt$MolocoInitializeSample$1(context));
    }

    private static final void MolocoIsInitializedSample() {
        Moloco.isInitialized();
    }
}
