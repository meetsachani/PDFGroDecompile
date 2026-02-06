package com.inmobi.media;

public final class N4 implements S3 {
    public final /* synthetic */ P4 a;

    public N4(P4 p4) {
        this.a = p4;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0068, code lost:
        r5 = r5.getImpressionId();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void a(java.lang.String r16, com.inmobi.media.R3 r17, float r18, boolean r19, long r20, com.inmobi.media.C6017t6 r22) {
        /*
            r15 = this;
            r0 = r16
            r1 = r17
            java.lang.String r2 = "expandInput"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r0, r2)
            java.lang.String r2 = "inputType"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r1, r2)
            r2 = r15
            com.inmobi.media.P4 r3 = r2.a
            java.lang.ref.WeakReference r4 = r3.a
            java.lang.Object r4 = r4.get()
            android.app.Activity r4 = (android.app.Activity) r4
            if (r4 != 0) goto L_0x001d
            goto L_0x018b
        L_0x001d:
            com.inmobi.media.Q3 r5 = r3.e
            if (r5 != 0) goto L_0x003a
            com.inmobi.media.Q3 r5 = new com.inmobi.media.Q3
            r5.<init>(r4)
            com.inmobi.media.f5 r4 = r3.h
            if (r4 == 0) goto L_0x002d
            r5.setLogger(r4)
        L_0x002d:
            r4 = 65518(0xffee, float:9.181E-41)
            r5.setId(r4)
            com.inmobi.media.O4 r4 = r3.i
            r5.setEmbeddedBrowserUpdateListener(r4)
            r3.e = r5
        L_0x003a:
            com.inmobi.media.x r4 = r3.f4403b
            boolean r5 = r4 instanceof com.inmobi.media.Ya
            if (r5 == 0) goto L_0x004e
            com.inmobi.media.Q3 r5 = r3.e
            if (r5 != 0) goto L_0x0045
            goto L_0x004e
        L_0x0045:
            com.inmobi.media.Ya r4 = (com.inmobi.media.Ya) r4
            com.inmobi.media.ab r4 = r4.getListener()
            r5.setUserLeftApplicationListener(r4)
        L_0x004e:
            com.inmobi.media.Q3 r4 = r3.e
            if (r4 == 0) goto L_0x0179
            com.inmobi.media.x r5 = r3.f4403b
            if (r5 == 0) goto L_0x005f
            java.lang.String r5 = r5.getAdType()
            if (r5 != 0) goto L_0x005d
            goto L_0x005f
        L_0x005d:
            r10 = r5
            goto L_0x0062
        L_0x005f:
            java.lang.String r5 = "banner"
            goto L_0x005d
        L_0x0062:
            com.inmobi.media.x r5 = r3.f4403b
            java.lang.String r6 = ""
            if (r5 == 0) goto L_0x0071
            java.lang.String r5 = r5.getImpressionId()
            if (r5 != 0) goto L_0x006f
            goto L_0x0071
        L_0x006f:
            r11 = r5
            goto L_0x0072
        L_0x0071:
            r11 = r6
        L_0x0072:
            com.inmobi.media.x r5 = r3.f4403b
            if (r5 == 0) goto L_0x007f
            java.lang.String r5 = r5.getCreativeId()
            if (r5 != 0) goto L_0x007d
            goto L_0x007f
        L_0x007d:
            r12 = r5
            goto L_0x0080
        L_0x007f:
            r12 = r6
        L_0x0080:
            com.inmobi.media.Y3 r5 = r4.c
            r14 = 65517(0xffed, float:9.1809E-41)
            if (r5 != 0) goto L_0x009f
            com.inmobi.media.Y3 r5 = new com.inmobi.media.Y3
            android.content.Context r7 = r4.getContext()
            java.lang.String r6 = "getContext(...)"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r7, r6)
            com.inmobi.media.f5 r13 = r4.f
            r6 = r5
            r8 = r20
            r6.<init>(r7, r8, r10, r11, r12, r13)
            r4.c = r5
            r5.setId(r14)
        L_0x009f:
            com.inmobi.media.Y3 r5 = r4.c
            if (r5 != 0) goto L_0x00a4
            goto L_0x00a9
        L_0x00a4:
            r6 = r22
            r5.setLandingPageTelemetryControlInfo(r6)
        L_0x00a9:
            int r5 = r4.f4409b
            int r6 = r16.hashCode()
            r7 = 65533(0xfffd, float:9.1831E-41)
            r8 = -1
            if (r5 != r6) goto L_0x00b6
            goto L_0x00ef
        L_0x00b6:
            com.inmobi.media.R3 r5 = com.inmobi.media.R3.URL
            if (r1 != r5) goto L_0x00c2
            com.inmobi.media.Y3 r1 = r4.c
            if (r1 == 0) goto L_0x00cd
            r1.loadUrl(r0)
            goto L_0x00cd
        L_0x00c2:
            com.inmobi.media.Y3 r1 = r4.c
            if (r1 == 0) goto L_0x00cd
            java.lang.String r5 = "text/html"
            java.lang.String r6 = "UTF-8"
            r1.loadData(r0, r5, r6)
        L_0x00cd:
            android.widget.RelativeLayout$LayoutParams r1 = new android.widget.RelativeLayout$LayoutParams
            r1.<init>(r8, r8)
            r5 = 10
            r1.addRule(r5)
            r5 = 2
            r1.addRule(r5, r7)
            com.inmobi.media.Y3 r5 = r4.c
            if (r5 != 0) goto L_0x00e0
            goto L_0x00e3
        L_0x00e0:
            r5.setLayoutParams(r1)
        L_0x00e3:
            android.view.View r5 = r4.findViewById(r14)
            if (r5 == 0) goto L_0x00ea
            goto L_0x00ef
        L_0x00ea:
            com.inmobi.media.Y3 r5 = r4.c
            r4.addView(r5, r1)
        L_0x00ef:
            int r0 = r16.hashCode()
            r4.f4409b = r0
            if (r19 == 0) goto L_0x0170
            android.view.View r0 = r4.findViewById(r7)
            if (r0 == 0) goto L_0x00ff
            goto L_0x0179
        L_0x00ff:
            com.inmobi.media.O3 r0 = com.inmobi.media.N3.d()
            float r0 = r0.c
            android.widget.LinearLayout r1 = new android.widget.LinearLayout
            android.content.Context r5 = r4.getContext()
            r1.<init>(r5)
            r5 = 0
            r1.setOrientation(r5)
            r1.setId(r7)
            r5 = 1120403456(0x42c80000, float:100.0)
            r1.setWeightSum(r5)
            r5 = 17301658(0x108009a, float:2.4979687E-38)
            r1.setBackgroundResource(r5)
            r5 = -7829368(0xffffffffff888888, float:NaN)
            r1.setBackgroundColor(r5)
            r4.setBackgroundColor(r5)
            android.widget.RelativeLayout$LayoutParams r5 = new android.widget.RelativeLayout$LayoutParams
            r6 = 48
            float r6 = (float) r6
            float r6 = r6 * r0
            int r0 = (int) r6
            r5.<init>(r8, r0)
            r0 = 12
            r5.addRule(r0)
            r4.addView(r1, r5)
            android.app.Activity r0 = r4.a
            boolean r0 = com.inmobi.media.C6083y2.a((android.content.Context) r0)
            if (r0 == 0) goto L_0x015a
            com.inmobi.media.Pd r0 = r4.g
            if (r0 == 0) goto L_0x014a
            r0.a()
        L_0x014a:
            com.inmobi.media.Pd r0 = new com.inmobi.media.Pd
            android.app.Activity r6 = r4.a
            com.inmobi.media.P3 r7 = new com.inmobi.media.P3
            r7.<init>(r5)
            com.inmobi.media.f5 r5 = r4.f
            r0.<init>(r6, r7, r5)
            r4.g = r0
        L_0x015a:
            android.widget.LinearLayout$LayoutParams r0 = new android.widget.LinearLayout$LayoutParams
            r0.<init>(r8, r8)
            r5 = 1103626240(0x41c80000, float:25.0)
            r0.weight = r5
            r4.b(r1, r0)
            r4.d(r1, r0)
            r4.a(r1, r0)
            r4.c(r1, r0)
            goto L_0x0179
        L_0x0170:
            android.view.View r0 = r4.findViewById(r7)
            if (r0 == 0) goto L_0x0179
            r4.removeView(r0)
        L_0x0179:
            r0 = 1
            float r0 = (float) r0
            float r0 = r0 - r18
            r3.g = r0
            com.inmobi.media.P r1 = r3.c
            if (r1 == 0) goto L_0x0188
            r1.c = r0
            r1.e()
        L_0x0188:
            r3.c()
        L_0x018b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.N4.a(java.lang.String, com.inmobi.media.R3, float, boolean, long, com.inmobi.media.t6):void");
    }
}
