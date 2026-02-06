package com.ironsource;

import com.ironsource.mediationsdk.logger.IronSourceError;
import com.unity3d.ironsourceads.interstitial.InterstitialAdRequest;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public final class xb implements dn {
    @NotNull
    private final InterstitialAdRequest a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final nj f5341b;
    @NotNull
    private final o3 c;
    @NotNull
    private final IronSourceError d;

    public xb(@NotNull InterstitialAdRequest interstitialAdRequest, @NotNull nj njVar, @NotNull o3 o3Var, @NotNull IronSourceError ironSourceError) {
        C8255OooO0o0.OooOOO0(interstitialAdRequest, "adRequest");
        C8255OooO0o0.OooOOO0(njVar, "adLoadTaskListener");
        C8255OooO0o0.OooOOO0(o3Var, "analytics");
        C8255OooO0o0.OooOOO0(ironSourceError, "error");
        this.a = interstitialAdRequest;
        this.f5341b = njVar;
        this.c = o3Var;
        this.d = ironSourceError;
    }

    @NotNull
    public final IronSourceError a() {
        return this.d;
    }

    public void start() {
        tb tbVar = new tb(this.c, this.a.getAdId$mediationsdk_release(), this.a.getProviderName$mediationsdk_release());
        tbVar.a();
        tbVar.a(this.d);
        this.f5341b.onAdLoadFailed(this.d);
    }
}
