package com.ironsource;

import com.ironsource.d9;
import org.json.JSONObject;

public class vu {
    private final JSONObject a;

    public vu(JSONObject jSONObject) {
        this.a = jSONObject == null ? new JSONObject() : jSONObject;
    }

    public boolean a() {
        return this.a.optBoolean("uxt", false);
    }

    public boolean b() {
        return this.a.optBoolean(d9.a.o, false);
    }

    public boolean c() {
        return this.a.optBoolean(d9.a.p, false);
    }

    public boolean d() {
        return this.a.optBoolean(d9.a.l, false);
    }

    public boolean e() {
        return this.a.optBoolean(d9.a.n, false);
    }
}
