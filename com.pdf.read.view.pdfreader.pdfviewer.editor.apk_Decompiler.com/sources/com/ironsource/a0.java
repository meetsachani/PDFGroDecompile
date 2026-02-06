package com.ironsource;

import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdData;
import com.ironsource.mediationsdk.model.NetworkSettings;
import com.ironsource.o1;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

public final class a0 {
    @NotNull
    private final u1 a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final NetworkSettings f4605b;
    @NotNull
    private final j5 c;
    @NotNull
    private final a3 d;
    @NotNull
    private final m5 e;
    private final int f;
    @NotNull
    private final h0 g = new h0(o1.a.DidntAttemptToLoad);
    @NotNull
    private final IronSource.AD_UNIT h;
    @Nullable
    private final JSONObject i;
    @NotNull
    private final String j;
    private final int k;
    @NotNull
    private final String l;
    @Nullable
    private final m5 m;
    @NotNull
    private final String n;
    @NotNull
    private final String o;
    private final int p;
    @NotNull
    private final AdData q;

    public a0(@NotNull u1 u1Var, @NotNull NetworkSettings networkSettings, @NotNull j5 j5Var, @NotNull a3 a3Var, @NotNull m5 m5Var, int i2) {
        C8255OooO0o0.OooOOO0(u1Var, "adUnitData");
        C8255OooO0o0.OooOOO0(networkSettings, xs.f5349b);
        C8255OooO0o0.OooOOO0(j5Var, "auctionData");
        C8255OooO0o0.OooOOO0(a3Var, "adapterConfig");
        C8255OooO0o0.OooOOO0(m5Var, "auctionResponseItem");
        this.a = u1Var;
        this.f4605b = networkSettings;
        this.c = j5Var;
        this.d = a3Var;
        this.e = m5Var;
        this.f = i2;
        IronSource.AD_UNIT a2 = u1Var.b().a();
        this.h = a2;
        this.i = j5Var.h();
        this.j = j5Var.g();
        this.k = j5Var.i();
        this.l = j5Var.f();
        this.m = j5Var.j();
        String f2 = a3Var.f();
        C8255OooO0o0.OooOO0o(f2, "adapterConfig.providerName");
        this.n = f2;
        this.o = String.format("%s %s", Arrays.copyOf(new Object[]{f2, Integer.valueOf(hashCode())}, 2));
        this.p = a3Var.d();
        String k2 = m5Var.k();
        Map<String, Object> a3 = tk.a(m5Var.a());
        C8255OooO0o0.OooOO0o(a3, "jsonObjectToMap(auctionResponseItem.adData)");
        a3.put("adUnit", a2);
        HashMap hashMap = new HashMap();
        Map<String, Object> a4 = tk.a(a3Var.c());
        C8255OooO0o0.OooOO0o(a4, "jsonObjectToMap(adapterConfig.adUnitSettings)");
        hashMap.putAll(a4);
        a3.put("userId", u1Var.r());
        a3.put("adUnitId", u1Var.b().c());
        a3.put("isMultipleAdUnits", Boolean.TRUE);
        this.q = new AdData(k2, hashMap, a3);
    }

