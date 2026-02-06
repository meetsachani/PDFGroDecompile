package com.ironsource;

import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public final class d2 {
    @NotNull
    private final hu a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final String f4682b;
    @NotNull
    private final String c;
    @NotNull
    private final qg d;
    @NotNull
    private final String e;

    public d2(@NotNull hu huVar, @NotNull String str, @NotNull String str2, @NotNull qg qgVar, @NotNull String str3) {
        C8255OooO0o0.OooOOO0(huVar, "recordType");
        C8255OooO0o0.OooOOO0(str, "advertiserBundleId");
        C8255OooO0o0.OooOOO0(str2, "networkInstanceId");
        C8255OooO0o0.OooOOO0(qgVar, "adProvider");
        C8255OooO0o0.OooOOO0(str3, "adInstanceId");
        this.a = huVar;
        this.f4682b = str;
        this.c = str2;
        this.d = qgVar;
        this.e = str3;
    }

    @NotNull
    public final uo a(@NotNull nn<d2, uo> nnVar) {
        C8255OooO0o0.OooOOO0(nnVar, "mapper");
        return nnVar.a(this);
    }

    @NotNull
    public final qg b() {
        return this.d;
    }

    @NotNull
    public final String c() {
        return this.f4682b;
    }

    @NotNull
    public final String d() {
        return this.c;
    }

    @NotNull
    public final hu e() {
        return this.a;
    }

    @NotNull
    public final String a() {
        return this.e;
    }
}
