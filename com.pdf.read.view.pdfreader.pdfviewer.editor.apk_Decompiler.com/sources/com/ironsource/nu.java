package com.ironsource;

import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public final class nu {
    private final int a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final o8 f5030b;

    public nu(int i, @NotNull o8 o8Var) {
        C8255OooO0o0.OooOOO0(o8Var, "unit");
        this.a = i;
        this.f5030b = o8Var;
    }

    public final int a() {
        return this.a;
    }

    @NotNull
    public final o8 b() {
        return this.f5030b;
    }

    @NotNull
    public String toString() {
        return "ShowCountCappingConfig(maxImpressions=" + this.a + ", unit=" + this.f5030b + ')';
    }
}
