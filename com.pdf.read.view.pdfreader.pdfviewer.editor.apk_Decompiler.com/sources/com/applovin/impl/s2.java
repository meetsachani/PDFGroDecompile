package com.applovin.impl;

import com.applovin.impl.mediation.h;
import com.applovin.impl.sdk.k;
import com.applovin.mediation.MaxAdFormat;
import java.util.Map;
import org.json.JSONObject;

public class s2 extends y2 {
    public s2(Map map, JSONObject jSONObject, JSONObject jSONObject2, k kVar) {
        super(map, jSONObject, jSONObject2, (h) null, kVar);
    }

    public q2 a(h hVar) {
        return new s2(this, hVar);
    }

    public long k0() {
        long a = a("ad_refresh_ms", -1);
        return a >= 0 ? a : b("ad_refresh_ms", ((Long) this.a.a(g3.V6)).longValue());
    }

    public long l0() {
        return a7.e(a("bg_color", (String) null));
    }

    public int m0() {
        int a = a("ad_view_height", -2);
        if (a != -2) {
            return a;
        }
        MaxAdFormat format = getFormat();
        if (format.isAdViewAd()) {
            return format.getSize().getHeight();
        }
        throw new IllegalStateException("Invalid ad format");
    }

    public long n0() {
        return a("viewability_imp_delay_ms", ((Long) this.a.a(l4.l1)).longValue());
    }

    public int o0() {
        int a = a("ad_view_width", -2);
        if (a != -2) {
            return a;
        }
        MaxAdFormat format = getFormat();
        if (format.isAdViewAd()) {
            return format.getSize().getWidth();
        }
        throw new IllegalStateException("Invalid ad format");
    }

    public boolean p0() {
        return k0() >= 0;
    }

    public boolean q0() {
        return a("proe", (Boolean) this.a.a(g3.x7)).booleanValue();
    }

    private s2(s2 s2Var, h hVar) {
        super(s2Var.i(), s2Var.a(), s2Var.g(), hVar, s2Var.a);
    }
}
