package com.applovin.impl;

import android.os.SystemClock;
import android.view.ViewGroup;
import com.applovin.impl.mediation.h;
import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.utils.BundleUtils;
import com.applovin.mediation.nativeAds.MaxNativeAd;
import com.applovin.mediation.nativeAds.MaxNativeAdView;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

public class u2 extends y2 implements o1 {
    private final AtomicBoolean t = new AtomicBoolean();
    private final AtomicBoolean u = new AtomicBoolean();

    public u2(Map map, JSONObject jSONObject, JSONObject jSONObject2, k kVar) {
        super(map, jSONObject, jSONObject2, (h) null, kVar);
    }

    private long k0() {
        long a = a("ad_expiration_ms", -1);
        return a < 0 ? b("ad_expiration_ms", ((Long) this.a.a(g3.p7)).longValue()) : a;
    }

    public q2 a(h hVar) {
        return new u2(this, hVar);
    }

    public long getTimeToLiveMillis() {
        return k0() - (SystemClock.elapsedRealtime() - H());
    }

    public MaxNativeAdView l0() {
        return this.m.f();
    }

    public ViewGroup m0() {
        return this.m.h();
    }

    public AtomicBoolean n0() {
        return this.t;
    }

    public String o0() {
        return BundleUtils.getString("template", "", l());
    }

    public AtomicBoolean p0() {
        return this.u;
    }

    public boolean q0() {
        return a("inacc", (Boolean) this.a.a(g3.J7)).booleanValue();
    }

    public boolean r0() {
        return this.m == null;
    }

    public void setExpired() {
        MaxNativeAd nativeAd = getNativeAd();
        if (nativeAd != null) {
            nativeAd.setExpired();
        }
    }

    public void a(MaxNativeAdView maxNativeAdView) {
        this.m.a(maxNativeAdView);
    }

    public void a(ViewGroup viewGroup) {
        this.m.a(viewGroup);
    }

    private u2(u2 u2Var, h hVar) {
        super(u2Var.i(), u2Var.a(), u2Var.g(), hVar, u2Var.a);
    }
}
