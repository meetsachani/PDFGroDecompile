package com.ironsource;

import com.ironsource.mediationsdk.model.NetworkSettings;
import java.util.List;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class qj extends t0 {
    @Nullable
    private final String s;
    @Nullable
    private final List<NetworkSettings> t;
    @NotNull
    private final uj u;

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public qj(@org.jetbrains.annotations.Nullable java.lang.String r25, @org.jetbrains.annotations.Nullable java.util.List<? extends com.ironsource.mediationsdk.model.NetworkSettings> r26, @org.jetbrains.annotations.NotNull com.ironsource.uj r27) {
        /*
            r24 = this;
            r9 = r24
            r15 = r27
            r0 = r24
            r2 = r25
            r3 = r26
            java.lang.String r1 = "configs"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r15, r1)
            com.ironsource.mediationsdk.IronSource$AD_UNIT r1 = com.ironsource.mediationsdk.IronSource.AD_UNIT.INTERSTITIAL
            com.ironsource.o5 r5 = r27.g()
            r4 = r5
            java.lang.String r6 = "configs.interstitialAuctionSettings"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r5, r6)
            int r5 = r27.c()
            int r6 = r27.d()
            boolean r7 = r27.f()
            int r8 = r27.b()
            com.ironsource.m2 r16 = new com.ironsource.m2
            r10 = r16
            com.ironsource.m2$a r17 = com.ironsource.m2.a.MANUAL
            com.ironsource.o5 r11 = r27.g()
            long r18 = r11.j()
            com.ironsource.o5 r11 = r27.g()
            long r20 = r11.b()
            r22 = -1
            r16.<init>(r17, r18, r20, r22)
            com.ironsource.g2 r12 = new com.ironsource.g2
            r11 = r12
            r13 = -1
            r12.<init>(r13)
            long r12 = r27.h()
            boolean r14 = r27.k()
            boolean r16 = r27.m()
            r15 = r16
            boolean r16 = r27.l()
            r18 = 32768(0x8000, float:4.5918E-41)
            r19 = 0
            r17 = -1
            r9 = r17
            r17 = 0
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r14, r15, r16, r17, r18, r19)
            r1 = r25
            r0.s = r1
            r1 = r26
            r0.t = r1
            r1 = r27
            r0.u = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.qj.<init>(java.lang.String, java.util.List, com.ironsource.uj):void");
    }

    public static /* synthetic */ qj a(qj qjVar, String str, List<NetworkSettings> list, uj ujVar, int i, Object obj) {
        if ((i & 1) != 0) {
            str = qjVar.s;
        }
        if ((i & 2) != 0) {
            list = qjVar.t;
        }
        if ((i & 4) != 0) {
            ujVar = qjVar.u;
        }
        return qjVar.a(str, list, ujVar);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qj)) {
            return false;
        }
        qj qjVar = (qj) obj;
        return C8255OooO0o0.OooO0o(this.s, qjVar.s) && C8255OooO0o0.OooO0o(this.t, qjVar.t) && C8255OooO0o0.OooO0o(this.u, qjVar.u);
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
        return "InterstitialAdManagerData(userId=" + this.s + ", providerList=" + this.t + ", configs=" + this.u + ')';
    }

    @NotNull
    public final uj u() {
        return this.u;
    }

    @NotNull
    public final uj v() {
        return this.u;
    }

    @NotNull
    public final qj a(@Nullable String str, @Nullable List<? extends NetworkSettings> list, @NotNull uj ujVar) {
        C8255OooO0o0.OooOOO0(ujVar, ch.p);
        return new qj(str, list, ujVar);
    }
}
