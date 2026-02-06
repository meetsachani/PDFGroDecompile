package com.ironsource;

import com.ironsource.mediationsdk.model.NetworkSettings;
import java.util.List;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: com.ironsource.do  reason: invalid class name */
public final class Cdo extends t0 {
    @Nullable
    private final String s;
    @Nullable
    private final List<NetworkSettings> t;
    @NotNull
    private final tn u;

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public Cdo(@org.jetbrains.annotations.Nullable java.lang.String r25, @org.jetbrains.annotations.Nullable java.util.List<? extends com.ironsource.mediationsdk.model.NetworkSettings> r26, @org.jetbrains.annotations.NotNull com.ironsource.tn r27) {
        /*
            r24 = this;
            r9 = r24
            r15 = r27
            r0 = r24
            r2 = r25
            r3 = r26
            java.lang.String r1 = "configs"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r15, r1)
            com.ironsource.mediationsdk.IronSource$AD_UNIT r1 = com.ironsource.mediationsdk.IronSource.AD_UNIT.NATIVE_AD
            com.ironsource.o5 r4 = r27.d()
            int r5 = r27.b()
            long r6 = r27.c()
            r8 = 1000(0x3e8, float:1.401E-42)
            long r10 = (long) r8
            long r6 = r6 / r10
            int r6 = (int) r6
            boolean r7 = r27.a()
            int r8 = r27.f()
            com.ironsource.m2 r16 = new com.ironsource.m2
            r10 = r16
            com.ironsource.m2$a r17 = com.ironsource.m2.a.MANUAL
            com.ironsource.o5 r11 = r27.d()
            long r18 = r11.j()
            com.ironsource.o5 r11 = r27.d()
            long r20 = r11.b()
            r22 = -1
            r16.<init>(r17, r18, r20, r22)
            com.ironsource.g2 r12 = new com.ironsource.g2
            r11 = r12
            r13 = -1
            r12.<init>(r13)
            long r12 = r27.h()
            boolean r14 = r27.i()
            boolean r16 = r27.k()
            r15 = r16
            boolean r16 = r27.j()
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
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.Cdo.<init>(java.lang.String, java.util.List, com.ironsource.tn):void");
    }

    public static /* synthetic */ Cdo a(Cdo doVar, String str, List<NetworkSettings> list, tn tnVar, int i, Object obj) {
        if ((i & 1) != 0) {
            str = doVar.s;
        }
        if ((i & 2) != 0) {
            list = doVar.t;
        }
        if ((i & 4) != 0) {
            tnVar = doVar.u;
        }
        return doVar.a(str, list, tnVar);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Cdo)) {
            return false;
        }
        Cdo doVar = (Cdo) obj;
        return C8255OooO0o0.OooO0o(this.s, doVar.s) && C8255OooO0o0.OooO0o(this.t, doVar.t) && C8255OooO0o0.OooO0o(this.u, doVar.u);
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
        return "NativeAdManagerData(userId=" + this.s + ", providerList=" + this.t + ", configs=" + this.u + ')';
    }

    @NotNull
    public final tn u() {
        return this.u;
    }

    @NotNull
    public final tn v() {
        return this.u;
    }

    @NotNull
    public final Cdo a(@Nullable String str, @Nullable List<? extends NetworkSettings> list, @NotNull tn tnVar) {
        C8255OooO0o0.OooOOO0(tnVar, ch.p);
        return new Cdo(str, list, tnVar);
    }
}
