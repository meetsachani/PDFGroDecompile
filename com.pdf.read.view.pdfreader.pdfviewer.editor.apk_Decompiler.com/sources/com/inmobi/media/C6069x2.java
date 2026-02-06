package com.inmobi.media;

import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.facebook.cWbN6pumKk;
import kotlin.Pair;
import oOOO0O0O.o00ooo0.C3429HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: com.inmobi.media.x2  reason: case insensitive filesystem */
public final class C6069x2 {
    public final Ya a;

    /* renamed from: b  reason: collision with root package name */
    public final boolean f4589b;
    public final boolean c;
    public final C5810f5 d;

    public C6069x2(Ya ya, boolean z, boolean z2, C5810f5 f5Var) {
        C8255OooO0o0.OooOOO0(ya, "renderView");
        this.a = ya;
        this.f4589b = z;
        this.c = z2;
        this.d = f5Var;
    }

    public final void a(Nd nd) {
        Handler handler;
        C8255OooO0o0.OooOOO0(nd, "insets");
        ViewGroup viewGroup = (ViewGroup) this.a.getRootView().findViewById(65534);
        if (viewGroup != null && (handler = viewGroup.getHandler()) != null) {
            handler.post(new C3429HISPj7KHQ7(this, 27, viewGroup, nd));
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0095, code lost:
        if (r2 == null) goto L_0x0097;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void a(com.inmobi.media.C6069x2 r10, android.view.ViewGroup r11, com.inmobi.media.Nd r12) {
        /*
            java.lang.String r0 = "this$0"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r10, r0)
            java.lang.String r0 = "$insets"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r12, r0)
            kotlin.Pair r0 = r10.a()
            java.lang.Object r1 = r0.component1()
            android.view.View$OnClickListener r1 = (android.view.View.OnClickListener) r1
            java.lang.Object r0 = r0.component2()
            android.widget.RelativeLayout$LayoutParams r0 = (android.widget.RelativeLayout.LayoutParams) r0
            boolean r2 = r10.f4589b
            java.lang.String r3 = "getContext(...)"
            r4 = 65532(0xfffc, float:9.183E-41)
            java.lang.String r5 = "CloseButtonHandler"
            r6 = 0
            r7 = 0
            if (r2 == 0) goto L_0x006b
            if (r11 == 0) goto L_0x002e
            android.view.View r2 = r11.findViewById(r4)
            goto L_0x002f
        L_0x002e:
            r2 = r7
        L_0x002f:
            if (r2 == 0) goto L_0x003d
            com.inmobi.media.f5 r2 = r10.d
            if (r2 == 0) goto L_0x00a4
            com.inmobi.media.g5 r2 = (com.inmobi.media.C5825g5) r2
            java.lang.String r4 = "Close button already present, not adding again"
            r2.c(r5, r4)
            goto L_0x00a4
        L_0x003d:
            com.inmobi.media.t3 r2 = new com.inmobi.media.t3
            com.inmobi.media.Ya r8 = r10.a
            android.content.Context r8 = r8.getContext()
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r8, r3)
            com.inmobi.media.f5 r9 = r10.d
            r2.<init>(r8, r6, r9)
            r2.setId(r4)
            r2.setOnClickListener(r1)
            com.inmobi.media.Ya r4 = r10.a
            com.inmobi.media.md r4 = r4.getViewableAd()
            com.iab.omid.library.inmobi.adsession.FriendlyObstructionPurpose r8 = com.iab.omid.library.inmobi.adsession.FriendlyObstructionPurpose.CLOSE_AD
            r4.a((android.view.View) r2, (com.iab.omid.library.inmobi.adsession.FriendlyObstructionPurpose) r8)
            if (r11 == 0) goto L_0x0063
            r11.addView(r2, r0)
        L_0x0063:
            int r2 = r12.f4394b
            int r4 = r12.c
            r0.setMargins(r6, r2, r4, r6)
            goto L_0x00a4
        L_0x006b:
            com.inmobi.media.Ya r2 = r10.a
            android.view.View r2 = r2.getRootView()
            android.view.View r2 = r2.findViewById(r4)
            if (r2 == 0) goto L_0x0097
            com.inmobi.media.Ya r4 = r10.a
            com.inmobi.media.md r4 = r4.getViewableAd()
            r4.a((android.view.View) r2)
            android.view.ViewParent r4 = r2.getParent()
            boolean r8 = r4 instanceof android.view.ViewGroup
            if (r8 == 0) goto L_0x008b
            android.view.ViewGroup r4 = (android.view.ViewGroup) r4
            goto L_0x008c
        L_0x008b:
            r4 = r7
        L_0x008c:
            if (r4 == 0) goto L_0x0094
            r4.removeView(r2)
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
            goto L_0x0095
        L_0x0094:
            r2 = r7
        L_0x0095:
            if (r2 != 0) goto L_0x00a4
        L_0x0097:
            com.inmobi.media.f5 r2 = r10.d
            if (r2 == 0) goto L_0x00a4
            com.inmobi.media.g5 r2 = (com.inmobi.media.C5825g5) r2
            java.lang.String r4 = "Close button not present, not removing"
            r2.c(r5, r4)
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
        L_0x00a4:
            boolean r2 = r10.c
            r4 = 65531(0xfffb, float:9.1828E-41)
            if (r2 == 0) goto L_0x00ee
            if (r11 == 0) goto L_0x00b1
            android.view.View r7 = r11.findViewById(r4)
        L_0x00b1:
            if (r7 == 0) goto L_0x00bf
            com.inmobi.media.f5 r10 = r10.d
            if (r10 == 0) goto L_0x0125
            com.inmobi.media.g5 r10 = (com.inmobi.media.C5825g5) r10
            java.lang.String r11 = "Close region already present, not adding again"
            r10.c(r5, r11)
            goto L_0x0125
        L_0x00bf:
            com.inmobi.media.t3 r2 = new com.inmobi.media.t3
            com.inmobi.media.Ya r5 = r10.a
            android.content.Context r5 = r5.getContext()
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r5, r3)
            com.inmobi.media.f5 r3 = r10.d
            r7 = 1
            r2.<init>(r5, r7, r3)
            r2.setId(r4)
            r2.setOnClickListener(r1)
            com.inmobi.media.Ya r10 = r10.a
            com.inmobi.media.md r10 = r10.getViewableAd()
            com.iab.omid.library.inmobi.adsession.FriendlyObstructionPurpose r1 = com.iab.omid.library.inmobi.adsession.FriendlyObstructionPurpose.CLOSE_AD
            r10.a((android.view.View) r2, (com.iab.omid.library.inmobi.adsession.FriendlyObstructionPurpose) r1)
            if (r11 == 0) goto L_0x00e6
            r11.addView(r2, r0)
        L_0x00e6:
            int r10 = r12.f4394b
            int r11 = r12.c
            r0.setMargins(r6, r10, r11, r6)
            goto L_0x0125
        L_0x00ee:
            com.inmobi.media.Ya r11 = r10.a
            android.view.View r11 = r11.getRootView()
            android.view.View r11 = r11.findViewById(r4)
            if (r11 == 0) goto L_0x0118
            com.inmobi.media.Ya r12 = r10.a
            com.inmobi.media.md r12 = r12.getViewableAd()
            r12.a((android.view.View) r11)
            android.view.ViewParent r12 = r11.getParent()
            boolean r0 = r12 instanceof android.view.ViewGroup
            if (r0 == 0) goto L_0x010e
            android.view.ViewGroup r12 = (android.view.ViewGroup) r12
            goto L_0x010f
        L_0x010e:
            r12 = r7
        L_0x010f:
            if (r12 == 0) goto L_0x0116
            r12.removeView(r11)
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
        L_0x0116:
            if (r7 != 0) goto L_0x0125
        L_0x0118:
            com.inmobi.media.f5 r10 = r10.d
            if (r10 == 0) goto L_0x0125
            com.inmobi.media.g5 r10 = (com.inmobi.media.C5825g5) r10
            java.lang.String r11 = "Close region not present, not removing"
            r10.c(r5, r11)
            kotlin.Unit r10 = kotlin.Unit.INSTANCE
        L_0x0125:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.C6069x2.a(com.inmobi.media.x2, android.view.ViewGroup, com.inmobi.media.Nd):void");
    }

    public final Pair a() {
        float f = N3.d().c;
        cWbN6pumKk cwbn6pumkk = new cWbN6pumKk(this, 26);
        int i = (int) (((float) 50) * f);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(i, i);
        layoutParams.addRule(11);
        return new Pair(cwbn6pumkk, layoutParams);
    }

    public static final void a(C6069x2 x2Var, View view) {
        C8255OooO0o0.OooOOO0(x2Var, "this$0");
        try {
            x2Var.a.a();
        } catch (Exception unused) {
            I6.a((byte) 2, "InMobi", "SDK encountered unexpected error in processing close request");
        }
    }
}
