package com.applovin.impl;

import android.content.Context;
import com.applovin.impl.i4;
import com.applovin.impl.m0;
import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.u;
import com.applovin.sdk.AppLovinSdk;
import com.applovin.sdk.AppLovinSdkUtils;
import com.applovin.sdk.AppLovinWebViewActivity;
import com.ironsource.ko;
import com.ironsource.ne;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

public class k5 extends w4 {
    /* access modifiers changed from: private */
    public final m0.e g;

    public k5(m0.e eVar, k kVar) {
        super("TaskFetchMediationDebuggerInfo", kVar, true);
        this.g = eVar;
    }

    public Map e() {
        HashMap hashMap = new HashMap();
        hashMap.put("sdk_version", AppLovinSdk.VERSION);
        if (!((Boolean) this.a.a(l4.L4)).booleanValue()) {
            hashMap.put(AppLovinWebViewActivity.INTENT_EXTRA_KEY_SDK_KEY, this.a.i0());
        }
        Map D = this.a.B().D();
        hashMap.put("package_name", String.valueOf(D.get("package_name")));
        hashMap.put("app_version", String.valueOf(D.get("app_version")));
        Map L = this.a.B().L();
        hashMap.put(ne.G, String.valueOf(L.get(ne.G)));
        hashMap.put(ne.E, String.valueOf(L.get(ne.E)));
        return hashMap;
    }

    public void run() {
        Map e = e();
        JSONObject a2 = a(a());
        if (((Boolean) this.a.a(l4.c5)).booleanValue() || ((Boolean) this.a.a(l4.Z4)).booleanValue()) {
            JsonUtils.putAll(a2, (Map<String, ?>) e);
            e = null;
        }
        a aVar = new a(com.applovin.impl.sdk.network.a.a(this.a).c(ko.f4878b).b(b3.i(this.a)).a(b3.h(this.a)).b(e).a(a2).a((Object) new JSONObject()).c(((Long) this.a.a(g3.Q6)).intValue()).a(i4.a.a(((Integer) this.a.a(l4.S4)).intValue())).a(), this.a, d());
        aVar.c(g3.M6);
        aVar.b(g3.N6);
        this.a.q0().a((w4) aVar);
    }

    public class a extends z5 {
        public a(com.applovin.impl.sdk.network.a aVar, k kVar, boolean z) {
            super(aVar, kVar, z);
        }

        public void a(String str, JSONObject jSONObject, int i) {
            k5.this.g.a(str, jSONObject, i);
        }

        public void a(String str, int i, String str2, JSONObject jSONObject) {
            k5.this.g.a(str, i, str2, jSONObject);
        }
    }

    private JSONObject a(Context context) {
        JSONObject jSONObject = new JSONObject();
        JsonUtils.putJsonArrayIfValid(jSONObject, "installed_mediation_adapters", l3.b(this.a));
        JsonUtils.putBoolean(jSONObject, "is_tablet", AppLovinSdkUtils.isTablet(context));
        u.a f = this.a.B().f();
        JsonUtils.putStringIfValid(jSONObject, "dnt_code", f.b().b());
        JsonUtils.putStringIfValid(jSONObject, "idfa", f.a());
        Map k0 = this.a.k0();
        if (!CollectionUtils.isEmpty(k0)) {
            JsonUtils.putJSONObject(jSONObject, "segments", new JSONObject(k0));
        }
        return jSONObject;
    }
}
