package com.moloco.sdk.internal.publisher;

import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.publisher.MolocoAd;
import com.moloco.sdk.publisher.MolocoAdError;
import com.moloco.sdk.publisher.RewardedInterstitialAdShowListener;
import kotlin.jvm.functions.Function0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class OooO0OO implements RewardedInterstitialAdShowListener {
    public final /* synthetic */ Function0 o0000OO;
    public boolean o0000OO0;
    public final /* synthetic */ RewardedInterstitialAdShowListener o0000OOO;
    public final /* synthetic */ boolean o0000OOo;

    public OooO0OO(f0$b f0_b, C6884OooO0Oo oooO0Oo, boolean z) {
        this.o0000OO = f0_b;
        this.o0000OOO = oooO0Oo;
        this.o0000OOo = z;
    }

    public final void HISPj7KHQ7(MolocoAd molocoAd) {
        if (this.o0000OO0) {
            MolocoLogger.debug$default(MolocoLogger.INSTANCE, "RewardedInterstitialAdShowListenerImpl", "issuing of reward is already handled", false, 4, (Object) null);
            return;
        }
        this.o0000OO0 = true;
        if (C8255OooO0o0.OooO0o(this.o0000OO.invoke(), Boolean.FALSE)) {
            MolocoLogger.debug$default(MolocoLogger.INSTANCE, "RewardedInterstitialAdShowListenerImpl", "issuing of reward...", false, 4, (Object) null);
            onUserRewarded(molocoAd);
            return;
        }
        MolocoLogger.debug$default(MolocoLogger.INSTANCE, "RewardedInterstitialAdShowListenerImpl", "reward can't be issued: ad was forcibly closed or ad was missing", false, 4, (Object) null);
    }

    public final void onAdClicked(MolocoAd molocoAd) {
        C8255OooO0o0.OooOOO0(molocoAd, "molocoAd");
        this.o0000OOO.onAdClicked(molocoAd);
    }

    public final void onAdHidden(MolocoAd molocoAd) {
        C8255OooO0o0.OooOOO0(molocoAd, "molocoAd");
        HISPj7KHQ7(molocoAd);
        this.o0000OOO.onAdHidden(molocoAd);
    }

    public final void onAdShowFailed(MolocoAdError molocoAdError) {
        C8255OooO0o0.OooOOO0(molocoAdError, "molocoAdError");
        this.o0000OOO.onAdShowFailed(molocoAdError);
    }

    public final void onAdShowSuccess(MolocoAd molocoAd) {
        C8255OooO0o0.OooOOO0(molocoAd, "molocoAd");
        this.o0000OOO.onAdShowSuccess(molocoAd);
        if (this.o0000OOo) {
            onRewardedVideoStarted(molocoAd);
        }
    }

    public final void onRewardedVideoCompleted(MolocoAd molocoAd) {
        C8255OooO0o0.OooOOO0(molocoAd, "molocoAd");
        HISPj7KHQ7(molocoAd);
        this.o0000OOO.onRewardedVideoCompleted(molocoAd);
    }

    public final void onRewardedVideoStarted(MolocoAd molocoAd) {
        C8255OooO0o0.OooOOO0(molocoAd, "molocoAd");
        this.o0000OOO.onRewardedVideoStarted(molocoAd);
    }

    public final void onUserRewarded(MolocoAd molocoAd) {
        C8255OooO0o0.OooOOO0(molocoAd, "molocoAd");
        this.o0000OOO.onUserRewarded(molocoAd);
    }
}
