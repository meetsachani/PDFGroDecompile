package com.applovin.impl;

import android.app.Activity;
import android.view.ViewGroup;
import com.applovin.adview.AppLovinAdView;
import com.applovin.impl.adview.g;
import com.applovin.impl.sdk.ad.b;
import com.applovin.impl.sdk.k;

public class t1 extends q1 {
    public t1(b bVar, Activity activity, k kVar) {
        super(bVar, activity, kVar);
    }

    public /* bridge */ /* synthetic */ void a(g gVar) {
        super.a(gVar);
    }

    public void a(g gVar, com.applovin.impl.adview.k kVar, AppLovinAdView appLovinAdView, ViewGroup viewGroup) {
        this.d.addView(appLovinAdView);
        if (gVar != null) {
            a(this.c.o(), (this.c.G0() ? 3 : 5) | 48, gVar);
        }
        if (kVar != null) {
            this.d.addView(kVar, this.e);
        }
        if (viewGroup != null) {
            viewGroup.addView(this.d);
        } else {
            this.f3443b.setContentView(this.d);
        }
    }
}
