package com.inmobi.media;

/* renamed from: com.inmobi.media.m7  reason: case insensitive filesystem */
public final class C5917m7 extends E1 {
    public final /* synthetic */ C6018t7 d;
    public final /* synthetic */ C6018t7 e;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C5917m7(C6018t7 t7Var, C6018t7 t7Var2) {
        super(t7Var);
        this.d = t7Var;
        this.e = t7Var2;
    }

    /* JADX WARNING: type inference failed for: r25v1 */
    /* JADX WARNING: type inference failed for: r11v8, types: [com.inmobi.media.t7] */
    /* JADX WARNING: type inference failed for: r11v9, types: [com.inmobi.media.A8] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void a() {
        /*
            r26 = this;
            r0 = r26
            com.inmobi.media.t7 r1 = r0.d
            com.inmobi.media.t7 r2 = r1.C
            r3 = 1
            if (r2 != 0) goto L_0x00c3
            com.inmobi.media.f5 r2 = r1.j
            if (r2 == 0) goto L_0x001b
            java.lang.String r4 = r1.m
            java.lang.String r5 = "TAG"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r4, r5)
            com.inmobi.media.g5 r2 = (com.inmobi.media.C5825g5) r2
            java.lang.String r5 = "prepareFullscreenContainer"
            r2.c(r4, r5)
        L_0x001b:
            com.inmobi.media.P7 r2 = r1.f4569b
            org.json.JSONArray r4 = r2.f
            if (r4 == 0) goto L_0x00c3
            boolean r4 = com.inmobi.media.C6083y2.a((org.json.JSONArray) r4)
            if (r4 == 0) goto L_0x0029
            goto L_0x00c3
        L_0x0029:
            org.json.JSONObject r8 = r2.e()
            if (r8 != 0) goto L_0x0031
            goto L_0x00c3
        L_0x0031:
            byte r7 = r1.a
            if (r7 != 0) goto L_0x0037
            r10 = r3
            goto L_0x0039
        L_0x0037:
            r4 = 0
            r10 = r4
        L_0x0039:
            com.inmobi.media.P7 r14 = new com.inmobi.media.P7
            com.inmobi.commons.core.configs.AdConfig r11 = r1.s
            com.inmobi.media.f5 r12 = r1.j
            r6 = r14
            r9 = r2
            r6.<init>((int) r7, (org.json.JSONObject) r8, (com.inmobi.media.P7) r9, (boolean) r10, (com.inmobi.commons.core.configs.AdConfig) r11, (com.inmobi.media.C5810f5) r12)
            boolean r2 = r2.q
            r14.q = r2
            java.lang.ref.WeakReference r2 = r1.x
            java.lang.Object r2 = r2.get()
            r12 = r2
            android.content.Context r12 = (android.content.Context) r12
            boolean r2 = r14.f()
            if (r2 == 0) goto L_0x00c3
            if (r12 == 0) goto L_0x00c3
            java.lang.String r15 = r1.getImpressionId()
            java.util.Set r2 = r1.d
            com.inmobi.commons.core.configs.AdConfig r4 = r1.s
            long r5 = r1.e
            boolean r7 = r1.f
            java.lang.String r8 = r1.getCreativeId()
            com.inmobi.media.u6 r9 = r1.i
            com.inmobi.media.f5 r10 = r1.j
            java.lang.String r11 = "adImpressionId"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r15, r11)
            java.lang.String r11 = "adConfig"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r4, r11)
            java.lang.String r11 = "creativeId"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r8, r11)
            java.util.ArrayList r11 = r14.c()
            java.lang.String r13 = "VIDEO"
            boolean r11 = r11.contains(r13)
            r13 = 0
            r22 = 0
            if (r11 == 0) goto L_0x00a3
            com.inmobi.media.A8 r25 = new com.inmobi.media.A8
            r11 = r25
            r16 = r2
            r17 = r4
            r18 = r5
            r20 = r7
            r21 = r8
            r23 = r9
            r24 = r10
            r11.<init>(r12, r13, r14, r15, r16, r17, r18, r20, r21, r22, r23, r24)
        L_0x00a0:
            r2 = r25
            goto L_0x00b9
        L_0x00a3:
            com.inmobi.media.t7 r25 = new com.inmobi.media.t7
            r11 = r25
            r16 = r2
            r17 = r4
            r18 = r5
            r20 = r7
            r21 = r8
            r23 = r9
            r24 = r10
            r11.<init>(r12, r13, r14, r15, r16, r17, r18, r20, r21, r22, r23, r24)
            goto L_0x00a0
        L_0x00b9:
            r1.C = r2
            r2.v = r1
            com.inmobi.media.O0 r1 = r1.w
            if (r1 == 0) goto L_0x00c3
            r2.w = r1
        L_0x00c3:
            com.inmobi.media.t7 r1 = r0.d
            com.inmobi.media.t7 r1 = r1.C
            if (r1 == 0) goto L_0x0117
            android.util.SparseArray r2 = com.inmobi.ads.rendering.InMobiAdActivity.k
            int r2 = r1.hashCode()
            android.util.SparseArray r4 = com.inmobi.ads.rendering.InMobiAdActivity.k
            r4.put(r2, r1)
            android.content.Intent r1 = new android.content.Intent
            com.inmobi.media.t7 r4 = r0.d
            java.lang.ref.WeakReference r4 = r4.x
            java.lang.Object r4 = r4.get()
            android.content.Context r4 = (android.content.Context) r4
            java.lang.Class<com.inmobi.ads.rendering.InMobiAdActivity> r5 = com.inmobi.ads.rendering.InMobiAdActivity.class
            r1.<init>(r4, r5)
            java.lang.String r4 = "com.inmobi.ads.rendering.InMobiAdActivity.EXTRA_AD_CONTAINER_INDEX"
            r1.putExtra(r4, r2)
            java.lang.String r2 = "com.inmobi.ads.rendering.InMobiAdActivity.EXTRA_AD_ACTIVITY_TYPE"
            r4 = 102(0x66, float:1.43E-43)
            r1.putExtra(r2, r4)
            java.lang.String r2 = "com.inmobi.ads.rendering.InMobiAdActivity.EXTRA_AD_ACTIVITY_IS_FULL_SCREEN"
            r1.putExtra(r2, r3)
            java.lang.String r2 = "com.inmobi.ads.rendering.InMobiAdActivity.EXTRA_AD_CONTAINER_TYPE"
            r3 = 201(0xc9, float:2.82E-43)
            r1.putExtra(r2, r3)
            com.inmobi.media.t7 r2 = r0.d
            java.lang.ref.WeakReference r2 = r2.x
            java.lang.Object r2 = r2.get()
            android.content.Context r2 = (android.content.Context) r2
            com.inmobi.media.t7 r3 = r0.d
            boolean r4 = r3.D
            if (r4 == 0) goto L_0x0110
            r3.G = r1
            goto L_0x0117
        L_0x0110:
            if (r2 == 0) goto L_0x0117
            com.inmobi.media.Kb r3 = com.inmobi.media.Kb.a
            r3.a((android.content.Context) r2, (android.content.Intent) r1)
        L_0x0117:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.C5917m7.a():void");
    }

    public final void c() {
        super.c();
        O0 o0 = this.e.w;
        if (o0 != null) {
            o0.c();
        }
    }
}
