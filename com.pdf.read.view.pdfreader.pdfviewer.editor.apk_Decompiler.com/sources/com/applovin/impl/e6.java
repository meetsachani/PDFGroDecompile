package com.applovin.impl;

import com.applovin.impl.i4;
import com.applovin.impl.m0;
import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.ironsource.ko;
import java.util.Map;
import org.json.JSONObject;

public abstract class e6 extends w4 {
    public e6(String str, k kVar) {
        super(str, kVar);
    }

    public abstract void a(JSONObject jSONObject);

    public void a(JSONObject jSONObject, m0.e eVar) {
        Map c = n0.c(this.a);
        if (((Boolean) this.a.a(l4.g5)).booleanValue() || ((Boolean) this.a.a(l4.Z4)).booleanValue()) {
            JsonUtils.putAll(jSONObject, (Map<String, ?>) c);
            c = null;
        }
        a aVar = new a(com.applovin.impl.sdk.network.a.a(this.a).b(n0.b(f(), this.a)).a(n0.a(f(), this.a)).b(c).a(jSONObject).c(ko.f4878b).b(((Boolean) this.a.a(l4.p5)).booleanValue()).a((Object) new JSONObject()).a(g()).a(i4.a.a(((Integer) this.a.a(l4.Y4)).intValue())).a(), this.a, eVar);
        aVar.c(l4.r0);
        aVar.b(l4.s0);
        this.a.q0().a((w4) aVar);
    }

    public JSONObject e() {
        JSONObject jSONObject = new JSONObject();
        String e = this.a.w0().e();
        if (((Boolean) this.a.a(l4.r3)).booleanValue() && StringUtils.isValidString(e)) {
            JsonUtils.putString(jSONObject, "cuid", e);
        }
        if (((Boolean) this.a.a(l4.t3)).booleanValue()) {
            JsonUtils.putString(jSONObject, "compass_random_token", this.a.v());
        }
        if (((Boolean) this.a.a(l4.v3)).booleanValue()) {
            JsonUtils.putString(jSONObject, "applovin_random_token", this.a.h0());
        }
        a(jSONObject);
        return jSONObject;
    }

    public abstract String f();

    public abstract int g();

    public class a extends z5 {
        final /* synthetic */ m0.e m;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(com.applovin.impl.sdk.network.a aVar, k kVar, m0.e eVar) {
            super(aVar, kVar);
            this.m = eVar;
        }

        public void a(String str, JSONObject jSONObject, int i) {
            this.m.a(str, jSONObject, i);
        }

        public void a(String str, int i, String str2, JSONObject jSONObject) {
            this.m.a(str, i, str2, jSONObject);
        }
    }

    public void a(int i) {
        n0.a(i, this.a);
    }
}