    public static /* synthetic */ a0 a(a0 a0Var, u1 u1Var, NetworkSettings networkSettings, j5 j5Var, a3 a3Var, m5 m5Var, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            u1Var = a0Var.a;
        }
        if ((i3 & 2) != 0) {
            networkSettings = a0Var.f4605b;
        }
        NetworkSettings networkSettings2 = networkSettings;
        if ((i3 & 4) != 0) {
            j5Var = a0Var.c;
        }
        j5 j5Var2 = j5Var;
        if ((i3 & 8) != 0) {
            a3Var = a0Var.d;
        }
        a3 a3Var2 = a3Var;
        if ((i3 & 16) != 0) {
            m5Var = a0Var.e;
        }
        m5 m5Var2 = m5Var;
        if ((i3 & 32) != 0) {
            i2 = a0Var.f;
        }
        return a0Var.a(u1Var, networkSettings2, j5Var2, a3Var2, m5Var2, i2);
    }

    @NotNull
    public final NetworkSettings b() {
        return this.f4605b;
    }

    @NotNull
    public final j5 c() {
        return this.c;
    }

    @NotNull
    public final a3 d() {
        return this.d;
    }

    @NotNull
    public final m5 e() {
        return this.e;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a0)) {
            return false;
        }
        a0 a0Var = (a0) obj;
        return C8255OooO0o0.OooO0o(this.a, a0Var.a) && C8255OooO0o0.OooO0o(this.f4605b, a0Var.f4605b) && C8255OooO0o0.OooO0o(this.c, a0Var.c) && C8255OooO0o0.OooO0o(this.d, a0Var.d) && C8255OooO0o0.OooO0o(this.e, a0Var.e) && this.f == a0Var.f;
    }

    public final int f() {
        return this.f;
    }

    @NotNull
    public final AdData g() {
        return this.q;
    }

    @NotNull
    public final IronSource.AD_UNIT h() {
        return this.h;
    }

    public int hashCode() {
        int hashCode = this.f4605b.hashCode();
        int hashCode2 = this.c.hashCode();
        int hashCode3 = this.d.hashCode();
        int hashCode4 = this.e.hashCode();
        return Integer.hashCode(this.f) + ((hashCode4 + ((hashCode3 + ((hashCode2 + ((hashCode + (this.a.hashCode() * 31)) * 31)) * 31)) * 31)) * 31);
    }

    @NotNull
    public final u1 i() {
        return this.a;
    }

    @NotNull
    public final a3 j() {
        return this.d;
    }

    @NotNull
    public final j5 k() {
        return this.c;
    }

    @NotNull
    public final String l() {
        return this.l;
    }

    @NotNull
    public final String m() {
        return this.j;
    }

    @NotNull
    public final m5 n() {
        return this.e;
    }

    public final int o() {
        return this.k;
    }

    @Nullable
    public final m5 p() {
        return this.m;
    }

    @Nullable
    public final JSONObject q() {
        return this.i;
    }

    @NotNull
    public final String r() {
        return this.n;
    }

    public final int s() {
        return this.p;
    }

    @NotNull
    public final h0 t() {
        return this.g;
    }

    @NotNull
    public String toString() {
        StringBuilder sb = new StringBuilder("AdInstanceData(adUnitData=");
        sb.append(this.a);
        sb.append(", providerSettings=");
        sb.append(this.f4605b);
        sb.append(", auctionData=");
        sb.append(this.c);
        sb.append(", adapterConfig=");
        sb.append(this.d);
        sb.append(", auctionResponseItem=");
        sb.append(this.e);
        sb.append(", sessionDepth=");
        return C2371HISPj7KHQ7.OooO0Oo(sb, this.f, ')');
    }

    @NotNull
    public final NetworkSettings u() {
        return this.f4605b;
    }

    public final int v() {
        return this.f;
    }

    @NotNull
    public final String w() {
        return this.o;
    }

    @NotNull
    public final a0 a(@NotNull u1 u1Var, @NotNull NetworkSettings networkSettings, @NotNull j5 j5Var, @NotNull a3 a3Var, @NotNull m5 m5Var, int i2) {
        C8255OooO0o0.OooOOO0(u1Var, "adUnitData");
        C8255OooO0o0.OooOOO0(networkSettings, xs.f5349b);
        C8255OooO0o0.OooOOO0(j5Var, "auctionData");
        C8255OooO0o0.OooOOO0(a3Var, "adapterConfig");
        C8255OooO0o0.OooOOO0(m5Var, "auctionResponseItem");
        return new a0(u1Var, networkSettings, j5Var, a3Var, m5Var, i2);
    }

    @NotNull
    public final u1 a() {
        return this.a;
    }

    public final void a(@NotNull o1.a aVar) {
        C8255OooO0o0.OooOOO0(aVar, "performance");
        this.g.b(aVar);
    }
}
