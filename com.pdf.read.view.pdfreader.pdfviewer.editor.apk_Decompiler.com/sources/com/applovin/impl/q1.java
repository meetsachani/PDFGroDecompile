package com.applovin.impl;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.applovin.impl.adview.g;
import com.applovin.impl.sdk.ad.b;
import com.applovin.impl.sdk.k;

abstract class q1 {
    final k a;

    /* renamed from: b  reason: collision with root package name */
    final Activity f3443b;
    final b c;
    final ViewGroup d;
    final FrameLayout.LayoutParams e;

    public q1(b bVar, Activity activity, k kVar) {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1, 17);
        this.e = layoutParams;
        this.c = bVar;
        this.a = kVar;
        this.f3443b = activity;
        FrameLayout frameLayout = new FrameLayout(activity);
        this.d = frameLayout;
        frameLayout.setBackgroundColor(-16777216);
        frameLayout.setLayoutParams(layoutParams);
    }

    public void a(View view) {
        this.d.removeView(view);
    }

    public void a(g gVar) {
        if (gVar != null && gVar.getParent() == null) {
            a(this.c.o(), (this.c.G0() ? 3 : 5) | 48, gVar);
        }
    }

    public void a(b.d dVar, int i, g gVar) {
        gVar.a(dVar.a, dVar.e, dVar.d, i);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(gVar.getLayoutParams());
        int i2 = dVar.c;
        layoutParams.setMargins(i2, dVar.f3493b, i2, 0);
        layoutParams.gravity = i;
        this.d.addView(gVar, layoutParams);
    }
}
