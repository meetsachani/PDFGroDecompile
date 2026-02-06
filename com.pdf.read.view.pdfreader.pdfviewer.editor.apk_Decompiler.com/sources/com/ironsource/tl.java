package com.ironsource;

import com.ironsource.j7;
import com.ironsource.mediationsdk.logger.IronSourceError;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class tl implements xl {
    @NotNull
    private final nl a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final l6 f5258b;

    public tl(@NotNull nl nlVar, @NotNull l6 l6Var) {
        C8255OooO0o0.OooOOO0(nlVar, "strategy");
        C8255OooO0o0.OooOOO0(l6Var, "currentAdUnit");
        this.a = nlVar;
        this.f5258b = l6Var;
    }

    public void a(@Nullable IronSourceError ironSourceError) {
        this.a.a("Received load failed while paused");
    }

    public void c() {
    }

    public boolean d() {
        return true;
    }

    public void e() {
        this.a.a(this.f5258b, new j7.a(j7.b.c.a));
    }

    public void f() {
        this.a.a("Loading a loaded ad");
    }

    public void g() {
        this.f5258b.a(true);
        nl nlVar = this.a;
        nlVar.a((xl) new ql(nlVar));
    }

    public long i() {
        return this.a.n();
    }

    public void c(@NotNull r1 r1Var) {
        C8255OooO0o0.OooOOO0(r1Var, "adUnitCallback");
        this.a.a("Received load success while paused");
    }
}
