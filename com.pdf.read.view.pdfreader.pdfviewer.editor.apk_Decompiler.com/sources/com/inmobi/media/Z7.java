package com.inmobi.media;

public final class Z7 implements H8 {
    public final /* synthetic */ C5783d8 a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ C8 f4454b;

    public Z7(C5783d8 d8Var, C8 c8) {
        this.a = d8Var;
        this.f4454b = c8;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v8, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v4, resolved type: java.lang.Boolean} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void a(byte r9) {
        /*
            r8 = this;
            com.inmobi.media.d8 r0 = r8.a
            com.inmobi.media.t7 r0 = r0.f4481b
            boolean r1 = r0.t
            if (r1 != 0) goto L_0x00fd
            boolean r1 = r0 instanceof com.inmobi.media.A8
            if (r1 == 0) goto L_0x00fd
            com.inmobi.media.A8 r0 = (com.inmobi.media.A8) r0
            com.inmobi.media.C8 r1 = r8.f4454b
            java.lang.String r2 = "videoAsset"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r1, r2)
            boolean r2 = r0.t
            r3 = 3
            if (r2 == 0) goto L_0x001c
            goto L_0x00d5
        L_0x001c:
            java.lang.String r2 = "TAG"
            r4 = 0
            if (r9 != 0) goto L_0x0047
            java.util.HashMap r5 = r0.j(r1)
            com.inmobi.media.f5 r6 = r0.W
            java.lang.String r7 = "firstQuartile"
            r1.a((java.lang.String) r7, (java.util.HashMap) r5, (com.inmobi.media.C5902l7) r4, (com.inmobi.media.C5810f5) r6)
            com.inmobi.media.f5 r1 = r0.W
            if (r1 == 0) goto L_0x003c
            java.lang.String r4 = r0.X
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r4, r2)
            com.inmobi.media.g5 r1 = (com.inmobi.media.C5825g5) r1
            java.lang.String r2 = "onVideoQuartileEvent(Q1)"
            r1.c(r4, r2)
        L_0x003c:
            com.inmobi.media.ld r0 = r0.p
            if (r0 == 0) goto L_0x00d5
            r1 = 9
            r0.a((byte) r1)
            goto L_0x00d5
        L_0x0047:
            r5 = 1
            if (r9 != r5) goto L_0x006f
            java.util.HashMap r5 = r0.j(r1)
            com.inmobi.media.f5 r6 = r0.W
            java.lang.String r7 = "midpoint"
            r1.a((java.lang.String) r7, (java.util.HashMap) r5, (com.inmobi.media.C5902l7) r4, (com.inmobi.media.C5810f5) r6)
            com.inmobi.media.f5 r1 = r0.W
            if (r1 == 0) goto L_0x0065
            java.lang.String r4 = r0.X
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r4, r2)
            com.inmobi.media.g5 r1 = (com.inmobi.media.C5825g5) r1
            java.lang.String r2 = "onVideoQuartileEvent(Q2)"
            r1.c(r4, r2)
        L_0x0065:
            com.inmobi.media.ld r0 = r0.p
            if (r0 == 0) goto L_0x00d5
            r1 = 10
            r0.a((byte) r1)
            goto L_0x00d5
        L_0x006f:
            r5 = 2
            if (r9 != r5) goto L_0x0097
            java.util.HashMap r5 = r0.j(r1)
            com.inmobi.media.f5 r6 = r0.W
            java.lang.String r7 = "thirdQuartile"
            r1.a((java.lang.String) r7, (java.util.HashMap) r5, (com.inmobi.media.C5902l7) r4, (com.inmobi.media.C5810f5) r6)
            com.inmobi.media.f5 r1 = r0.W
            if (r1 == 0) goto L_0x008d
            java.lang.String r4 = r0.X
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r4, r2)
            com.inmobi.media.g5 r1 = (com.inmobi.media.C5825g5) r1
            java.lang.String r2 = "onVideoQuartileEvent(Q3)"
            r1.c(r4, r2)
        L_0x008d:
            com.inmobi.media.ld r0 = r0.p
            if (r0 == 0) goto L_0x00d5
            r1 = 11
            r0.a((byte) r1)
            goto L_0x00d5
        L_0x0097:
            if (r9 != r3) goto L_0x00b4
            java.util.HashMap r2 = r1.t
            java.lang.String r5 = "didQ4Fire"
            java.lang.Object r2 = r2.get(r5)
            boolean r5 = r2 instanceof java.lang.Boolean
            if (r5 == 0) goto L_0x00a8
            r4 = r2
            java.lang.Boolean r4 = (java.lang.Boolean) r4
        L_0x00a8:
            java.lang.Boolean r2 = java.lang.Boolean.FALSE
            boolean r2 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r4, r2)
            if (r2 == 0) goto L_0x00d5
            r0.d(r1)
            goto L_0x00d5
        L_0x00b4:
            com.inmobi.media.f5 r1 = r0.W
            if (r1 == 0) goto L_0x00d5
            java.lang.String r0 = r0.X
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r0, r2)
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r4 = "Unhandled quartileEvent ( "
            r2.<init>(r4)
            r2.append(r9)
            java.lang.String r4 = " ) for Native Video"
            r2.append(r4)
            java.lang.String r2 = r2.toString()
            com.inmobi.media.g5 r1 = (com.inmobi.media.C5825g5) r1
            r1.b(r0, r2)
        L_0x00d5:
            if (r3 != r9) goto L_0x00fd
            com.inmobi.media.d8 r9 = r8.a     // Catch:{ Exception -> 0x00e3 }
            com.inmobi.media.t7 r9 = r9.f4481b     // Catch:{ Exception -> 0x00e3 }
            com.inmobi.media.A8 r9 = (com.inmobi.media.A8) r9     // Catch:{ Exception -> 0x00e3 }
            com.inmobi.media.C8 r0 = r8.f4454b     // Catch:{ Exception -> 0x00e3 }
            r9.c((com.inmobi.media.C8) r0)     // Catch:{ Exception -> 0x00e3 }
            goto L_0x00fd
        L_0x00e3:
            r9 = move-exception
            com.inmobi.media.d8 r0 = r8.a
            com.inmobi.media.f5 r1 = r0.f
            if (r1 == 0) goto L_0x00fd
            java.lang.String r0 = r0.g
            java.lang.String r2 = "access$getTAG$p(...)"
            java.lang.String r3 = "SDK encountered unexpected error in handling the onVideoCompleted event; "
            java.lang.StringBuilder r2 = com.inmobi.media.C5871j6.a(r0, r2, r3)
            java.lang.String r9 = com.inmobi.media.Ed.a(r9, r2)
            com.inmobi.media.g5 r1 = (com.inmobi.media.C5825g5) r1
            r1.b(r0, r9)
        L_0x00fd:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.Z7.a(byte):void");
    }
}
