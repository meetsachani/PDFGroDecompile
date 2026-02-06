package com.applovin.impl;

import com.applovin.impl.i4;
import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.l;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.facebook.devicerequests.internal.DeviceRequestsHelper;
import com.ironsource.ko;
import com.ironsource.ne;
import java.util.Map;
import oOOO0O0O.o00oO0o.C3038OoooO;
import org.json.JSONObject;

class x4 extends w4 {
    public x4(k kVar) {
        super("TaskApiSubmitData", kVar);
    }

    private void b(JSONObject jSONObject) {
        l B = this.a.B();
        Map n = B.n();
        a7.a(ne.G, "type", n);
        a7.a("api_level", "sdk_version", n);
        JsonUtils.putObject(jSONObject, DeviceRequestsHelper.DEVICE_INFO_PARAM, new JSONObject(n));
        Map D = B.D();
        a7.a("sdk_version", "applovin_sdk_version", D);
        a7.a("ia", "installed_at", D);
        JsonUtils.putObject(jSONObject, "app_info", new JSONObject(D));
    }

    public void run() {
        if (o.a()) {
            this.c.d(this.f3570b, "Submitting user data...");
        }
        Map c = n0.c(this.a);
        JSONObject jSONObject = new JSONObject();
        b(jSONObject);
        if (((Boolean) this.a.a(l4.f5)).booleanValue() || ((Boolean) this.a.a(l4.Z4)).booleanValue()) {
            JsonUtils.putAll(jSONObject, (Map<String, ?>) c);
            c = null;
        }
        a(c, jSONObject);
    }

    public class a extends z5 {
        public a(com.applovin.impl.sdk.network.a aVar, k kVar) {
            super(aVar, kVar);
        }

        public void a(String str, JSONObject jSONObject, int i) {
            x4.this.a(jSONObject);
        }

        public void a(String str, int i, String str2, JSONObject jSONObject) {
            n0.a(i, this.a);
        }
    }

    /* access modifiers changed from: private */
    public void a(JSONObject jSONObject) {
        JSONObject jSONObject2 = JsonUtils.getJSONObject(C3038OoooO.OooO(jSONObject, "results"), 0, new JSONObject());
        this.a.o0().a(l4.f, JsonUtils.getString(jSONObject2, "device_id", ""));
        this.a.o0().a(l4.j, JsonUtils.getString(jSONObject2, "device_token", ""));
        n0.a(jSONObject2, this.a);
    }

    private void a(Map map, JSONObject jSONObject) {
        a aVar = new a(com.applovin.impl.sdk.network.a.a(this.a).b(n0.b("2.0/device", this.a)).a(n0.a("2.0/device", this.a)).b(map).a(jSONObject).c(ko.f4878b).b(((Boolean) this.a.a(l4.m5)).booleanValue()).a((Object) new JSONObject()).a(((Integer) this.a.a(l4.R2)).intValue()).a(i4.a.a(((Integer) this.a.a(l4.X4)).intValue())).a(), this.a);
        aVar.c(l4.r0);
        aVar.b(l4.s0);
        this.a.q0().a((w4) aVar);
    }
}
