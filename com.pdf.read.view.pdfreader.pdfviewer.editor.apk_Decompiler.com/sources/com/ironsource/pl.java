package com.ironsource;

import com.ironsource.mediationsdk.logger.IronSourceError;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class pl implements xl {
    @NotNull
    private final nl a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f5066b;

    public pl(@NotNull nl nlVar, boolean z) {
        C8255OooO0o0.OooOOO0(nlVar, "strategy");
        this.a = nlVar;
        this.f5066b = z;
    }

    public void a(@Nullable IronSourceError ironSourceError) {
        this.a.a("Received load failed before load");
    }

    public void c() {
        this.f5066b = true;
    }

    public boolean d() {
        return true;
    }

    public void e() {
        this.f5066b = false;
    }

    public void f() {
        l6 a2 = this.a.l().a(true);
        a2.a(this.a.h());
        this.a.a((xl) new sl(this.a, a2, this.f5066b));
    }

    public void g() {
        nl nlVar = this.a;
        nlVar.a((xl) new ql(nlVar));
    }

    public long i() {
        return this.a.n();
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ pl(nl nlVar, boolean z, int i, C8263OyIbF7L6XB oyIbF7L6XB) {
        this(nlVar, (i & 2) != 0 ? false : z);
    }

    public void c(@NotNull r1 r1Var) {
        C8255OooO0o0.OooOOO0(r1Var, "adUnitCallback");
        this.a.a("Received load success before load");
    }
}
