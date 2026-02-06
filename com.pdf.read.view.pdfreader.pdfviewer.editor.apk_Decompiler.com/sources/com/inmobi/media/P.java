package com.inmobi.media;

import android.widget.RelativeLayout;
import com.ironsource.d9;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public abstract class P {
    public final RelativeLayout a;

    /* renamed from: b  reason: collision with root package name */
    public I9 f4401b = J9.a(N3.g());
    public float c = 1.0f;
    public boolean d;

    public P(RelativeLayout relativeLayout) {
        C8255OooO0o0.OooOOO0(relativeLayout, "adBackgroundView");
        this.a = relativeLayout;
    }

    public abstract void a();

    public void a(I9 i9) {
        C8255OooO0o0.OooOOO0(i9, d9.h.n);
        this.f4401b = i9;
    }

    public abstract void b();

    public abstract void c();

    public abstract void d();

    /* JADX WARNING: Removed duplicated region for block: B:17:0x0075  */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x008a  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void e() {
        /*
            r5 = this;
            float r0 = r5.c
            r1 = 1065353216(0x3f800000, float:1.0)
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            r1 = 10
            r2 = -1
            if (r0 != 0) goto L_0x0015
            android.widget.RelativeLayout$LayoutParams r0 = oOOO0O0O.o00oO0o.C3038OoooO.BsUTWEAMAI(r2, r2, r1)
            android.widget.RelativeLayout r1 = r5.a
            r1.setLayoutParams(r0)
            return
        L_0x0015:
            boolean r0 = r5.d
            java.lang.String r3 = "getContext(...)"
            if (r0 == 0) goto L_0x0042
            com.inmobi.media.O3 r0 = com.inmobi.media.N3.a
            android.widget.RelativeLayout r0 = r5.a
            android.content.Context r0 = r0.getContext()
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r0, r3)
            android.view.Display r0 = com.inmobi.media.N3.a((android.content.Context) r0)
            if (r0 != 0) goto L_0x002f
            com.inmobi.media.M3 r0 = com.inmobi.media.N3.f4390b
            goto L_0x0068
        L_0x002f:
            android.util.DisplayMetrics r3 = new android.util.DisplayMetrics
            r3.<init>()
            r0.getRealMetrics(r3)
            int r0 = r3.widthPixels
            int r3 = r3.heightPixels
            com.inmobi.media.M3 r4 = new com.inmobi.media.M3
            r4.<init>(r0, r3)
        L_0x0040:
            r0 = r4
            goto L_0x0068
        L_0x0042:
            com.inmobi.media.O3 r0 = com.inmobi.media.N3.a
            android.widget.RelativeLayout r0 = r5.a
            android.content.Context r0 = r0.getContext()
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r0, r3)
            android.view.Display r0 = com.inmobi.media.N3.a((android.content.Context) r0)
            if (r0 != 0) goto L_0x0056
            com.inmobi.media.M3 r0 = com.inmobi.media.N3.f4390b
            goto L_0x0068
        L_0x0056:
            android.util.DisplayMetrics r3 = new android.util.DisplayMetrics
            r3.<init>()
            r0.getMetrics(r3)
            int r0 = r3.widthPixels
            int r3 = r3.heightPixels
            com.inmobi.media.M3 r4 = new com.inmobi.media.M3
            r4.<init>(r0, r3)
            goto L_0x0040
        L_0x0068:
            com.inmobi.media.I9 r3 = r5.f4401b
            java.util.Objects.toString(r3)
            com.inmobi.media.I9 r3 = r5.f4401b
            boolean r3 = com.inmobi.media.J9.b(r3)
            if (r3 == 0) goto L_0x008a
            android.widget.RelativeLayout$LayoutParams r1 = new android.widget.RelativeLayout$LayoutParams
            int r0 = r0.a
            float r0 = (float) r0
            float r3 = r5.c
            float r0 = r0 * r3
            int r0 = oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7.OoooOO0(r0)
            r1.<init>(r0, r2)
            r0 = 9
            r1.addRule(r0)
            goto L_0x009d
        L_0x008a:
            android.widget.RelativeLayout$LayoutParams r3 = new android.widget.RelativeLayout$LayoutParams
            int r0 = r0.f4382b
            float r0 = (float) r0
            float r4 = r5.c
            float r0 = r0 * r4
            int r0 = oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7.OoooOO0(r0)
            r3.<init>(r2, r0)
            r3.addRule(r1)
            r1 = r3
        L_0x009d:
            android.widget.RelativeLayout r0 = r5.a
            r0.setLayoutParams(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.P.e():void");
    }

    public abstract void f();

    public abstract void g();
}
