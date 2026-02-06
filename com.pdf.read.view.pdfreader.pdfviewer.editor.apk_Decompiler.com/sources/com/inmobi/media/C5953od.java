package com.inmobi.media;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.iab.omid.library.inmobi.adsession.FriendlyObstructionPurpose;
import com.inmobi.commons.core.configs.AdConfig;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: com.inmobi.media.od  reason: case insensitive filesystem */
public final class C5953od extends C5923md {
    public final C6018t7 e;
    public Ya f;
    public final C5810f5 g;
    public final String h = "InMobi";
    public boolean i;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C5953od(C6018t7 t7Var, Ya ya, C5810f5 f5Var) {
        super(t7Var);
        C8255OooO0o0.OooOOO0(t7Var, "mNativeAdContainer");
        this.e = t7Var;
        this.f = ya;
        this.g = f5Var;
    }

    public final void a(byte b2) {
    }

    public final void e() {
    }

    public final void a(HashMap hashMap) {
    }

    public final void a(View view, FriendlyObstructionPurpose friendlyObstructionPurpose) {
        C8255OooO0o0.OooOOO0(view, "childView");
        C8255OooO0o0.OooOOO0(friendlyObstructionPurpose, "obstructionCode");
    }

    public final void a(Context context, byte b2) {
        C8255OooO0o0.OooOOO0(context, "context");
    }

    public final void a(View view) {
        C8255OooO0o0.OooOOO0(view, "childView");
    }

    public final View a(View view, ViewGroup viewGroup, boolean z) {
        Context j;
        C8255OooO0o0.OooOOO0(viewGroup, "parent");
        C5873j8 j8Var = null;
        if (this.i || (j = this.e.j()) == null) {
            return null;
        }
        AdConfig adConfig = this.d;
        C6018t7 t7Var = this.e;
        P7 p7 = t7Var.f4569b;
        C8255OooO0o0.OooOO0O(p7, "null cannot be cast to non-null type com.inmobi.ads.modelsv2.NativeDataModel");
        this.f4537b = new X7(j, adConfig, t7Var, p7, this.g);
        C5810f5 f5Var = this.g;
        if (f5Var != null) {
            ((C5825g5) f5Var).b(this.h, "Ad markup loaded into the container will be inflated into a View.");
        }
        X7 x7 = this.f4537b;
        if (x7 != null) {
            j8Var = x7.a(view, viewGroup, z, this.f);
        }
        this.c = new WeakReference(j8Var);
        C6018t7 t7Var2 = this.e;
        t7Var2.getClass();
        C5974q4.a(new C5872j7(t7Var2, t7Var2), "EndCardBuilderTask");
        return b();
    }

    public final void a() {
        if (!this.i) {
            this.i = true;
            X7 x7 = this.f4537b;
            if (x7 != null) {
                C5783d8 d8Var = x7.e;
                d8Var.n = true;
                d8Var.i.clear();
                d8Var.p = null;
                C5903l8 l8Var = d8Var.j;
                if (l8Var != null) {
                    l8Var.destroy();
                }
                d8Var.j = null;
                if (!x7.a) {
                    x7.a = true;
                }
            }
            this.f4537b = null;
            Ya ya = this.f;
            if (ya != null) {
                ya.b();
            }
            this.f = null;
            super.a();
        }
    }
}
