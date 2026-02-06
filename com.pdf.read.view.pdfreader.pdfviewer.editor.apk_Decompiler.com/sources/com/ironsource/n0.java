package com.ironsource;

import com.ironsource.d9;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.sdk.controller.f;
import java.util.Objects;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

public final class n0 {
    @NotNull
    public static final a f = new a((C8263OyIbF7L6XB) null);
    @NotNull
    public static final String g = "0";
    @NotNull
    public static final String h = "0";
    @NotNull
    public static final String i = "0";
    @NotNull
    public static final String j = "0";
    @NotNull
    private final zj a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private qg f5011b = qg.UnknownProvider;
    @NotNull
    private String c = "0";
    @NotNull
    private l1 d = l1.LOAD_REQUEST;
    private double e = (((double) OooOOO0.Wja3o2vx62()) / 1000.0d);

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(C8263OyIbF7L6XB oyIbF7L6XB) {
            this();
        }
    }

    public n0(@NotNull zj zjVar) {
        C8255OooO0o0.OooOOO0(zjVar, d9.h.p0);
        this.a = zjVar;
    }

    public static /* synthetic */ n0 a(n0 n0Var, zj zjVar, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            zjVar = n0Var.a;
        }
        return n0Var.a(zjVar);
    }

    @NotNull
    public final IronSource.AD_UNIT b() {
        return this.a.i() ? IronSource.AD_UNIT.BANNER : this.a.n() ? IronSource.AD_UNIT.REWARDED_VIDEO : IronSource.AD_UNIT.INTERSTITIAL;
    }

    @NotNull
    public final String c() {
        String e2 = this.a.e();
        C8255OooO0o0.OooOO0o(e2, "adInstance.id");
        return e2;
    }

    @NotNull
    public final zj d() {
        return this.a;
    }

    @NotNull
    public final qg e() {
        return this.f5011b;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n0)) {
            return false;
        }
        n0 n0Var = (n0) obj;
        return C8255OooO0o0.OooO0o(c(), n0Var.c()) && C8255OooO0o0.OooO0o(g(), n0Var.g()) && b() == n0Var.b() && C8255OooO0o0.OooO0o(i(), n0Var.i()) && this.f5011b == n0Var.f5011b && C8255OooO0o0.OooO0o(this.c, n0Var.c) && this.d == n0Var.d;
    }

    @NotNull
    public final l1 f() {
        return this.d;
    }

    @NotNull
    public final String g() {
        String c2 = this.a.c();
        return c2 == null ? "0" : c2;
    }

    @NotNull
    public final String h() {
        return this.c;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{c(), g(), b(), i(), this.f5011b, this.c, this.d, Double.valueOf(this.e)});
    }

    @NotNull
    public final String i() {
        String g2 = this.a.g();
        C8255OooO0o0.OooOO0o(g2, "adInstance.name");
        return g2;
    }

    public final double j() {
        return this.e;
    }

    @NotNull
    public String toString() {
        String jSONObject = new JSONObject().put(f.b.c, c()).put("advertiserBundleId", this.c).put("adProvider", this.f5011b.ordinal()).put("adStatus", this.d.ordinal()).put("lastStatusUpdateTimeStamp", (long) this.e).put("adUnitId", g()).put("adFormat", b().toString()).put("instanceId", i()).toString();
        C8255OooO0o0.OooOO0o(jSONObject, "JSONObject()\n        .pu…ceId)\n        .toString()");
        return jSONObject;
    }

    @NotNull
    public final n0 a(@NotNull zj zjVar) {
        C8255OooO0o0.OooOOO0(zjVar, d9.h.p0);
        return new n0(zjVar);
    }

    @NotNull
    public final zj a() {
        return this.a;
    }

    public final void a(double d2) {
        this.e = d2;
    }

    public final void a(@NotNull l1 l1Var) {
        C8255OooO0o0.OooOOO0(l1Var, "<set-?>");
        this.d = l1Var;
    }

    public final void a(@NotNull qg qgVar) {
        C8255OooO0o0.OooOOO0(qgVar, "<set-?>");
        this.f5011b = qgVar;
    }

    public final void a(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "<set-?>");
        this.c = str;
    }
}
