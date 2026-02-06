package com.ironsource;

import com.ironsource.mediationsdk.model.NetworkSettings;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

public final class io extends u1 {
    @NotNull
    public static final a y = new a((C8263OyIbF7L6XB) null);
    @NotNull
    private final e1 t;
    @NotNull
    private final t1 u;
    @NotNull
    private final tn v;
    @NotNull
    private final String w = "NA";
    @NotNull
    private final String x = gm.e;

    public static final class a {
        private a() {
        }

        /* JADX WARNING: Code restructure failed: missing block: B:2:0x000a, code lost:
            r1 = r6.d();
         */
        @org.jetbrains.annotations.NotNull
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final com.ironsource.io a(@org.jetbrains.annotations.NotNull com.ironsource.e1 r5, @org.jetbrains.annotations.Nullable com.ironsource.fm r6) {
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
                com.ironsource.tn r0 = r1.e()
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
                com.ironsource.io r6 = new com.ironsource.io
                r6.<init>(r5, r3, r0)
                return r6
            L_0x006b:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "Error getting "
                r0.<init>(r1)
                com.ironsource.mediationsdk.IronSource$AD_UNIT r5 = r5.a()
                r0.append(r5)
                java.lang.String r5 = " configurations"
                r0.append(r5)
                java.lang.String r5 = r0.toString()
                r6.<init>(r5)
                throw r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ironsource.io.a.a(com.ironsource.e1, com.ironsource.fm):com.ironsource.io");
        }

        public /* synthetic */ a(C8263OyIbF7L6XB oyIbF7L6XB) {
            this();
        }
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public io(@org.jetbrains.annotations.NotNull com.ironsource.e1 r25, @org.jetbrains.annotations.NotNull com.ironsource.t1 r26, @org.jetbrains.annotations.NotNull com.ironsource.tn r27) {
        /*
            r24 = this;
            r11 = r24
            r2 = r25
            r15 = r26
            r13 = r27
            r0 = r24
            r1 = r25
            java.lang.String r3 = "adProperties"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r2, r3)
            java.lang.String r3 = "adUnitCommonData"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r15, r3)
            java.lang.String r3 = "configs"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r13, r3)
            java.lang.String r3 = r26.f()
            java.util.List r4 = r26.d()
            com.ironsource.xk r5 = r26.e()
            com.ironsource.o5 r6 = r27.d()
            int r7 = r27.b()
            long r8 = r27.c()
            r10 = 1000(0x3e8, float:1.401E-42)
            long r10 = (long) r10
            long r8 = r8 / r10
            int r8 = (int) r8
            boolean r9 = r27.a()
            int r10 = r27.f()
            com.ironsource.m2 r16 = new com.ironsource.m2
            r12 = r16
            com.ironsource.m2$a r17 = com.ironsource.m2.a.MANUAL
            com.ironsource.o5 r11 = r27.d()
            long r18 = r11.j()
            com.ironsource.o5 r11 = r27.d()
            long r20 = r11.b()
            r22 = -1
            r16.<init>(r17, r18, r20, r22)
            long r16 = r27.h()
            r11 = r13
            r13 = r16
            boolean r16 = r27.i()
            r15 = r16
            boolean r16 = r27.k()
            boolean r17 = r27.j()
            r19 = 65536(0x10000, float:9.18355E-41)
            r20 = 0
            r18 = 1
            r2 = r18
            r18 = -1
            r11 = r18
            r18 = 0
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r15, r16, r17, r18, r19, r20)
            r0.t = r1
            r1 = r26
            r0.u = r1
            r1 = r27
            r0.v = r1
            java.lang.String r1 = "NA"
            r0.w = r1
            java.lang.String r1 = "MADU_NT"
            r0.x = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.io.<init>(com.ironsource.e1, com.ironsource.t1, com.ironsource.tn):void");
    }

    @NotNull
    public final tn A() {
        return this.v;
    }

    @NotNull
    public final io a(@NotNull e1 e1Var, @NotNull t1 t1Var, @NotNull tn tnVar) {
        C8255OooO0o0.OooOOO0(e1Var, "adProperties");
        C8255OooO0o0.OooOOO0(t1Var, "adUnitCommonData");
        C8255OooO0o0.OooOOO0(tnVar, ch.p);
        return new io(e1Var, t1Var, tnVar);
    }

    @NotNull
    public e1 b() {
        return this.t;
    }

    @NotNull
    public String c() {
        return this.w;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof io)) {
            return false;
        }
        io ioVar = (io) obj;
        return C8255OooO0o0.OooO0o(this.t, ioVar.t) && C8255OooO0o0.OooO0o(this.u, ioVar.u) && C8255OooO0o0.OooO0o(this.v, ioVar.v);
    }

    public int hashCode() {
        int hashCode = this.u.hashCode();
        return this.v.hashCode() + ((hashCode + (this.t.hashCode() * 31)) * 31);
    }

    @NotNull
    public String j() {
        return this.x;
    }

    @NotNull
    public String toString() {
        return "NativeAdUnitData(adProperties=" + this.t + ", adUnitCommonData=" + this.u + ", configs=" + this.v + ')';
    }

    @NotNull
    public final e1 w() {
        return this.t;
    }

    @NotNull
    public final t1 x() {
        return this.u;
    }

    @NotNull
    public final tn y() {
        return this.v;
    }

    @NotNull
    public final t1 z() {
        return this.u;
    }

    public static /* synthetic */ io a(io ioVar, e1 e1Var, t1 t1Var, tn tnVar, int i, Object obj) {
        if ((i & 1) != 0) {
            e1Var = ioVar.t;
        }
        if ((i & 2) != 0) {
            t1Var = ioVar.u;
        }
        if ((i & 4) != 0) {
            tnVar = ioVar.v;
        }
        return ioVar.a(e1Var, t1Var, tnVar);
    }

    @NotNull
    public JSONObject b(@NotNull NetworkSettings networkSettings) {
        C8255OooO0o0.OooOOO0(networkSettings, xs.f5349b);
        JSONObject nativeAdSettings = networkSettings.getNativeAdSettings();
        C8255OooO0o0.OooOO0o(nativeAdSettings, "providerSettings.nativeAdSettings");
        return nativeAdSettings;
    }
}
