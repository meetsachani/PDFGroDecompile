package com.ironsource;

import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public final class z6 implements cj {
    @NotNull
    private final a3 a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final u6 f5373b;

    public z6(@NotNull a3 a3Var, @NotNull u6 u6Var) {
        C8255OooO0o0.OooOOO0(a3Var, "adapterConfig");
        C8255OooO0o0.OooOOO0(u6Var, "adFormatConfigurations");
        this.a = a3Var;
        this.f5373b = u6Var;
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
        return this.f5373b.b();
    }

    @NotNull
    public String f() {
        String f = this.a.f();
        C8255OooO0o0.OooOO0o(f, "adapterConfig.providerName");
        return f;
    }
}
