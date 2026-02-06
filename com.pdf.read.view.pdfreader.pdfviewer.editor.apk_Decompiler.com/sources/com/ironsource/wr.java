package com.ironsource;

import com.ironsource.mediationsdk.model.NetworkSettings;
import java.util.List;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class wr extends t0 {
    @Nullable
    private final String s;
    @Nullable
    private final List<NetworkSettings> t;
    @NotNull
    private final bs u;
    private final boolean v;

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public wr(@org.jetbrains.annotations.Nullable java.lang.String r21, @org.jetbrains.annotations.Nullable java.util.List<? extends com.ironsource.mediationsdk.model.NetworkSettings> r22, @org.jetbrains.annotations.NotNull com.ironsource.bs r23, boolean r24) {
        /*
            r20 = this;
            r15 = r20
            r14 = r23
            r0 = r20
            r2 = r21
            r3 = r22
            java.lang.String r1 = "configs"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r14, r1)
            com.ironsource.mediationsdk.IronSource$AD_UNIT r1 = com.ironsource.mediationsdk.IronSource.AD_UNIT.REWARDED_VIDEO
            com.ironsource.o5 r5 = r23.k()
            r4 = r5
            java.lang.String r6 = "configs.rewardedVideoAuctionSettings"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r5, r6)
            int r5 = r23.g()
            int r6 = r23.h()
            boolean r7 = r23.j()
            int r8 = r23.b()
            int r9 = r23.c()
            com.ironsource.m2 r10 = com.ironsource.xr.b(r23, r24)
            com.ironsource.g2 r12 = new com.ironsource.g2
            r11 = r12
            r13 = -1
            r12.<init>(r13)
            long r12 = r23.l()
            boolean r14 = r23.f()
            boolean r16 = r23.o()
            r15 = r16
            boolean r16 = r23.n()
            r18 = 32768(0x8000, float:4.5918E-41)
            r19 = 0
            r17 = 0
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r14, r15, r16, r17, r18, r19)
            r1 = r21
            r0.s = r1
            r1 = r22
            r0.t = r1
            r1 = r23
            r0.u = r1
            r1 = r24
            r0.v = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.wr.<init>(java.lang.String, java.util.List, com.ironsource.bs, boolean):void");
    }

    public static /* synthetic */ wr a(wr wrVar, String str, List<NetworkSettings> list, bs bsVar, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = wrVar.s;
        }
        if ((i & 2) != 0) {
            list = wrVar.t;
        }
        if ((i & 4) != 0) {
            bsVar = wrVar.u;
        }
        if ((i & 8) != 0) {
            z = wrVar.v;
        }
        return wrVar.a(str, list, bsVar, z);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wr)) {
            return false;
        }
        wr wrVar = (wr) obj;
        return C8255OooO0o0.OooO0o(this.s, wrVar.s) && C8255OooO0o0.OooO0o(this.t, wrVar.t) && C8255OooO0o0.OooO0o(this.u, wrVar.u) && this.v == wrVar.v;
    }

    public int hashCode() {
        String str = this.s;
        int i = 0;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<NetworkSettings> list = this.t;
        if (list != null) {
            i = list.hashCode();
        }
        int hashCode2 = (this.u.hashCode() + ((hashCode + i) * 31)) * 31;
        boolean z = this.v;
        if (z) {
            z = true;
        }
        return hashCode2 + (z ? 1 : 0);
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
        StringBuilder sb = new StringBuilder("RewardedVideoAdDataManager(userId=");
        sb.append(this.s);
        sb.append(", providerList=");
        sb.append(this.t);
        sb.append(", configs=");
        sb.append(this.u);
        sb.append(", isManual=");
        return C2371HISPj7KHQ7.OooO0oo(sb, this.v, ')');
    }

    @NotNull
    public final bs u() {
        return this.u;
    }

    public final boolean v() {
        return this.v;
    }

    @NotNull
    public final bs w() {
        return this.u;
    }

    public final boolean x() {
        return this.v;
    }

    @NotNull
    public final wr a(@Nullable String str, @Nullable List<? extends NetworkSettings> list, @NotNull bs bsVar, boolean z) {
        C8255OooO0o0.OooOOO0(bsVar, ch.p);
        return new wr(str, list, bsVar, z);
    }
}
