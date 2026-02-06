package com.ironsource;

import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public final class uo {
    @NotNull
    private final hu a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final String f5279b;
    @NotNull
    private final qg c;
    @NotNull
    private final String d;

    public uo(@NotNull hu huVar, @NotNull String str, @NotNull qg qgVar, @NotNull String str2) {
        C8255OooO0o0.OooOOO0(huVar, "recordType");
        C8255OooO0o0.OooOOO0(str, "advertiserBundleId");
        C8255OooO0o0.OooOOO0(qgVar, "adProvider");
        C8255OooO0o0.OooOOO0(str2, "adInstanceId");
        this.a = huVar;
        this.f5279b = str;
        this.c = qgVar;
        this.d = str2;
    }

    @NotNull
    public final e3 a(@NotNull nn<uo, e3> nnVar) {
        C8255OooO0o0.OooOOO0(nnVar, "mapper");
        return nnVar.a(this);
    }

    @NotNull
    public final qg b() {
        return this.c;
    }

    @NotNull
    public final String c() {
        return this.f5279b;
    }

    @NotNull
    public final hu d() {
        return this.a;
    }

    @NotNull
    public final String a() {
        return this.d;
    }
}
