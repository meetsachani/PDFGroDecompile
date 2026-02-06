package com.inmobi.media;

import android.graphics.Point;
import android.graphics.RectF;
import android.view.RoundedCorner;
import android.view.WindowInsets;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class H extends Md {
    public final /* synthetic */ I a;

    public H(I i) {
        this.a = i;
    }

    public final void a(WindowInsets windowInsets) {
        RectF rectF;
        RectF rectF2;
        RectF rectF3;
        C8255OooO0o0.OooOOO0(windowInsets, "insets");
        if (E3.a.A()) {
            RoundedCorner SJowARcXwM = windowInsets.getRoundedCorner(0);
            int i = 0;
            int eyd3OXAZgV = SJowARcXwM != null ? SJowARcXwM.getRadius() : 0;
            RoundedCorner OooOO0O = windowInsets.getRoundedCorner(1);
            int eyd3OXAZgV2 = OooOO0O != null ? OooOO0O.getRadius() : 0;
            RoundedCorner OooOO0o = windowInsets.getRoundedCorner(2);
            int eyd3OXAZgV3 = OooOO0o != null ? OooOO0o.getRadius() : 0;
            RoundedCorner OooOOO0 = windowInsets.getRoundedCorner(3);
            if (OooOOO0 != null) {
                i = OooOOO0.getRadius();
            }
            RoundedCorner SJowARcXwM2 = windowInsets.getRoundedCorner(0);
            RectF rectF4 = null;
            Point eyd3OXAZgV4 = SJowARcXwM2 != null ? SJowARcXwM2.getCenter() : null;
            RoundedCorner OooOO0O2 = windowInsets.getRoundedCorner(1);
            Point eyd3OXAZgV5 = OooOO0O2 != null ? OooOO0O2.getCenter() : null;
            RoundedCorner OooOO0o2 = windowInsets.getRoundedCorner(2);
            Point eyd3OXAZgV6 = OooOO0o2 != null ? OooOO0o2.getCenter() : null;
            RoundedCorner OooOOO02 = windowInsets.getRoundedCorner(3);
            Point eyd3OXAZgV7 = OooOOO02 != null ? OooOOO02.getCenter() : null;
            if (eyd3OXAZgV <= 0 || eyd3OXAZgV4 == null) {
                rectF = null;
            } else {
                int i2 = eyd3OXAZgV4.x;
                int i3 = eyd3OXAZgV4.y;
                rectF = new RectF((float) (i2 - eyd3OXAZgV), (float) (i3 - eyd3OXAZgV), (float) i2, (float) i3);
            }
            if (eyd3OXAZgV2 <= 0 || eyd3OXAZgV5 == null) {
                rectF2 = null;
            } else {
                int i4 = eyd3OXAZgV5.x;
                int i5 = eyd3OXAZgV5.y;
                rectF2 = new RectF((float) i4, (float) (i5 - eyd3OXAZgV), (float) (i4 + eyd3OXAZgV2), (float) i5);
            }
            if (i <= 0 || eyd3OXAZgV7 == null) {
                rectF3 = null;
            } else {
                int i6 = eyd3OXAZgV7.x;
                int i7 = eyd3OXAZgV7.y;
                rectF3 = new RectF((float) (i6 - i), (float) i7, (float) i6, (float) (i7 + i));
            }
            if (eyd3OXAZgV3 > 0 && eyd3OXAZgV6 != null) {
                int i8 = eyd3OXAZgV6.x;
                int i9 = eyd3OXAZgV6.y;
                rectF4 = new RectF((float) i8, (float) i9, (float) (i8 + eyd3OXAZgV3), (float) (i9 + eyd3OXAZgV3));
            }
            this.a.f = new B(rectF, rectF2, rectF3, rectF4);
        }
    }
}
