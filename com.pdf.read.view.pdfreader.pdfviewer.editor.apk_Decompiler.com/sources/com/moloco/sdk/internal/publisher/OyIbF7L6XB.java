package com.moloco.sdk.internal.publisher;

import com.moloco.sdk.acm.eventprocessing.eyd3OXAZgV;
import com.moloco.sdk.publisher.AdShowListener;
import com.moloco.sdk.publisher.InterstitialAdShowListener;
import com.moloco.sdk.publisher.MolocoAd;
import com.moloco.sdk.publisher.MolocoAdError;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class OyIbF7L6XB implements InterstitialAdShowListener, AdShowListener {
    public final /* synthetic */ eyd3OXAZgV o0000OO0;

    public OyIbF7L6XB(InterstitialAdShowListener interstitialAdShowListener) {
        this.o0000OO0 = new eyd3OXAZgV(interstitialAdShowListener, 1);
    }

    public final void onAdClicked(MolocoAd molocoAd) {
        C8255OooO0o0.OooOOO0(molocoAd, "molocoAd");
        this.o0000OO0.onAdClicked(molocoAd);
    }

    public final void onAdHidden(MolocoAd molocoAd) {
        C8255OooO0o0.OooOOO0(molocoAd, "molocoAd");
        this.o0000OO0.onAdHidden(molocoAd);
    }

    public final void onAdShowFailed(MolocoAdError molocoAdError) {
        C8255OooO0o0.OooOOO0(molocoAdError, "molocoAdError");
        this.o0000OO0.onAdShowFailed(molocoAdError);
    }

    public final void onAdShowSuccess(MolocoAd molocoAd) {
        C8255OooO0o0.OooOOO0(molocoAd, "molocoAd");
        this.o0000OO0.onAdShowSuccess(molocoAd);
    }
}
