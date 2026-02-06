package com.ironsource;

import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public final class u {
    @NotNull
    private final hu a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final String f5265b;
    @NotNull
    private final String c;
    @NotNull
    private final String d;
    @NotNull
    private final qg e;
    @NotNull
    private final String f;

    public u(@NotNull hu huVar, @NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull qg qgVar, @NotNull String str4) {
        C8255OooO0o0.OooOOO0(huVar, "recordType");
        C8255OooO0o0.OooOOO0(str, "advertiserBundleId");
        C8255OooO0o0.OooOOO0(str2, "networkInstanceId");
        C8255OooO0o0.OooOOO0(str3, "adUnitId");
        C8255OooO0o0.OooOOO0(qgVar, "adProvider");
        C8255OooO0o0.OooOOO0(str4, "adInstanceId");
        this.a = huVar;
        this.f5265b = str;
        this.c = str2;
        this.d = str3;
        this.e = qgVar;
        this.f = str4;
    }

    @NotNull
    public final d2 a(@NotNull nn<u, d2> nnVar) {
        C8255OooO0o0.OooOOO0(nnVar, "mapper");
        return nnVar.a(this);
    }

    @NotNull
    public final qg b() {
        return this.e;
    }

    @NotNull
    public final String c() {
        return this.d;
    }

    @NotNull
    public final String d() {
        return this.f5265b;
    }

    @NotNull
    public final String e() {
        return this.c;
    }

    @NotNull
    public final hu f() {
        return this.a;
    }

    @NotNull
    public final String a() {
        return this.f;
    }
}
