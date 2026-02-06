package com.applovin.impl.mediation.ads;

import android.view.ViewGroup;
import com.applovin.impl.mediation.ads.a;
import com.applovin.impl.o1;
import com.applovin.impl.s7;
import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.o;
import com.applovin.impl.t7;
import com.applovin.impl.u2;
import com.applovin.impl.y2;

public class b implements t7.a {
    private final k a;

    /* renamed from: b  reason: collision with root package name */
    private final u2 f3386b;
    private final t7 c;
    private final s7 d;
    private final a.C0012a e;

    public b(u2 u2Var, ViewGroup viewGroup, a.C0012a aVar, k kVar) {
        this.a = kVar;
        this.f3386b = u2Var;
        this.e = aVar;
        this.d = new s7(viewGroup, kVar);
        t7 t7Var = new t7(viewGroup, kVar, this);
        this.c = t7Var;
        t7Var.a((y2) u2Var);
        kVar.O();
        if (o.a()) {
            o O = kVar.O();
            O.a("MaxNativeAdView", "Created new MaxNativeAdView (" + this + ")");
        }
    }

    public void a() {
        this.c.b();
    }

    public u2 b() {
        return this.f3386b;
    }

    public void c() {
        this.a.O();
        if (o.a()) {
            this.a.O().a("MaxNativeAdView", "Handling view attached to window");
        }
        if (this.f3386b.n0().compareAndSet(false, true)) {
            this.a.O();
            if (o.a()) {
                this.a.O().a("MaxNativeAdView", "Scheduling impression for ad manually...");
            }
            if (this.f3386b.getNativeAd().isExpired()) {
                o.h("MaxNativeAdView", "Attempting to display an expired native ad. Check if an ad is expired before displaying using `MaxAd.getNativeAd().isExpired()`");
            } else {
                this.a.f().a((o1) this.f3386b);
            }
            this.a.X().processRawAdImpression(this.f3386b, this.e);
        }
    }

    public void onLogVisibilityImpression() {
        a(this.d.a(this.f3386b));
    }

    private void a(long j) {
        if (this.f3386b.p0().compareAndSet(false, true)) {
            this.a.O();
            if (o.a()) {
                this.a.O().a("MaxNativeAdView", "Scheduling viewability impression for ad...");
            }
            this.a.X().processViewabilityAdImpressionPostback(this.f3386b, j, this.e);
        }
    }
}
