package com.ironsource;

import android.app.Activity;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.qd;
import com.ironsource.vd;
import com.unity3d.mediation.LevelPlayAdInfo;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class je implements vd, qd.b, qd.a {
    @NotNull
    private final m1 a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final vd.a f4857b;
    @NotNull
    private final rd c;
    @NotNull
    private final td d;
    @NotNull
    private final ud e;
    @Nullable
    private qd f;

    public je(@NotNull m1 m1Var, @NotNull vd.a aVar, @NotNull rd rdVar, @NotNull td tdVar, @NotNull ud udVar) {
        C8255OooO0o0.OooOOO0(m1Var, "adTools");
        C8255OooO0o0.OooOOO0(aVar, "config");
        C8255OooO0o0.OooOOO0(rdVar, "fullscreenAdUnitFactory");
        C8255OooO0o0.OooOOO0(tdVar, "fullscreenAdUnitListener");
        C8255OooO0o0.OooOOO0(udVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.a = m1Var;
        this.f4857b = aVar;
        this.c = rdVar;
        this.d = tdVar;
        this.e = udVar;
    }

    @NotNull
    public final m1 a() {
        return this.a;
    }

    @NotNull
    public final vd.a b() {
        return this.f4857b;
    }

    public void loadAd() {
        qd a2 = this.c.a(true, this.d);
        a2.a((qd.b) this);
        this.f = a2;
    }

    public void a(@NotNull Activity activity) {
        C8255OooO0o0.OooOOO0(activity, "activity");
        qd qdVar = this.f;
        if (qdVar != null) {
            qdVar.a(activity, (qd.a) this);
        }
    }

    public void b(@NotNull qd qdVar) {
        C8255OooO0o0.OooOOO0(qdVar, "adUnit");
        this.e.b();
    }

    public void a(@NotNull qd qdVar) {
        C8255OooO0o0.OooOOO0(qdVar, "adUnit");
        this.f = null;
        this.e.a();
    }

    public void b(@NotNull qd qdVar, @Nullable IronSourceError ironSourceError) {
        C8255OooO0o0.OooOOO0(qdVar, "adUnit");
        this.e.a(ironSourceError);
    }

    public void a(@NotNull qd qdVar, @Nullable IronSourceError ironSourceError) {
        C8255OooO0o0.OooOOO0(qdVar, "adUnit");
        this.e.b(ironSourceError);
    }

    public void b(@NotNull qd qdVar, @NotNull LevelPlayAdInfo levelPlayAdInfo) {
        C8255OooO0o0.OooOOO0(qdVar, "adUnit");
        C8255OooO0o0.OooOOO0(levelPlayAdInfo, "adInfo");
        this.e.a(levelPlayAdInfo);
    }

    public void a(@NotNull qd qdVar, @NotNull LevelPlayAdInfo levelPlayAdInfo) {
        C8255OooO0o0.OooOOO0(qdVar, "adUnit");
        C8255OooO0o0.OooOOO0(levelPlayAdInfo, "adInfo");
        this.e.onAdInfoChanged(levelPlayAdInfo);
    }
}
