package com.ironsource;

import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public class su extends ox {
    @NotNull
    private final zp d;
    @NotNull
    private final jx e;
    @NotNull
    private final f0 f;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public su(@NotNull u2 u2Var, @NotNull zp zpVar, @NotNull jx jxVar, @NotNull f0 f0Var) {
        super(u2Var, zpVar);
        C8255OooO0o0.OooOOO0(u2Var, "adTools");
        C8255OooO0o0.OooOOO0(zpVar, "outcomeReporter");
        C8255OooO0o0.OooOOO0(jxVar, "waterfallInstances");
        C8255OooO0o0.OooOOO0(f0Var, "adInstanceLoadStrategy");
        this.d = zpVar;
        this.e = jxVar;
        this.f = f0Var;
    }

    public void a() {
        z a = this.f.c().a();
        if (a != null) {
            this.d.a(this.e.b(), a);
        }
    }

    public void b(@NotNull z zVar) {
        C8255OooO0o0.OooOOO0(zVar, m5.p);
    }

    public void c(@NotNull z zVar) {
        C8255OooO0o0.OooOOO0(zVar, "instanceToShow");
        this.d.a(this.e.b(), zVar);
    }

    public void a(@NotNull z zVar) {
        C8255OooO0o0.OooOOO0(zVar, m5.p);
        if (this.f.a(zVar) || (this.f.a() && (zVar = this.f.c().a()) != null)) {
            this.d.a(this.e.b(), zVar);
        }
    }
}
