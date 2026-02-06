package com.applovin.impl;

import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.mediation.MaxAdFormat;
import com.ironsource.uq;
import java.util.ArrayList;
import java.util.List;
import oOOO0O0O.o00oO0o.C3038OoooO;
import org.json.JSONArray;
import org.json.JSONObject;

public class v7 {
    private final m2 a;

    /* renamed from: b  reason: collision with root package name */
    private final p3 f3562b;
    private final List c;

    public v7(JSONObject jSONObject, MaxAdFormat maxAdFormat, v2 v2Var, k kVar) {
        JSONObject jSONObject2 = JsonUtils.getJSONObject(jSONObject, "bidder_placement", (JSONObject) null);
        if (jSONObject2 != null) {
            this.f3562b = new p3(jSONObject2, kVar);
        } else {
            this.f3562b = null;
        }
        this.a = new m2(JsonUtils.getString(jSONObject, "name", ""), JsonUtils.getString(jSONObject, "display_name", ""), jSONObject2 != null, v2Var);
        JSONArray OooO = C3038OoooO.OooO(jSONObject, uq.c);
        this.c = new ArrayList(OooO.length());
        for (int i = 0; i < OooO.length(); i++) {
            JSONObject jSONObject3 = JsonUtils.getJSONObject(OooO, i, (JSONObject) null);
            if (jSONObject3 != null) {
                this.c.add(new p3(jSONObject3, kVar));
            }
        }
    }

    public p3 a() {
        return this.f3562b;
    }

    public m2 b() {
        return this.a;
    }

    public List c() {
        return this.c;
    }

    public boolean d() {
        return this.f3562b != null;
    }
}
