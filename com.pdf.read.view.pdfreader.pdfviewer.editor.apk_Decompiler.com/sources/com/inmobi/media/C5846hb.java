package com.inmobi.media;

import android.graphics.Insets;
import android.view.DisplayCutout;
import android.view.RoundedCorner;
import android.view.WindowInsets;
import kotlin.HISPj7KHQ7;
import oOOO0O0O.HISPj7KHQ7.eyd3OXAZgV;
import oOOO0O0O.oO0oO00o.C8218SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: com.inmobi.media.hb  reason: case insensitive filesystem */
public abstract class C5846hb {
    public static final C8218SJowARcXwM a = HISPj7KHQ7.Wja3o2vx62(C5831gb.a);

    public static final Nd a(WindowInsets windowInsets) {
        C8255OooO0o0.OooOOO0(windowInsets, "<this>");
        return a(e(windowInsets), c(windowInsets), d(windowInsets), (Nd) a.getValue());
    }

    public static final Nd b(WindowInsets windowInsets) {
        C8255OooO0o0.OooOOO0(windowInsets, "<this>");
        Nd e = e(windowInsets);
        Nd c = c(windowInsets);
        Nd d = d(windowInsets);
        Insets OooOo00 = windowInsets.getInsets(2);
        C8255OooO0o0.OooOO0o(OooOo00, "getInsets(...)");
        return a(e, c, d, new Nd(OooOo00.left, OooOo00.top, OooOo00.right, OooOo00.bottom));
    }

    public static final Nd c(WindowInsets windowInsets) {
        C8255OooO0o0.OooOOO0(windowInsets, "<this>");
        E3 e3 = E3.a;
        if (e3.z()) {
            Insets OooOOOO = windowInsets.getInsets(128);
            C8255OooO0o0.OooOO0o(OooOOOO, "getInsets(...)");
            return new Nd(OooOOOO.left, OooOOOO.top, OooOOOO.right, OooOOOO.bottom);
        } else if (!e3.x()) {
            return (Nd) a.getValue();
        } else {
            DisplayCutout displayCutout = windowInsets.getDisplayCutout();
            int i = 0;
            int safeInsetLeft = displayCutout != null ? displayCutout.getSafeInsetLeft() : 0;
            DisplayCutout displayCutout2 = windowInsets.getDisplayCutout();
            int safeInsetTop = displayCutout2 != null ? displayCutout2.getSafeInsetTop() : 0;
            DisplayCutout displayCutout3 = windowInsets.getDisplayCutout();
            int safeInsetRight = displayCutout3 != null ? displayCutout3.getSafeInsetRight() : 0;
            DisplayCutout displayCutout4 = windowInsets.getDisplayCutout();
            if (displayCutout4 != null) {
                i = displayCutout4.getSafeInsetBottom();
            }
            return new Nd(safeInsetLeft, safeInsetTop, safeInsetRight, i);
        }
    }

    public static final Nd d(WindowInsets windowInsets) {
        int i;
        int i2;
        int i3;
        C8255OooO0o0.OooOOO0(windowInsets, "<this>");
        if (!E3.a.A()) {
            return (Nd) a.getValue();
        }
        RoundedCorner OooOOO0 = windowInsets.getRoundedCorner(3);
        RoundedCorner SJowARcXwM = windowInsets.getRoundedCorner(0);
        RoundedCorner OooOO0O = windowInsets.getRoundedCorner(1);
        RoundedCorner OooOO0o = windowInsets.getRoundedCorner(2);
        int i4 = 0;
        if (OooOOO0 != null) {
            i = (int) (Math.sin(Math.toRadians(45.0d)) * ((double) OooOOO0.getRadius()));
        } else {
            i = 0;
        }
        if (SJowARcXwM != null) {
            i2 = (int) (Math.sin(Math.toRadians(45.0d)) * ((double) SJowARcXwM.getRadius()));
        } else {
            i2 = 0;
        }
        if (OooOO0O != null) {
            i3 = (int) (Math.sin(Math.toRadians(45.0d)) * ((double) OooOO0O.getRadius()));
        } else {
            i3 = 0;
        }
        if (OooOO0o != null) {
            i4 = (int) (Math.sin(Math.toRadians(45.0d)) * ((double) OooOO0o.getRadius()));
        }
        return new Nd(Math.max(i, i2), Math.max(i2, i3), Math.max(i4, i3), Math.max(i, i4));
    }

    public static final Nd e(WindowInsets windowInsets) {
        C8255OooO0o0.OooOOO0(windowInsets, "<this>");
        E3 e3 = E3.a;
        if (!e3.z()) {
            return e3.y() ? new Nd(windowInsets.getSystemGestureInsets().left, windowInsets.getSystemGestureInsets().top, windowInsets.getSystemGestureInsets().right, windowInsets.getSystemGestureInsets().bottom) : (Nd) a.getValue();
        }
        Insets BsUTWEAMAI = windowInsets.getInsets(16);
        C8255OooO0o0.OooOO0o(BsUTWEAMAI, "getInsets(...)");
        return new Nd(BsUTWEAMAI.left, BsUTWEAMAI.top, BsUTWEAMAI.right, BsUTWEAMAI.bottom);
    }

    public static final Nd a(Nd nd, Nd nd2, Nd nd3, Nd nd4) {
        C8255OooO0o0.OooOOO0(nd, "area");
        C8255OooO0o0.OooOOO0(nd2, "display");
        C8255OooO0o0.OooOOO0(nd3, "roundedCorner");
        C8255OooO0o0.OooOOO0(nd4, "navigationBar");
        return new Nd(eyd3OXAZgV.OooOOOo(nd.a, nd2.a, nd3.a, nd4.a), eyd3OXAZgV.OooOOOo(nd.f4394b, nd2.f4394b, nd3.f4394b, nd4.f4394b), eyd3OXAZgV.OooOOOo(nd.c, nd2.c, nd3.c, nd4.c), eyd3OXAZgV.OooOOOo(nd.d, nd2.d, nd3.d, nd4.d));
    }
}
