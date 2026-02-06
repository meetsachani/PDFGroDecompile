package com.ironsource;

import com.ironsource.environment.ContextProvider;
import com.ironsource.mediationsdk.IronSourceBannerLayout;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdData;
import com.ironsource.mediationsdk.model.NetworkSettings;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

public final class m6 extends u1 {
    @NotNull
    public static final a z = new a((C8263OyIbF7L6XB) null);
    @NotNull
    private final j6 t;
    private final boolean u;
    @NotNull
    private final t1 v;
    @NotNull
    private final u6 w;
    @NotNull
    private final String x = "BN";
    @NotNull
    private final String y = gm.d;

    public static final class a {
        private a() {
        }

        /* JADX WARNING: Code restructure failed: missing block: B:2:0x000a, code lost:
            r1 = r6.d();
         */
        @org.jetbrains.annotations.NotNull
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final com.ironsource.m6 a(@org.jetbrains.annotations.NotNull com.ironsource.j6 r5, @org.jetbrains.annotations.Nullable com.ironsource.fm r6, boolean r7) {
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
                com.ironsource.u6 r0 = r1.c()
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
                com.ironsource.m6 r6 = new com.ironsource.m6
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
            throw new UnsupportedOperationException("Method not decompiled: com.ironsource.m6.a.a(com.ironsource.j6, com.ironsource.fm, boolean):com.ironsource.m6");
        }

        public /* synthetic */ a(C8263OyIbF7L6XB oyIbF7L6XB) {
            this();
        }
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public m6(@org.jetbrains.annotations.NotNull com.ironsource.j6 r25, boolean r26, @org.jetbrains.annotations.NotNull com.ironsource.t1 r27, @org.jetbrains.annotations.NotNull com.ironsource.u6 r28) {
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
            com.ironsource.o5 r7 = r28.d()
            r6 = r7
            java.lang.String r8 = "configs.bannerAuctionSettings"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r7, r8)
            int r7 = r28.a()
            long r8 = r28.b()
            r10 = 1000(0x3e8, float:1.401E-42)
            long r10 = (long) r10
            long r8 = r8 / r10
            int r8 = (int) r8
            boolean r9 = r28.c()
            int r10 = r28.f()
            com.ironsource.m2 r16 = new com.ironsource.m2
            r12 = r16
            com.ironsource.m2$a r17 = com.ironsource.m2.a.MANUAL_WITH_AUTOMATIC_RELOAD
            com.ironsource.o5 r11 = r28.d()
            long r18 = r11.j()
            com.ironsource.o5 r11 = r28.d()
            long r20 = r11.b()
            int r11 = r28.h()
            long r13 = (long) r11
            r22 = 1000(0x3e8, double:4.94E-321)
            long r22 = r22 * r13
            r16.<init>(r17, r18, r20, r22)
            long r13 = r28.e()
            r11 = r27
            boolean r16 = r28.l()
            r15 = r16
            boolean r16 = r28.n()
            boolean r17 = r28.m()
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
            java.lang.String r1 = "BN"
            r0.x = r1
            java.lang.String r1 = "MADU_BN"
            r0.y = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.m6.<init>(com.ironsource.j6, boolean, com.ironsource.t1, com.ironsource.u6):void");
    }

    @NotNull
    /* renamed from: A */
    public j6 b() {
        return this.t;
    }

    @NotNull
    public final t1 B() {
        return this.v;
    }

    @NotNull
    public final u6 C() {
        return this.w;
    }

    @NotNull
    public final m6 a(@NotNull j6 j6Var, boolean z2, @NotNull t1 t1Var, @NotNull u6 u6Var) {
        C8255OooO0o0.OooOOO0(j6Var, "adProperties");
        C8255OooO0o0.OooOOO0(t1Var, "adUnitCommonData");
        C8255OooO0o0.OooOOO0(u6Var, ch.p);
        return new m6(j6Var, z2, t1Var, u6Var);
    }

    @NotNull
    public String c() {
        return this.x;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m6)) {
            return false;
        }
        m6 m6Var = (m6) obj;
        return C8255OooO0o0.OooO0o(this.t, m6Var.t) && this.u == m6Var.u && C8255OooO0o0.OooO0o(this.v, m6Var.v) && C8255OooO0o0.OooO0o(this.w, m6Var.w);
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
        return "BannerAdUnitData(adProperties=" + this.t + ", isPublisherLoad=" + this.u + ", adUnitCommonData=" + this.v + ", configs=" + this.w + ')';
    }

    public boolean u() {
        return this.u;
    }

    @NotNull
    public final j6 w() {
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
    public final u6 z() {
        return this.w;
    }

    public static /* synthetic */ m6 a(m6 m6Var, j6 j6Var, boolean z2, t1 t1Var, u6 u6Var, int i, Object obj) {
        if ((i & 1) != 0) {
            j6Var = m6Var.t;
        }
        if ((i & 2) != 0) {
            z2 = m6Var.u;
        }
        if ((i & 4) != 0) {
            t1Var = m6Var.v;
        }
        if ((i & 8) != 0) {
            u6Var = m6Var.w;
        }
        return m6Var.a(j6Var, z2, t1Var, u6Var);
    }

    @NotNull
    public JSONObject b(@NotNull NetworkSettings networkSettings) {
        C8255OooO0o0.OooOOO0(networkSettings, xs.f5349b);
        JSONObject bannerSettings = networkSettings.getBannerSettings();
        C8255OooO0o0.OooOO0o(bannerSettings, "providerSettings.bannerSettings");
        return bannerSettings;
    }

    @NotNull
    public AdData a(@NotNull NetworkSettings networkSettings) {
        C8255OooO0o0.OooOOO0(networkSettings, xs.f5349b);
        AdData createAdDataForNetworkAdapter = AdData.createAdDataForNetworkAdapter(b(networkSettings), b().a(), r(), new IronSourceBannerLayout(ContextProvider.getInstance().getApplicationContext(), new j1().b(b().h())));
        C8255OooO0o0.OooOO0o(createAdDataForNetworkAdapter, "createAdDataForNetworkAd…ze(adProperties.adSize)))");
        return createAdDataForNetworkAdapter;
    }
}
