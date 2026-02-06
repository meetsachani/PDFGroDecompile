package com.applovin.impl;

import com.applovin.impl.i4;
import com.applovin.impl.sdk.AppLovinError;
import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.network.a;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.mediation.AppLovinUtils;
import com.applovin.mediation.adapter.MaxAdapterError;
import com.applovin.sdk.AppLovinWebViewActivity;
import com.ironsource.ko;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import org.json.JSONObject;

public abstract class f5 extends w4 {
    protected final t g;
    private final String h;

    public f5(t tVar, String str, k kVar) {
        super(str, kVar);
        this.g = tVar;
        this.h = kVar.b();
    }

    private Map g() {
        HashMap hashMap = new HashMap(3);
        hashMap.put("AppLovin-Zone-Id", this.g.e());
        if (this.g.f() != null) {
            hashMap.put("AppLovin-Ad-Size", this.g.f().getLabel());
        }
        if (this.g.g() != null) {
            hashMap.put("AppLovin-Ad-Type", this.g.g().getLabel());
        }
        return hashMap;
    }

    public abstract w4 a(JSONObject jSONObject);

    public void a(int i, String str) {
        if (o.a()) {
            o oVar = this.c;
            String str2 = this.f3570b;
            oVar.b(str2, "Unable to fetch " + this.g + " ad: server returned " + i);
        }
        this.a.g().a(y1.m, this.g, new AppLovinError(i, str));
    }

    public void b(JSONObject jSONObject) {
        n0.c(jSONObject, this.a);
        n0.b(jSONObject, this.a);
        n0.a(jSONObject, this.a);
        t.a(jSONObject);
        this.a.q0().a(a(jSONObject));
    }

    public abstract String e();

    public abstract String f();

    public Map h() {
        HashMap hashMap = new HashMap(4);
        hashMap.put(AppLovinUtils.ServerParameterKeys.ZONE_ID, this.g.e());
        if (this.g.f() != null) {
            hashMap.put("size", this.g.f().getLabel());
        }
        if (this.g.g() != null) {
            hashMap.put("require", this.g.g().getLabel());
        }
        return hashMap;
    }

    public void run() {
        HashMap hashMap;
        i4.a aVar;
        if (o.a()) {
            this.c.a(this.f3570b, "Fetching next ad of zone: " + this.g);
        }
        if (((Boolean) this.a.a(l4.J3)).booleanValue() && a7.j() && o.a()) {
            this.c.a(this.f3570b, "User is connected to a VPN");
        }
        a7.a(this.a, this.f3570b);
        this.a.g().a(y1.k, this.g, (AppLovinError) null);
        try {
            JSONObject andResetCustomPostBody = this.a.k().getAndResetCustomPostBody();
            boolean booleanValue = ((Boolean) this.a.a(l4.Z2)).booleanValue();
            String str = ko.f4878b;
            if (booleanValue) {
                aVar = i4.a.a(((Integer) this.a.a(l4.T4)).intValue());
                JSONObject jSONObject = new JSONObject(this.a.B().a(h(), false, true));
                HashMap hashMap2 = new HashMap();
                if (!((Boolean) this.a.a(l4.d5)).booleanValue() && !((Boolean) this.a.a(l4.Z4)).booleanValue()) {
                    hashMap2.put("rid", UUID.randomUUID().toString());
                }
                if (!((Boolean) this.a.a(l4.L4)).booleanValue()) {
                    hashMap2.put(AppLovinWebViewActivity.INTENT_EXTRA_KEY_SDK_KEY, this.a.i0());
                }
                JsonUtils.putAll(jSONObject, andResetCustomPostBody);
                andResetCustomPostBody = jSONObject;
                hashMap = hashMap2;
            } else {
                i4.a a2 = i4.a.a(((Integer) this.a.a(l4.U4)).intValue());
                Map a3 = a7.a(this.a.B().a(h(), false, false));
                if (!((Boolean) this.a.a(l4.i6)).booleanValue()) {
                    a3.remove("video_decoders");
                }
                if (andResetCustomPostBody == null) {
                    str = ko.a;
                    andResetCustomPostBody = null;
                }
                aVar = a2;
                hashMap = a3;
            }
            if (a7.f(a()) || a7.h(a())) {
                hashMap.putAll(this.a.k().getAndResetCustomQueryParams());
            }
            if (StringUtils.isValidString(this.h)) {
                hashMap.put("sts", this.h);
            }
            a.C0020a f = com.applovin.impl.sdk.network.a.a(this.a).b(f()).a(e()).b(hashMap).c(str).a(g()).a((Object) new JSONObject()).a(((Integer) this.a.a(l4.O2)).intValue()).c(((Boolean) this.a.a(l4.P2)).booleanValue()).d(((Boolean) this.a.a(l4.Q2)).booleanValue()).c(((Integer) this.a.a(l4.N2)).intValue()).a(aVar).f(true);
            if (andResetCustomPostBody != null) {
                f.a(andResetCustomPostBody);
                f.b(((Boolean) this.a.a(l4.n5)).booleanValue());
            }
            a aVar2 = new a(f.a(), this.a);
            aVar2.c(l4.p0);
            aVar2.b(l4.q0);
            this.a.q0().a((w4) aVar2);
        } catch (Throwable th) {
            if (o.a()) {
                this.c.a(this.f3570b, "Unable to fetch ad for zone id: " + this.g, th);
            }
            a(0, th.getMessage());
        }
    }

    public class a extends z5 {
        public a(com.applovin.impl.sdk.network.a aVar, k kVar) {
            super(aVar, kVar);
        }

        public void a(String str, JSONObject jSONObject, int i) {
            if (i == 200) {
                JsonUtils.putLong(jSONObject, "ad_fetch_latency_millis", this.l.a());
                JsonUtils.putLong(jSONObject, "ad_fetch_response_size", this.l.b());
                HashMap hashMap = new HashMap(5);
                CollectionUtils.putStringIfValid("url", StringUtils.getHost(str), hashMap);
                CollectionUtils.putStringIfValid("code", String.valueOf(i), hashMap);
                CollectionUtils.putStringIfValid("ad_zone_id", f5.this.g.e(), hashMap);
                CollectionUtils.putStringIfValid("latency_ms", String.valueOf(this.l.a()), hashMap);
                CollectionUtils.putStringIfValid("response_size", String.valueOf(this.l.b()), hashMap);
                this.a.g().d(y1.l, (Map) hashMap);
                f5.this.b(jSONObject);
                return;
            }
            f5.this.a(i, MaxAdapterError.NO_FILL.getErrorMessage());
        }

        public void a(String str, int i, String str2, JSONObject jSONObject) {
            f5.this.a(i, str2);
            this.a.E().a("fetchAd", str, i, str2);
        }
    }
}
