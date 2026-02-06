package com.ironsource;

import com.ironsource.mediationsdk.logger.IronSourceError;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class ql implements xl {
    @NotNull
    private final nl a;

    public ql(@NotNull nl nlVar) {
        C8255OooO0o0.OooOOO0(nlVar, "strategy");
        this.a = nlVar;
    }

    public void a(@Nullable IronSourceError ironSourceError) {
        this.a.a("Received load failed on a destroyed ad");
    }

    public void c() {
        this.a.a("Pausing auto refresh on a destroyed ad");
    }

    public boolean d() {
        return true;
    }

    public void e() {
        this.a.a("Resuming auto refresh on a destroyed ad");
    }

    public void f() {
        this.a.a("Loading an ad after ad unit destroyed");
    }

    public void g() {
        this.a.a("Destroying a destroyed ad");
    }

    public long i() {
        return this.a.n();
    }

    public void c(@NotNull r1 r1Var) {
        C8255OooO0o0.OooOOO0(r1Var, "adUnitCallback");
        this.a.a("Received load success on a destroyed ad");
    }
}
