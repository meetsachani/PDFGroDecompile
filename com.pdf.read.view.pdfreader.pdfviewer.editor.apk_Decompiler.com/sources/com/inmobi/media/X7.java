package com.inmobi.media;

import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import com.inmobi.commons.core.configs.AdConfig;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class X7 {
    public boolean a;

    /* renamed from: b  reason: collision with root package name */
    public final C6018t7 f4440b;
    public final C5810f5 c;
    public final String d = "X7";
    public final C5783d8 e;

    public X7(Context context, AdConfig adConfig, C6018t7 t7Var, P7 p7, C5810f5 f5Var) {
        C8255OooO0o0.OooOOO0(context, "context");
        C8255OooO0o0.OooOOO0(adConfig, "adConfig");
        C8255OooO0o0.OooOOO0(t7Var, "mNativeAdContainer");
        C8255OooO0o0.OooOOO0(p7, "dataModel");
        this.f4440b = t7Var;
        this.c = f5Var;
        C5783d8 d8Var = new C5783d8(context, adConfig, t7Var, p7, new W7(this), new V7(this), this, f5Var);
        this.e = d8Var;
        C5784d9 d9Var = d8Var.m;
        int i = t7Var.B;
        d9Var.getClass();
        C5784d9.f = i;
    }

    public final C5873j8 a(View view, ViewGroup viewGroup, boolean z, Ya ya) {
        C5873j8 j8Var;
        C5810f5 f5Var;
        C8255OooO0o0.OooOOO0(viewGroup, "parent");
        C5873j8 j8Var2 = null;
        KeyEvent.Callback findViewWithTag = view != null ? view.findViewWithTag("InMobiAdView") : null;
        if (findViewWithTag instanceof C5873j8) {
            j8Var2 = (C5873j8) findViewWithTag;
        }
        if (z) {
            j8Var = this.e.a(j8Var2, viewGroup, ya);
        } else {
            C5783d8 d8Var = this.e;
            d8Var.getClass();
            d8Var.o = ya;
            C5873j8 a2 = d8Var.a(j8Var2, viewGroup);
            if (!d8Var.n) {
                H7 h7 = d8Var.c.e;
                if (!(a2 == null || h7 == null)) {
                    d8Var.b((ViewGroup) a2, h7);
                }
            }
            j8Var = a2;
        }
        if (j8Var2 == null && (f5Var = this.c) != null) {
            String str = this.d;
            C8255OooO0o0.OooOO0o(str, "TAG");
            ((C5825g5) f5Var).b(str, "InMobiNative.getPrimaryView called with Non Native View.");
        }
        if (j8Var != null) {
            j8Var.setNativeStrandAd(this.f4440b);
        }
        if (j8Var != null) {
            j8Var.setTag("InMobiAdView");
        }
        return j8Var;
    }
}
