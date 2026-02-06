package com.ironsource;

import com.ironsource.j7;
import com.ironsource.mediationsdk.logger.IronSourceError;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class sl implements xl {
    @NotNull
    private final nl a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final l6 f5222b;
    private boolean c;

    public sl(@NotNull nl nlVar, @NotNull l6 l6Var, boolean z) {
        C8255OooO0o0.OooOOO0(nlVar, "strategy");
        C8255OooO0o0.OooOOO0(l6Var, "currentAdUnit");
        this.a = nlVar;
        this.f5222b = l6Var;
        this.c = z;
    }

    public void a(@Nullable IronSourceError ironSourceError) {
        this.a.a(ironSourceError, this.f5222b, (j7) new j7.a(j7.b.a.a), false, this.c, (Long) null);
    }

    public void c() {
        this.c = true;
    }

    public boolean d() {
        return true;
    }

    public void e() {
        this.c = false;
    }

    public void f() {
        this.a.a("Loading an ad while loading");
    }

    public void g() {
        this.f5222b.a(true);
        nl nlVar = this.a;
        nlVar.a((xl) new ql(nlVar));
    }

    public long i() {
        return this.a.n();
    }

    public void c(@NotNull r1 r1Var) {
        C8255OooO0o0.OooOOO0(r1Var, "adUnitCallback");
        this.a.a(r1Var, this.f5222b, (l6) null, (j7) new j7.a(j7.b.C0131b.a), this.c, (Long) null);
    }
}
