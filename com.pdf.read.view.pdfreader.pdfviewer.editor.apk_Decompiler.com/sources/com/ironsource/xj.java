package com.ironsource;

import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public final class xj implements cj {
    @NotNull
    private final a3 a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final uj f5347b;

    public xj(@NotNull a3 a3Var, @NotNull uj ujVar) {
        C8255OooO0o0.OooOOO0(a3Var, "adapterConfig");
        C8255OooO0o0.OooOOO0(ujVar, "adFormatConfigurations");
        this.a = a3Var;
        this.f5347b = ujVar;
    }

    public boolean a() {
        return !this.a.j();
    }

    @NotNull
    public String b() {
        String a2 = this.a.a();
        C8255OooO0o0.OooOO0o(a2, "adapterConfig.adSourceNameForEvents");
        return a2;
    }

    @NotNull
    public ej c() {
        return ej.f4733b.a(this.a.d());
    }

    public boolean d() {
        return true;
    }

    public long e() {
        return this.f5347b.e();
    }

    @NotNull
    public String f() {
        String f = this.a.f();
        C8255OooO0o0.OooOO0o(f, "adapterConfig.providerName");
        return f;
    }
}
