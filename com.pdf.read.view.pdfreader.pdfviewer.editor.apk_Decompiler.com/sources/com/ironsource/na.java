package com.ironsource;

import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public final class na extends ox {
    @NotNull
    private final zp d;
    @NotNull
    private final jx e;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public na(@NotNull u2 u2Var, @NotNull zp zpVar, @NotNull jx jxVar) {
        super(u2Var, zpVar);
        C8255OooO0o0.OooOOO0(u2Var, "adTools");
        C8255OooO0o0.OooOOO0(zpVar, "outcomeReporter");
        C8255OooO0o0.OooOOO0(jxVar, "waterfallInstances");
        this.d = zpVar;
        this.e = jxVar;
    }

    public void a() {
    }

    public void b(@NotNull z zVar) {
        C8255OooO0o0.OooOOO0(zVar, m5.p);
        this.d.a(this.e.b(), zVar);
    }

    public void c(@NotNull z zVar) {
        C8255OooO0o0.OooOOO0(zVar, "instanceToShow");
    }

    public void a(@NotNull z zVar) {
        C8255OooO0o0.OooOOO0(zVar, m5.p);
    }
}
