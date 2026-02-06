package com.applovin.impl;

import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.utils.JsonUtils;
import org.json.JSONObject;

public class p3 {
    private final String a;

    /* renamed from: b  reason: collision with root package name */
    private final String f3425b;

    public p3(JSONObject jSONObject, k kVar) {
        this.a = JsonUtils.getString(jSONObject, "id", "");
        this.f3425b = JsonUtils.getString(jSONObject, "price", (String) null);
    }

    public String a() {
        return this.a;
    }

    public String b() {
        return this.f3425b;
    }
}
