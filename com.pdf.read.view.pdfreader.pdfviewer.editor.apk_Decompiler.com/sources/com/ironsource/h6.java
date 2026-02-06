package com.ironsource;

import com.ironsource.mediationsdk.model.NetworkSettings;
import java.util.List;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class h6 extends t0 {
    @Nullable
    private final String s;
    @Nullable
    private final List<NetworkSettings> t;
    @NotNull
    private final u6 u;

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public h6(@org.jetbrains.annotations.Nullable java.lang.String r21, @org.jetbrains.annotations.Nullable java.util.List<? extends com.ironsource.mediationsdk.model.NetworkSettings> r22, @org.jetbrains.annotations.NotNull com.ironsource.u6 r23) {
        /*
            r20 = this;
            r9 = r20
            r15 = r23
            r0 = r20
            r2 = r21
            r3 = r22
            java.lang.String r1 = "configs"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r15, r1)
            com.ironsource.mediationsdk.IronSource$AD_UNIT r1 = com.ironsource.mediationsdk.IronSource.AD_UNIT.BANNER
            com.ironsource.o5 r5 = r23.d()
            r4 = r5
            java.lang.String r6 = "configs.bannerAuctionSettings"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r5, r6)
            int r5 = r23.a()
            long r6 = r23.b()
            r8 = 1000(0x3e8, float:1.401E-42)
            long r10 = (long) r8
            long r6 = r6 / r10
            int r6 = (int) r6
            boolean r7 = r23.c()
            int r8 = r23.f()
            com.ironsource.m2 r10 = com.ironsource.i6.b(r23)
            com.ironsource.g2 r12 = new com.ironsource.g2
            r11 = r12
            long r13 = r23.j()
            r12.<init>(r13)
            long r12 = r23.e()
            boolean r14 = r23.l()
            boolean r16 = r23.n()
            r15 = r16
            boolean r16 = r23.m()
            r18 = 32768(0x8000, float:4.5918E-41)
            r19 = 0
            r17 = -1
            r9 = r17
            r17 = 0
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r14, r15, r16, r17, r18, r19)
            r1 = r21
            r0.s = r1
            r1 = r22
            r0.t = r1
            r1 = r23
            r0.u = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.h6.<init>(java.lang.String, java.util.List, com.ironsource.u6):void");
    }

    public static /* synthetic */ h6 a(h6 h6Var, String str, List<NetworkSettings> list, u6 u6Var, int i, Object obj) {
        if ((i & 1) != 0) {
            str = h6Var.s;
        }
        if ((i & 2) != 0) {
            list = h6Var.t;
        }
        if ((i & 4) != 0) {
            u6Var = h6Var.u;
        }
        return h6Var.a(str, list, u6Var);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h6)) {
            return false;
        }
        h6 h6Var = (h6) obj;
        return C8255OooO0o0.OooO0o(this.s, h6Var.s) && C8255OooO0o0.OooO0o(this.t, h6Var.t) && C8255OooO0o0.OooO0o(this.u, h6Var.u);
    }

    public int hashCode() {
        String str = this.s;
        int i = 0;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<NetworkSettings> list = this.t;
        if (list != null) {
            i = list.hashCode();
        }
        return this.u.hashCode() + ((hashCode + i) * 31);
    }

    @Nullable
    public List<NetworkSettings> j() {
        return this.t;
    }

    @Nullable
    public String o() {
        return this.s;
    }

    @Nullable
    public final String s() {
        return this.s;
    }

    @Nullable
    public final List<NetworkSettings> t() {
        return this.t;
    }

    @NotNull
    public String toString() {
        return "BannerAdManagerData(userId=" + this.s + ", providerList=" + this.t + ", configs=" + this.u + ')';
    }

    @NotNull
    public final u6 u() {
        return this.u;
    }

    @NotNull
    public final u6 v() {
        return this.u;
    }

    @NotNull
    public final h6 a(@Nullable String str, @Nullable List<? extends NetworkSettings> list, @NotNull u6 u6Var) {
        C8255OooO0o0.OooOOO0(u6Var, ch.p);
        return new h6(str, list, u6Var);
    }
}
