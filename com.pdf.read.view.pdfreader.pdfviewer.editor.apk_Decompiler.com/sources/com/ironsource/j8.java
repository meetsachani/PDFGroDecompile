package com.ironsource;

import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

public final class j8 {
    @Nullable
    private final Boolean a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private final Integer f4852b;
    @Nullable
    private final o8 c;

    public j8(@NotNull JSONObject jSONObject) {
        C8255OooO0o0.OooOOO0(jSONObject, "features");
        o8 o8Var = null;
        this.a = jSONObject.has("enabled") ? Boolean.valueOf(jSONObject.getBoolean("enabled")) : null;
        this.f4852b = jSONObject.has("maxImpressions") ? Integer.valueOf(jSONObject.getInt("maxImpressions")) : null;
        this.c = jSONObject.has("unit") ? o8.c.a(jSONObject.optString("unit")) : o8Var;
    }

    @Nullable
    public final Boolean a() {
        return this.a;
    }

    @Nullable
    public final Integer b() {
        return this.f4852b;
    }

    @Nullable
    public final o8 c() {
        return this.c;
    }
}
