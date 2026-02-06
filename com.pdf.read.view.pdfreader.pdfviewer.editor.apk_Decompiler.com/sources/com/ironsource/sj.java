package com.ironsource;

import com.ironsource.mediationsdk.model.NetworkSettings;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

public final class sj extends u1 {
    @NotNull
    public static final a z = new a((C8263OyIbF7L6XB) null);
    @NotNull
    private final e1 t;
    private final boolean u;
    @NotNull
    private final t1 v;
    @NotNull
    private final uj w;
    @NotNull
    private final String x = IronSourceConstants.INTERSTITIAL_EVENT_TYPE;
    @NotNull
    private final String y = gm.c;

    public static final class a {
        private a() {
        }

        /* JADX WARNING: Code restructure failed: missing block: B:2:0x000a, code lost:
            r1 = r6.d();
         */
        @org.jetbrains.annotations.NotNull
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final com.ironsource.sj a(@org.jetbrains.annotations.NotNull com.ironsource.e1 r5, @org.jetbrains.annotations.Nullable com.ironsource.fm r6, boolean r7) {
            /*
                r4 = this;
                java.lang.String r0 = "adProperties"
                oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r5, r0)
                com.ironsource.u1$a r0 = com.ironsource.u1.r
                r0 = 0
                if (r6 == 0) goto L_0x0015
                com.ironsource.qt r1 = r6.d()
                if (r1 == 0) goto L_0x0015
                com.ironsource.u8 r1 = r1.c()
                goto L_0x0016
            L_0x0015:
                r1 = r0
            L_0x0016:
                if (r1 == 0) goto L_0x001c
                com.ironsource.uj r0 = r1.d()
            L_0x001c:
                if (r0 == 0) goto L_0x006b
                if (r6 == 0) goto L_0x002e
                com.unity3d.mediation.LevelPlay$AdFormat r1 = r5.e()
                java.lang.String r2 = r5.c()
                java.util.List r6 = r6.d(r1, r2)
                if (r6 != 0) goto L_0x0030
            L_0x002e:
                kotlin.collections.EmptyList r6 = kotlin.collections.EmptyList.INSTANCE
            L_0x0030:
                java.lang.String r1 = com.ironsource.mediationsdk.utils.IronSourceUtils.getUserIdForNetworks()
                java.util.ArrayList r2 = new java.util.ArrayList
                r3 = 10
                int r3 = oOOO0O0O.oO0oO0.C8181OooOO0o.o0ooOO0(r6, r3)
                r2.<init>(r3)
                java.util.Iterator r6 = r6.iterator()
            L_0x0043:
                boolean r3 = r6.hasNext()
                if (r3 == 0) goto L_0x0057
                java.lang.Object r3 = r6.next()
                com.ironsource.bp r3 = (com.ironsource.bp) r3
                com.ironsource.mediationsdk.model.NetworkSettings r3 = r3.f()
                r2.add(r3)
                goto L_0x0043
            L_0x0057:
                com.ironsource.xk r6 = com.ironsource.xk.b()
                java.lang.String r3 = "getInstance()"
                oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r6, r3)
                com.ironsource.t1 r3 = new com.ironsource.t1
                r3.<init>(r1, r2, r6)
                com.ironsource.sj r6 = new com.ironsource.sj
                r6.<init>(r5, r7, r3, r0)
                return r6
            L_0x006b:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.StringBuilder r7 = new java.lang.StringBuilder
                java.lang.String r0 = "Error getting "
                r7.<init>(r0)
                com.ironsource.mediationsdk.IronSource$AD_UNIT r5 = r5.a()
                r7.append(r5)
                java.lang.String r5 = " configurations"
                r7.append(r5)
                java.lang.String r5 = r7.toString()
                r6.<init>(r5)
                throw r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ironsource.sj.a.a(com.ironsource.e1, com.ironsource.fm, boolean):com.ironsource.sj");
        }

        public /* synthetic */ a(C8263OyIbF7L6XB oyIbF7L6XB) {
            this();
        }
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public sj(@org.jetbrains.annotations.NotNull com.ironsource.e1 r25, boolean r26, @org.jetbrains.annotations.NotNull com.ironsource.t1 r27, @org.jetbrains.annotations.NotNull com.ironsource.uj r28) {
        /*
            r24 = this;
            r11 = r24
            r15 = r25
            r13 = r27
            r14 = r28
            r0 = r24
            r1 = r25
            r2 = r26
            java.lang.String r3 = "adProperties"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r15, r3)
            java.lang.String r3 = "adUnitCommonData"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r13, r3)
            java.lang.String r3 = "configs"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r14, r3)
            java.lang.String r3 = r27.f()
            java.util.List r4 = r27.d()
            com.ironsource.xk r5 = r27.e()
            com.ironsource.o5 r7 = r28.g()
            r6 = r7
            java.lang.String r8 = "configs.interstitialAuctionSettings"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r7, r8)
            int r7 = r28.c()
            int r8 = r28.d()
            boolean r9 = r28.f()
            int r10 = r28.b()
            com.ironsource.m2 r16 = new com.ironsource.m2
            r12 = r16
            com.ironsource.m2$a r17 = com.ironsource.m2.a.MANUAL
            com.ironsource.o5 r18 = r28.g()
            long r18 = r18.j()
            com.ironsource.o5 r20 = r28.g()
            long r20 = r20.b()
            r22 = -1
            r16.<init>(r17, r18, r20, r22)
            long r16 = r28.h()
            r13 = r16
            boolean r16 = r28.k()
            r15 = r16
            boolean r16 = r28.m()
            boolean r17 = r28.l()
            r19 = 65536(0x10000, float:9.18355E-41)
            r20 = 0
            r18 = -1
            r11 = r18
            r18 = 0
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r15, r16, r17, r18, r19, r20)
            r0.t = r1
            r1 = r26
            r0.u = r1
            r1 = r27
            r0.v = r1
            r1 = r28
            r0.w = r1
            java.lang.String r1 = "IS"
            r0.x = r1
            java.lang.String r1 = "MADU_IS"
            r0.y = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.sj.<init>(com.ironsource.e1, boolean, com.ironsource.t1, com.ironsource.uj):void");
    }

    @NotNull
    public final t1 A() {
        return this.v;
    }

    @NotNull
    public final uj B() {
        return this.w;
    }

    @NotNull
    public final sj a(@NotNull e1 e1Var, boolean z2, @NotNull t1 t1Var, @NotNull uj ujVar) {
        C8255OooO0o0.OooOOO0(e1Var, "adProperties");
        C8255OooO0o0.OooOOO0(t1Var, "adUnitCommonData");
        C8255OooO0o0.OooOOO0(ujVar, ch.p);
        return new sj(e1Var, z2, t1Var, ujVar);
    }

    @NotNull
    public e1 b() {
        return this.t;
    }

    @NotNull
    public String c() {
        return this.x;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sj)) {
            return false;
        }
        sj sjVar = (sj) obj;
        return C8255OooO0o0.OooO0o(this.t, sjVar.t) && this.u == sjVar.u && C8255OooO0o0.OooO0o(this.v, sjVar.v) && C8255OooO0o0.OooO0o(this.w, sjVar.w);
    }

    public int hashCode() {
        int hashCode = this.t.hashCode() * 31;
        boolean z2 = this.u;
        if (z2) {
            z2 = true;
        }
        int hashCode2 = this.v.hashCode();
        return this.w.hashCode() + ((hashCode2 + ((hashCode + (z2 ? 1 : 0)) * 31)) * 31);
    }

    @NotNull
    public String j() {
        return this.y;
    }

    @NotNull
    public String toString() {
        return "InterstitialAdUnitData(adProperties=" + this.t + ", isPublisherLoad=" + this.u + ", adUnitCommonData=" + this.v + ", configs=" + this.w + ')';
    }

    public boolean u() {
        return this.u;
    }

    @NotNull
    public final e1 w() {
        return this.t;
    }

    public final boolean x() {
        return this.u;
    }

    @NotNull
    public final t1 y() {
        return this.v;
    }

    @NotNull
    public final uj z() {
        return this.w;
    }

    public static /* synthetic */ sj a(sj sjVar, e1 e1Var, boolean z2, t1 t1Var, uj ujVar, int i, Object obj) {
        if ((i & 1) != 0) {
            e1Var = sjVar.t;
        }
        if ((i & 2) != 0) {
            z2 = sjVar.u;
        }
        if ((i & 4) != 0) {
            t1Var = sjVar.v;
        }
        if ((i & 8) != 0) {
            ujVar = sjVar.w;
        }
        return sjVar.a(e1Var, z2, t1Var, ujVar);
    }

    @NotNull
    public JSONObject b(@NotNull NetworkSettings networkSettings) {
        C8255OooO0o0.OooOOO0(networkSettings, xs.f5349b);
        JSONObject interstitialSettings = networkSettings.getInterstitialSettings();
        C8255OooO0o0.OooOO0o(interstitialSettings, "providerSettings.interstitialSettings");
        return interstitialSettings;
    }
}
