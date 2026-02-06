package com.applovin.impl;

import com.applovin.impl.sdk.utils.JsonUtils;
import java.util.List;
import org.json.JSONObject;

public class x7 {
    private final String a;

    /* renamed from: b  reason: collision with root package name */
    private final String f3579b;
    private final List c;

    public x7(JSONObject jSONObject) {
        this.a = JsonUtils.getString(jSONObject, "user_type", "all");
        this.f3579b = JsonUtils.getString(jSONObject, "device_type", "all");
        this.c = JsonUtils.getStringList(jSONObject, "segments", (List<String>) null);
    }

    public String a() {
        return this.a;
    }

    public String b() {
        return this.f3579b;
    }

    public List c() {
        return this.c;
    }
}
