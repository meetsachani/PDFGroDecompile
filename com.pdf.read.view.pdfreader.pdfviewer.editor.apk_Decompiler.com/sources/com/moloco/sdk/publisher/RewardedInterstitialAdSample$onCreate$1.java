package com.moloco.sdk.publisher;

import com.moloco.sdk.publisher.AdLoad;
import com.moloco.sdk.publisher.MolocoAdError;
import kotlin.NotImplementedError;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class RewardedInterstitialAdSample$onCreate$1 extends Lambda implements Function2<RewardedInterstitialAd, MolocoAdError.AdCreateError, Unit> {
    final /* synthetic */ RewardedInterstitialAdSample this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public RewardedInterstitialAdSample$onCreate$1(RewardedInterstitialAdSample rewardedInterstitialAdSample) {
        super(2);
        this.this$0 = rewardedInterstitialAdSample;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((RewardedInterstitialAd) obj, (MolocoAdError.AdCreateError) obj2);
        return Unit.INSTANCE;
    }

    public final void invoke(@Nullable RewardedInterstitialAd rewardedInterstitialAd, @Nullable MolocoAdError.AdCreateError adCreateError) {
        if (rewardedInterstitialAd == null) {
            this.this$0.finish();
            return;
        }
        this.this$0.rewardedInterstitialAd = rewardedInterstitialAd;
        rewardedInterstitialAd.load("bid response", new AdLoad.Listener() {
            public void onAdLoadFailed(@NotNull MolocoAdError molocoAdError) {
                C8255OooO0o0.OooOOO0(molocoAdError, "molocoAdError");
                throw new NotImplementedError("An operation is not implemented: Not yet implemented");
            }

            public void onAdLoadSuccess(@NotNull MolocoAd molocoAd) {
                C8255OooO0o0.OooOOO0(molocoAd, "molocoAd");
                throw new NotImplementedError("An operation is not implemented: Not yet implemented");
            }
        });
        rewardedInterstitialAd.isLoaded();
        rewardedInterstitialAd.show(new RewardedInterstitialAdShowListener() {
            public void onAdClicked(@NotNull MolocoAd molocoAd) {
                C8255OooO0o0.OooOOO0(molocoAd, "molocoAd");
                throw new NotImplementedError("An operation is not implemented: Not yet implemented");
            }

            public void onAdHidden(@NotNull MolocoAd molocoAd) {
                C8255OooO0o0.OooOOO0(molocoAd, "molocoAd");
                throw new NotImplementedError("An operation is not implemented: Not yet implemented");
            }

            public void onAdShowFailed(@NotNull MolocoAdError molocoAdError) {
                C8255OooO0o0.OooOOO0(molocoAdError, "molocoAdError");
                throw new NotImplementedError("An operation is not implemented: Not yet implemented");
            }

            public void onAdShowSuccess(@NotNull MolocoAd molocoAd) {
                C8255OooO0o0.OooOOO0(molocoAd, "molocoAd");
                throw new NotImplementedError("An operation is not implemented: Not yet implemented");
            }

            public void onRewardedVideoCompleted(@NotNull MolocoAd molocoAd) {
                C8255OooO0o0.OooOOO0(molocoAd, "molocoAd");
                throw new NotImplementedError("An operation is not implemented: Not yet implemented");
            }

            public void onRewardedVideoStarted(@NotNull MolocoAd molocoAd) {
                C8255OooO0o0.OooOOO0(molocoAd, "molocoAd");
                throw new NotImplementedError("An operation is not implemented: Not yet implemented");
            }

            public void onUserRewarded(@NotNull MolocoAd molocoAd) {
                C8255OooO0o0.OooOOO0(molocoAd, "molocoAd");
                throw new NotImplementedError("An operation is not implemented: Not yet implemented");
            }
        });
        rewardedInterstitialAd.load("an_another_bid_response", (AdLoad.Listener) null);
    }
}
