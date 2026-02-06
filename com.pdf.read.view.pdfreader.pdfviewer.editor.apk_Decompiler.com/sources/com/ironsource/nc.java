package com.ironsource;

import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

public final class nc {
    @Nullable
    private final JSONObject a;

    public nc(@Nullable JSONObject jSONObject) {
        this.a = jSONObject;
    }

    @Nullable
    public final Boolean a(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "key");
        JSONObject jSONObject = this.a;
        Object opt = jSONObject != null ? jSONObject.opt(str) : null;
        if (opt instanceof Boolean) {
            return (Boolean) opt;
        }
        return null;
    }

    @Nullable
    public final Integer b(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "key");
        JSONObject jSONObject = this.a;
        Object opt = jSONObject != null ? jSONObject.opt(str) : null;
        if (opt instanceof Integer) {
            return (Integer) opt;
        }
        return null;
    }

    @Nullable
    public final String c(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "key");
        JSONObject jSONObject = this.a;
        Object opt = jSONObject != null ? jSONObject.opt(str) : null;
        if (opt instanceof String) {
            return (String) opt;
        }
        return null;
    }
}
