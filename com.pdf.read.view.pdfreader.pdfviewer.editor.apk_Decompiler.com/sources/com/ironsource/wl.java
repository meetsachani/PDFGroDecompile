package com.ironsource;

import com.ironsource.j7;
import com.ironsource.mediationsdk.logger.IronSourceError;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class wl implements xl {
    @NotNull
    private final nl a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final l6 f5320b;
    @NotNull
    private final l6 c;
    private final long d;

    public wl(@NotNull nl nlVar, @NotNull l6 l6Var, @NotNull l6 l6Var2, long j) {
        C8255OooO0o0.OooOOO0(nlVar, "strategy");
        C8255OooO0o0.OooOOO0(l6Var, "currentAdUnit");
        C8255OooO0o0.OooOOO0(l6Var2, "reloadingAdUnit");
        this.a = nlVar;
        this.f5320b = l6Var;
        this.c = l6Var2;
        this.d = j;
    }

    public void a(@Nullable IronSourceError ironSourceError) {
        IronSourceError ironSourceError2 = ironSourceError;
        this.a.a(ironSourceError2, this.f5320b, (j7) new j7.c(this.a.r().a() - this.d, j7.d.c.a), true, false, Long.valueOf(this.d));
    }

    public void c() {
        nl nlVar = this.a;
        nlVar.a((xl) new tl(nlVar, this.f5320b));
    }

    public boolean d() {
        return true;
    }

    public void e() {
    }

    public void f() {
        this.a.a("Loading an ad while reloading after timer finished");
    }

    public void g() {
        this.f5320b.a(true);
        this.c.a(true);
        nl nlVar = this.a;
        nlVar.a((xl) new ql(nlVar));
    }

    public long i() {
        return this.a.n();
    }

    public void c(@NotNull r1 r1Var) {
        C8255OooO0o0.OooOOO0(r1Var, "adUnitCallback");
        r1 r1Var2 = r1Var;
        this.a.a(r1Var2, this.c, this.f5320b, (j7) new j7.c(this.a.r().a() - this.d, j7.d.C0132d.a), false, Long.valueOf(this.d));
    }
}
