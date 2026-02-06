package com.moloco.sdk.publisher;

import com.moloco.sdk.publisher.AdLoad;
import com.moloco.sdk.publisher.MolocoAdError;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.Nullable;

public final class MolocoSamplesKt$MolocoCreateInterstitialAd$1 extends Lambda implements Function2<InterstitialAd, MolocoAdError.AdCreateError, Unit> {
    public static final MolocoSamplesKt$MolocoCreateInterstitialAd$1 INSTANCE = new MolocoSamplesKt$MolocoCreateInterstitialAd$1();

    public MolocoSamplesKt$MolocoCreateInterstitialAd$1() {
        super(2);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((InterstitialAd) obj, (MolocoAdError.AdCreateError) obj2);
        return Unit.INSTANCE;
    }

    public final void invoke(@Nullable InterstitialAd interstitialAd, @Nullable MolocoAdError.AdCreateError adCreateError) {
        if (interstitialAd != null) {
            interstitialAd.load("bid_response", (AdLoad.Listener) null);
            interstitialAd.show(null);
            interstitialAd.destroy();
        }
    }
}
