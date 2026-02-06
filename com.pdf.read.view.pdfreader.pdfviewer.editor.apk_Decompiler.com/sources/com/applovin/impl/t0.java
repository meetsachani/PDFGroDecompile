package com.applovin.impl;

import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.utils.JsonUtils;
import java.util.Map;
import org.json.JSONObject;

public class t0 extends q0 {
    private Map c;

    public t0(JSONObject jSONObject, k kVar) {
        super(jSONObject, kVar);
    }

    public Map d() {
        return this.c;
    }

    public String e() {
        return JsonUtils.getString(this.f3440b, "name", (String) null);
    }

    public String toString() {
        return "ConsentFlowState{id=" + b() + ", type=" + c() + ", name=" + e() + "}";
    }
}
