package com.ironsource;

import com.ironsource.d9;
import com.ironsource.kh;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

public final class lh implements kh, kh.a {
    @NotNull
    private JSONObject a = new JSONObject();
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private JSONObject f4893b = new JSONObject();
    @NotNull
    private JSONObject c = new JSONObject();

    private final Object e(String str) {
        JSONObject jSONObject;
        if (this.c.has(str)) {
            jSONObject = this.c;
        } else if (this.f4893b.has(str)) {
            jSONObject = this.f4893b;
        } else if (!this.a.has(str)) {
            return null;
        } else {
            jSONObject = this.a;
        }
        return jSONObject.get(str);
    }

    @Nullable
    public JSONObject a(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "configKey");
        Object e = e(str);
        if (e instanceof JSONObject) {
            return (JSONObject) e;
        }
        return null;
    }

    @Nullable
    public Integer b(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "configKey");
        Object e = e(str);
        if (e instanceof Integer) {
            return (Integer) e;
        }
        return null;
    }

    @Nullable
    public Boolean c(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "configKey");
        Object e = e(str);
        if (e instanceof Boolean) {
            return (Boolean) e;
        }
        return null;
    }

    @Nullable
    public String d(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "configKey");
        Object e = e(str);
        if (e instanceof String) {
            return (String) e;
        }
        return null;
    }

    public void a(@NotNull JSONObject jSONObject) {
        C8255OooO0o0.OooOOO0(jSONObject, "controllerConfig");
        this.a = jSONObject;
        JSONObject optJSONObject = jSONObject.optJSONObject(d9.a.f4688b);
        if (optJSONObject == null) {
            optJSONObject = new JSONObject();
        }
        this.f4893b = optJSONObject;
        JSONObject optJSONObject2 = this.a.optJSONObject(d9.a.c);
        if (optJSONObject2 == null) {
            optJSONObject2 = new JSONObject();
        }
        this.c = optJSONObject2;
    }
}
