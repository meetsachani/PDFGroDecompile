package com.ironsource;

import com.ironsource.d9;
import com.ironsource.ii;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.PsExtractor;
import com.unity3d.ironsourceads.interstitial.InterstitialAd;
import java.util.concurrent.Executor;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;

public final class hj implements b1<InterstitialAd> {
    @NotNull
    private final o3 a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final Executor f4816b;

    public hj(@NotNull o3 o3Var, @NotNull Executor executor) {
        C8255OooO0o0.OooOOO0(o3Var, "analytics");
        C8255OooO0o0.OooOOO0(executor, "callbackExecutor");
        this.a = o3Var;
        this.f4816b = executor;
    }

    @NotNull
    /* renamed from: b */
    public InterstitialAd a(@NotNull zj zjVar, @NotNull v4 v4Var) {
        C8255OooO0o0.OooOOO0(zjVar, d9.h.p0);
        C8255OooO0o0.OooOOO0(v4Var, "auctionDataReporter");
        return new InterstitialAd(new jj(zjVar, new a1(new ep()), v4Var, this.a, (oo) null, (zv) null, (ii) null, (ii.a) null, ij.a, PsExtractor.VIDEO_STREAM_MASK, (C8263OyIbF7L6XB) null));
    }
}
