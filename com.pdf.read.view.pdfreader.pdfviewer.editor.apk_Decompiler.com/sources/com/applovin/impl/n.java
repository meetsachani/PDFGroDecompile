package com.applovin.impl;

import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.mediation.MaxAdFormat;
import com.ironsource.mediationsdk.d;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import oOOO0O0O.o00oO0o.C3038OoooO;
import org.json.JSONArray;
import org.json.JSONObject;

public class n {
    private final String a;

    /* renamed from: b  reason: collision with root package name */
    private final String f3407b;
    private final x7 c;
    private final List d;
    private final List e;
    private boolean f = false;

    public n(JSONObject jSONObject, Map map, MaxAdFormat maxAdFormat, k kVar) {
        this.a = JsonUtils.getString(jSONObject, "name", "");
        this.f3407b = JsonUtils.getString(jSONObject, "experiment", (String) null);
        this.c = a(jSONObject);
        JSONObject jSONObject2 = jSONObject;
        Map map2 = map;
        MaxAdFormat maxAdFormat2 = maxAdFormat;
        k kVar2 = kVar;
        this.d = a("bidders", jSONObject2, map2, maxAdFormat2, kVar2);
        this.e = a(d.h, jSONObject2, map2, maxAdFormat2, kVar2);
    }

    public List a() {
        return this.d;
    }

    public String b() {
        return this.f3407b;
    }

    public String c() {
        return this.a;
    }

    public x7 d() {
        return this.c;
    }

    public List e() {
        return this.e;
    }

    public boolean f() {
        return this.f;
    }

    private x7 a(JSONObject jSONObject) {
        return new x7(JsonUtils.getJSONObject(jSONObject, "targeting"));
    }

    private List a(String str, JSONObject jSONObject, Map map, MaxAdFormat maxAdFormat, k kVar) {
        v2 v2Var;
        ArrayList arrayList = new ArrayList();
        JSONArray OooO = C3038OoooO.OooO(jSONObject, str);
        for (int i = 0; i < OooO.length(); i++) {
            JSONObject jSONObject2 = JsonUtils.getJSONObject(OooO, i, (JSONObject) null);
            if (!(jSONObject2 == null || (v2Var = (v2) map.get(JsonUtils.getString(jSONObject2, "adapter_class", ""))) == null)) {
                if (v2Var.D()) {
                    this.f = true;
                }
                arrayList.add(new v7(jSONObject2, maxAdFormat, v2Var, kVar));
            }
        }
        return arrayList;
    }
}
