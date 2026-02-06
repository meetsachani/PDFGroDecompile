package com.moloco.sdk.internal.publisher;

import com.moloco.sdk.acm.eventprocessing.eyd3OXAZgV;
import com.moloco.sdk.internal.C6860OooO0oo;
import com.moloco.sdk.internal.OooOOO;
import com.moloco.sdk.internal.ortb.model.C6877OooOo0o;
import com.moloco.sdk.publisher.AdShowListener;
import com.moloco.sdk.publisher.MolocoAd;
import com.moloco.sdk.publisher.MolocoAdError;
import com.moloco.sdk.publisher.RewardedInterstitialAdShowListener;
import kotlin.jvm.functions.Function0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: com.moloco.sdk.internal.publisher.OooO0Oo  reason: case insensitive filesystem */
public final class C6884OooO0Oo implements RewardedInterstitialAdShowListener, AdShowListener {
    public final Function0 o0000OO;
    public final RewardedInterstitialAdShowListener o0000OO0;
    public final OooOOO o0000OOO;
    public final /* synthetic */ eyd3OXAZgV o0000OOo;

    public C6884OooO0Oo(RewardedInterstitialAdShowListener rewardedInterstitialAdShowListener, f0$c f0_c, OooOOO oooOOO) {
        C8255OooO0o0.OooOOO0(oooOOO, "sdkEventUrlTracker");
        this.o0000OO0 = rewardedInterstitialAdShowListener;
        this.o0000OO = f0_c;
        this.o0000OOO = oooOOO;
        this.o0000OOo = new eyd3OXAZgV(rewardedInterstitialAdShowListener, 1);
    }

    public final void onAdClicked(MolocoAd molocoAd) {
        C8255OooO0o0.OooOOO0(molocoAd, "molocoAd");
        this.o0000OOo.onAdClicked(molocoAd);
    }

    public final void onAdHidden(MolocoAd molocoAd) {
        C8255OooO0o0.OooOOO0(molocoAd, "molocoAd");
        this.o0000OOo.onAdHidden(molocoAd);
    }

    public final void onAdShowFailed(MolocoAdError molocoAdError) {
        C8255OooO0o0.OooOOO0(molocoAdError, "molocoAdError");
        RewardedInterstitialAdShowListener rewardedInterstitialAdShowListener = this.o0000OO0;
        if (rewardedInterstitialAdShowListener != null) {
            rewardedInterstitialAdShowListener.onAdShowFailed(molocoAdError);
        }
    }

    public final void onAdShowSuccess(MolocoAd molocoAd) {
        C8255OooO0o0.OooOOO0(molocoAd, "molocoAd");
        this.o0000OOo.onAdShowSuccess(molocoAd);
    }

    public final void onRewardedVideoCompleted(MolocoAd molocoAd) {
        String str;
        C8255OooO0o0.OooOOO0(molocoAd, "molocoAd");
        C6877OooOo0o oooOo0o = (C6877OooOo0o) this.o0000OO.invoke();
        if (!(oooOo0o == null || (str = oooOo0o.OooO00o) == null)) {
            this.o0000OOO.HISPj7KHQ7(str, System.currentTimeMillis(), (C6860OooO0oo) null);
        }
        RewardedInterstitialAdShowListener rewardedInterstitialAdShowListener = this.o0000OO0;
        if (rewardedInterstitialAdShowListener != null) {
            rewardedInterstitialAdShowListener.onRewardedVideoCompleted(molocoAd);
        }
    }

    public final void onRewardedVideoStarted(MolocoAd molocoAd) {
        String str;
        C8255OooO0o0.OooOOO0(molocoAd, "molocoAd");
        C6877OooOo0o oooOo0o = (C6877OooOo0o) this.o0000OO.invoke();
        if (!(oooOo0o == null || (str = oooOo0o.OyIbF7L6XB) == null)) {
            this.o0000OOO.HISPj7KHQ7(str, System.currentTimeMillis(), (C6860OooO0oo) null);
        }
        RewardedInterstitialAdShowListener rewardedInterstitialAdShowListener = this.o0000OO0;
        if (rewardedInterstitialAdShowListener != null) {
            rewardedInterstitialAdShowListener.onRewardedVideoStarted(molocoAd);
        }
    }

    public final void onUserRewarded(MolocoAd molocoAd) {
        String str;
        C8255OooO0o0.OooOOO0(molocoAd, "molocoAd");
        C6877OooOo0o oooOo0o = (C6877OooOo0o) this.o0000OO.invoke();
        if (!(oooOo0o == null || (str = oooOo0o.SJowARcXwM) == null)) {
            this.o0000OOO.HISPj7KHQ7(str, System.currentTimeMillis(), (C6860OooO0oo) null);
        }
        RewardedInterstitialAdShowListener rewardedInterstitialAdShowListener = this.o0000OO0;
        if (rewardedInterstitialAdShowListener != null) {
            rewardedInterstitialAdShowListener.onUserRewarded(molocoAd);
        }
    }
}
