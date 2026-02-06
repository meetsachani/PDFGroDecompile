package com.applovin.impl;

import android.app.Activity;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import com.applovin.impl.adview.g;
import com.applovin.impl.sdk.ad.b;
import com.applovin.impl.sdk.k;

public class w1 extends q1 {
    public w1(b bVar, Activity activity, k kVar) {
        super(bVar, activity, kVar);
    }

    public /* bridge */ /* synthetic */ void a(g gVar) {
        super.a(gVar);
    }

    public /* bridge */ /* synthetic */ void a(View view) {
        super.a(view);
    }

    /* JADX WARNING: Removed duplicated region for block: B:16:0x0087  */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x012c  */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x0147  */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x018c  */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x0195  */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x01da  */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x01fe  */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x024b  */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x0256  */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x025c  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void a(android.widget.ImageView r17, com.applovin.impl.adview.g r18, com.applovin.impl.adview.l r19, com.applovin.impl.a r20, android.widget.ProgressBar r21, com.applovin.impl.e0 r22, android.view.View r23, android.view.View r24, com.applovin.adview.AppLovinAdView r25, com.applovin.impl.adview.k r26, android.widget.ImageView r27, android.view.ViewGroup r28) {
        /*
            r16 = this;
            r0 = r16
            r1 = r17
            r2 = r18
            r3 = r19
            r4 = r20
            r5 = r21
            r6 = r22
            r7 = r23
            r8 = r24
            r9 = r25
            r10 = r26
            r11 = r27
            r12 = r28
            com.applovin.impl.sdk.ad.b r13 = r0.c
            com.applovin.impl.sdk.ad.b$e r13 = r13.t0()
            com.applovin.impl.sdk.ad.b$e r14 = com.applovin.impl.sdk.ad.b.e.TOP
            r15 = -1
            if (r13 != r14) goto L_0x002f
            android.widget.FrameLayout$LayoutParams r13 = new android.widget.FrameLayout$LayoutParams
            r12 = -2
            r14 = 48
            r13.<init>(r15, r12, r14)
        L_0x002d:
            r14 = 5
            goto L_0x0068
        L_0x002f:
            r12 = -2
            com.applovin.impl.sdk.ad.b r13 = r0.c
            com.applovin.impl.sdk.ad.b$e r13 = r13.t0()
            com.applovin.impl.sdk.ad.b$e r14 = com.applovin.impl.sdk.ad.b.e.BOTTOM
            if (r13 != r14) goto L_0x0042
            android.widget.FrameLayout$LayoutParams r13 = new android.widget.FrameLayout$LayoutParams
            r14 = 80
            r13.<init>(r15, r12, r14)
            goto L_0x002d
        L_0x0042:
            com.applovin.impl.sdk.ad.b r13 = r0.c
            com.applovin.impl.sdk.ad.b$e r13 = r13.t0()
            com.applovin.impl.sdk.ad.b$e r14 = com.applovin.impl.sdk.ad.b.e.LEFT
            if (r13 != r14) goto L_0x0053
            android.widget.FrameLayout$LayoutParams r13 = new android.widget.FrameLayout$LayoutParams
            r14 = 3
            r13.<init>(r12, r15, r14)
            goto L_0x002d
        L_0x0053:
            r14 = 3
            com.applovin.impl.sdk.ad.b r13 = r0.c
            com.applovin.impl.sdk.ad.b$e r13 = r13.t0()
            com.applovin.impl.sdk.ad.b$e r14 = com.applovin.impl.sdk.ad.b.e.RIGHT
            if (r13 != r14) goto L_0x0065
            android.widget.FrameLayout$LayoutParams r13 = new android.widget.FrameLayout$LayoutParams
            r14 = 5
            r13.<init>(r12, r15, r14)
            goto L_0x0068
        L_0x0065:
            r14 = 5
            android.widget.FrameLayout$LayoutParams r13 = r0.e
        L_0x0068:
            android.widget.FrameLayout$LayoutParams r12 = r0.e
            r9.setLayoutParams(r12)
            android.view.ViewGroup r12 = r0.d
            r12.addView(r9)
            android.widget.FrameLayout$LayoutParams r9 = r0.e
            r8.setLayoutParams(r9)
            android.view.ViewGroup r9 = r0.d
            r9.addView(r8)
            r7.setLayoutParams(r13)
            android.view.ViewGroup r8 = r0.d
            r8.addView(r7)
            r7 = 0
            if (r3 == 0) goto L_0x012a
            com.applovin.impl.sdk.ad.b r8 = r0.c
            com.applovin.impl.q7 r8 = r8.m0()
            android.widget.LinearLayout r9 = new android.widget.LinearLayout
            android.app.Activity r12 = r0.f3443b
            r9.<init>(r12)
            r12 = 1
            r9.setOrientation(r12)
            r12 = 1120403456(0x42c80000, float:100.0)
            r9.setWeightSum(r12)
            int r13 = r8.e()
            r9.setGravity(r13)
            android.widget.FrameLayout$LayoutParams r13 = new android.widget.FrameLayout$LayoutParams
            r13.<init>(r15, r15)
            android.widget.LinearLayout r14 = new android.widget.LinearLayout
            android.app.Activity r15 = r0.f3443b
            r14.<init>(r15)
            r14.setOrientation(r7)
            r14.setWeightSum(r12)
            int r12 = r8.e()
            r14.setGravity(r12)
            android.widget.LinearLayout$LayoutParams r12 = new android.widget.LinearLayout$LayoutParams
            int r15 = r8.f()
            float r15 = (float) r15
            r10 = -2
            r12.<init>(r10, r7, r15)
            android.widget.LinearLayout$LayoutParams r10 = new android.widget.LinearLayout$LayoutParams
            int r15 = r8.i()
            float r15 = (float) r15
            r11 = -1
            r10.<init>(r7, r11, r15)
            android.app.Activity r11 = r0.f3443b
            int r15 = r8.g()
            int r11 = com.applovin.sdk.AppLovinSdkUtils.dpToPx(r11, r15)
            r10.setMargins(r11, r11, r11, r11)
            r14.addView(r3, r10)
            r9.addView(r14, r12)
            android.view.ViewGroup r10 = r0.d
            r10.addView(r9, r13)
            float r9 = r8.a()
            r10 = 0
            int r9 = (r9 > r10 ? 1 : (r9 == r10 ? 0 : -1))
            if (r9 <= 0) goto L_0x010d
            r9 = 4
            r3.setVisibility(r9)
            float r9 = r8.a()
            long r11 = com.applovin.impl.a7.c((float) r9)
            long r13 = r8.b()
            oOOO0O0O.o00ooOO.OooOoo r9 = new oOOO0O0O.o00ooOO.OooOoo
            r15 = 0
            r9.<init>(r3, r13, r15)
            com.applovin.sdk.AppLovinSdkUtils.runOnUiThreadDelayed(r9, r11)
        L_0x010d:
            float r9 = r8.c()
            int r9 = (r9 > r10 ? 1 : (r9 == r10 ? 0 : -1))
            if (r9 <= 0) goto L_0x012a
            float r9 = r8.c()
            long r9 = com.applovin.impl.a7.c((float) r9)
            long r11 = r8.d()
            oOOO0O0O.o00ooOO.OooOoo r8 = new oOOO0O0O.o00ooOO.OooOoo
            r13 = 1
            r8.<init>(r3, r11, r13)
            com.applovin.sdk.AppLovinSdkUtils.runOnUiThreadDelayed(r8, r9)
        L_0x012a:
            if (r2 == 0) goto L_0x0145
            com.applovin.impl.sdk.ad.b r3 = r0.c
            boolean r3 = r3.O0()
            if (r3 == 0) goto L_0x0138
            r3 = 48
            r15 = 3
            goto L_0x013b
        L_0x0138:
            r3 = 48
            r15 = 5
        L_0x013b:
            r3 = r3 | r15
            com.applovin.impl.sdk.ad.b r8 = r0.c
            com.applovin.impl.sdk.ad.b$d r8 = r8.o()
            r0.a(r8, r3, r2)
        L_0x0145:
            if (r1 == 0) goto L_0x018a
            android.app.Activity r2 = r0.f3443b
            com.applovin.impl.sdk.k r3 = r0.a
            com.applovin.impl.l4 r8 = com.applovin.impl.l4.h2
            java.lang.Object r3 = r3.a((com.applovin.impl.l4) r8)
            java.lang.Integer r3 = (java.lang.Integer) r3
            int r3 = r3.intValue()
            int r2 = com.applovin.sdk.AppLovinSdkUtils.dpToPx(r2, r3)
            android.widget.FrameLayout$LayoutParams r3 = new android.widget.FrameLayout$LayoutParams
            com.applovin.impl.sdk.k r8 = r0.a
            com.applovin.impl.l4 r9 = com.applovin.impl.l4.j2
            java.lang.Object r8 = r8.a((com.applovin.impl.l4) r9)
            java.lang.Integer r8 = (java.lang.Integer) r8
            int r8 = r8.intValue()
            r3.<init>(r2, r2, r8)
            android.app.Activity r2 = r0.f3443b
            com.applovin.impl.sdk.k r8 = r0.a
            com.applovin.impl.l4 r9 = com.applovin.impl.l4.i2
            java.lang.Object r8 = r8.a((com.applovin.impl.l4) r9)
            java.lang.Integer r8 = (java.lang.Integer) r8
            int r8 = r8.intValue()
            int r2 = com.applovin.sdk.AppLovinSdkUtils.dpToPx(r2, r8)
            r3.setMargins(r2, r2, r2, r2)
            android.view.ViewGroup r2 = r0.d
            r2.addView(r1, r3)
        L_0x018a:
            if (r4 == 0) goto L_0x0193
            android.view.ViewGroup r1 = r0.d
            android.widget.FrameLayout$LayoutParams r2 = r0.e
            r1.addView(r4, r2)
        L_0x0193:
            if (r6 == 0) goto L_0x01d8
            android.app.Activity r1 = r0.f3443b
            com.applovin.impl.sdk.k r2 = r0.a
            com.applovin.impl.l4 r3 = com.applovin.impl.l4.P1
            java.lang.Object r2 = r2.a((com.applovin.impl.l4) r3)
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r2 = r2.intValue()
            int r1 = com.applovin.sdk.AppLovinSdkUtils.dpToPx(r1, r2)
            com.applovin.impl.sdk.k r2 = r0.a
            com.applovin.impl.l4 r3 = com.applovin.impl.l4.O1
            java.lang.Object r2 = r2.a((com.applovin.impl.l4) r3)
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r2 = r2.intValue()
            android.widget.FrameLayout$LayoutParams r3 = new android.widget.FrameLayout$LayoutParams
            r3.<init>(r1, r1, r2)
            android.app.Activity r1 = r0.f3443b
            com.applovin.impl.sdk.k r2 = r0.a
            com.applovin.impl.l4 r4 = com.applovin.impl.l4.N1
            java.lang.Object r2 = r2.a((com.applovin.impl.l4) r4)
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r2 = r2.intValue()
            int r1 = com.applovin.sdk.AppLovinSdkUtils.dpToPx(r1, r2)
            r3.setMargins(r1, r1, r1, r1)
            android.view.ViewGroup r1 = r0.d
            r1.addView(r6, r3)
        L_0x01d8:
            if (r5 == 0) goto L_0x01fa
            android.widget.FrameLayout$LayoutParams r1 = new android.widget.FrameLayout$LayoutParams
            r2 = 20
            r3 = 80
            r4 = -1
            r1.<init>(r4, r2, r3)
            com.applovin.impl.sdk.k r2 = r0.a
            com.applovin.impl.l4 r3 = com.applovin.impl.l4.m2
            java.lang.Object r2 = r2.a((com.applovin.impl.l4) r3)
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r2 = r2.intValue()
            r1.setMargins(r7, r7, r7, r2)
            android.view.ViewGroup r2 = r0.d
            r2.addView(r5, r1)
        L_0x01fa:
            r1 = r27
            if (r1 == 0) goto L_0x0247
            com.applovin.impl.sdk.ad.b r2 = r0.c
            com.applovin.impl.b7 r2 = (com.applovin.impl.b7) r2
            boolean r3 = r2.z1()
            if (r3 == 0) goto L_0x0247
            android.app.Activity r3 = r0.f3443b
            com.applovin.impl.h7 r4 = r2.t1()
            int r4 = r4.g()
            int r3 = com.applovin.sdk.AppLovinSdkUtils.dpToPx(r3, r4)
            android.app.Activity r4 = r0.f3443b
            com.applovin.impl.h7 r2 = r2.t1()
            int r2 = r2.d()
            int r2 = com.applovin.sdk.AppLovinSdkUtils.dpToPx(r4, r2)
            android.app.Activity r4 = r0.f3443b
            com.applovin.impl.sdk.k r5 = r0.a
            com.applovin.impl.l4 r6 = com.applovin.impl.l4.y4
            java.lang.Object r5 = r5.a((com.applovin.impl.l4) r6)
            java.lang.Integer r5 = (java.lang.Integer) r5
            int r5 = r5.intValue()
            int r4 = com.applovin.sdk.AppLovinSdkUtils.dpToPx(r4, r5)
            android.widget.FrameLayout$LayoutParams r5 = new android.widget.FrameLayout$LayoutParams
            r6 = 83
            r5.<init>(r3, r2, r6)
            r5.setMargins(r4, r4, r4, r4)
            android.view.ViewGroup r2 = r0.d
            r2.addView(r1, r5)
        L_0x0247:
            r1 = r26
            if (r1 == 0) goto L_0x0252
            android.view.ViewGroup r2 = r0.d
            android.widget.FrameLayout$LayoutParams r3 = r0.e
            r2.addView(r1, r3)
        L_0x0252:
            r1 = r28
            if (r1 == 0) goto L_0x025c
            android.view.ViewGroup r2 = r0.d
            r1.addView(r2)
            goto L_0x0263
        L_0x025c:
            android.app.Activity r1 = r0.f3443b
            android.view.ViewGroup r2 = r0.d
            r1.setContentView(r2)
        L_0x0263:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.applovin.impl.w1.a(android.widget.ImageView, com.applovin.impl.adview.g, com.applovin.impl.adview.l, com.applovin.impl.a, android.widget.ProgressBar, com.applovin.impl.e0, android.view.View, android.view.View, com.applovin.adview.AppLovinAdView, com.applovin.impl.adview.k, android.widget.ImageView, android.view.ViewGroup):void");
    }

    public void a(g gVar, com.applovin.impl.adview.k kVar, View view, ProgressBar progressBar) {
        if (view != null) {
            view.setVisibility(0);
        }
        r.a(this.d, view);
        int i = 48;
        if (gVar != null) {
            a(this.c.o(), (this.c.G0() ? 3 : 5) | 48, gVar);
        }
        if (progressBar != null) {
            if (((Boolean) this.a.a(l4.u2)).booleanValue()) {
                i = 80;
            }
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, 20, i);
            layoutParams.setMargins(0, 0, 0, ((Integer) this.a.a(l4.v2)).intValue());
            this.d.addView(progressBar, layoutParams);
        }
        if (kVar != null) {
            this.d.addView(kVar, this.e);
        }
    }
}
