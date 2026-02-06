package com.ironsource;

import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.unity3d.ironsourceads.interstitial.InterstitialAd;
import com.unity3d.ironsourceads.interstitial.InterstitialAdLoaderListener;
import oOOO0O0O.o0oo0OoO.C6585OooO0o0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public final class nj implements s0<InterstitialAd> {
    @NotNull
    private final zv a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final InterstitialAdLoaderListener f5024b;

    public nj(@NotNull zv zvVar, @NotNull InterstitialAdLoaderListener interstitialAdLoaderListener) {
        C8255OooO0o0.OooOOO0(zvVar, "threadManager");
        C8255OooO0o0.OooOOO0(interstitialAdLoaderListener, "publisherListener");
        this.a = zvVar;
        this.f5024b = interstitialAdLoaderListener;
    }

    /* access modifiers changed from: private */
    public static final void a(IronSourceError ironSourceError, nj njVar) {
        C8255OooO0o0.OooOOO0(ironSourceError, "$error");
        C8255OooO0o0.OooOOO0(njVar, "this$0");
        IronLog ironLog = IronLog.CALLBACK;
        ironLog.info("InterstitialAdLoaderListener.onInterstitialAdLoadFailed error: " + ironSourceError);
        njVar.f5024b.onInterstitialAdLoadFailed(ironSourceError);
    }

    public void onAdLoadFailed(@NotNull IronSourceError ironSourceError) {
        C8255OooO0o0.OooOOO0(ironSourceError, "error");
        this.a.a(new C6585OooO0o0(ironSourceError, this));
    }

    public void a(@NotNull InterstitialAd interstitialAd) {
        C8255OooO0o0.OooOOO0(interstitialAd, "adObject");
        this.a.a(new C6585OooO0o0(9, interstitialAd, this));
    }

    /* access modifiers changed from: private */
    public static final void a(InterstitialAd interstitialAd, nj njVar) {
        C8255OooO0o0.OooOOO0(interstitialAd, "$adObject");
        C8255OooO0o0.OooOOO0(njVar, "this$0");
        IronLog ironLog = IronLog.CALLBACK;
        ironLog.info("InterstitialAdLoaderListener.onInterstitialAdLoaded adInfo: " + interstitialAd.getAdInfo());
        njVar.f5024b.onInterstitialAdLoaded(interstitialAd);
    }
}
