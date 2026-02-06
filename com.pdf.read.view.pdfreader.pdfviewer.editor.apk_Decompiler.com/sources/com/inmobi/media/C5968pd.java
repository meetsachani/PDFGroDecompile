package com.inmobi.media;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.iab.omid.library.inmobi.adsession.FriendlyObstructionPurpose;
import com.inmobi.commons.core.configs.AdConfig;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: com.inmobi.media.pd  reason: case insensitive filesystem */
public final class C5968pd extends C5923md {
    public final A8 e;
    public final C5810f5 f;
    public boolean g;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C5968pd(A8 a8, C5810f5 f5Var) {
        super(a8);
        C8255OooO0o0.OooOOO0(a8, "mNativeVideoAdContainer");
        this.e = a8;
        this.f = f5Var;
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
        if (this.g || (j = this.e.j()) == null) {
            return null;
        }
        AdConfig adConfig = this.d;
        A8 a8 = this.e;
        P7 p7 = a8.f4569b;
        C8255OooO0o0.OooOO0O(p7, "null cannot be cast to non-null type com.inmobi.ads.modelsv2.NativeDataModel");
        X7 x7 = new X7(j, adConfig, a8, p7, this.f);
        this.f4537b = x7;
        this.c = new WeakReference(x7.a(view, viewGroup, false, (Ya) null));
        A8 a82 = this.e;
        a82.getClass();
        C5974q4.a(new C5872j7(a82, a82), "EndCardBuilderTask");
        return b();
    }

    public final void a() {
        if (!this.g) {
            this.g = true;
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
            super.a();
        }
    }
}
