package com.inmobi.media;

import android.view.View;
import java.util.ArrayList;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class Y7 implements View.OnAttachStateChangeListener {
    public final /* synthetic */ C5783d8 a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ArrayList f4445b;
    public final /* synthetic */ D7 c;

    public Y7(C5783d8 d8Var, ArrayList arrayList, D7 d7) {
        this.a = d8Var;
        this.f4445b = arrayList;
        this.c = d7;
    }

    public final void onViewAttachedToWindow(View view) {
        C8255OooO0o0.OooOOO0(view, "v");
        this.a.l.a(this.f4445b);
        C6018t7 t7Var = this.a.f4481b;
        D7 a2 = t7Var.a(t7Var.f4569b, this.c);
        D7 d7 = this.c;
        C6018t7 t7Var2 = this.a.f4481b;
        if (a2 == null) {
            a2 = d7;
        }
        d7.a("creativeView", t7Var2.a(a2), (C5902l7) null, this.a.f);
    }

    public final void onViewDetachedFromWindow(View view) {
        C8255OooO0o0.OooOOO0(view, "v");
        view.removeOnAttachStateChangeListener(this);
        Z0 z0 = this.a.l;
        ArrayList<Y0> arrayList = this.f4445b;
        z0.getClass();
        if (arrayList != null) {
            for (Y0 y0 : arrayList) {
                y0.a.cancel();
            }
            z0.f4449b.removeAll(arrayList);
        }
    }
}
