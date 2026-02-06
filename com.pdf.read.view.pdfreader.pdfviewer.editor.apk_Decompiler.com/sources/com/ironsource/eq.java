package com.ironsource;

import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

public final class eq {
    @Nullable
    private final Boolean a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private final Integer f4741b;
    @NotNull
    private final o8 c;

    public eq(@NotNull JSONObject jSONObject) {
        C8255OooO0o0.OooOOO0(jSONObject, "features");
        Integer num = null;
        this.a = jSONObject.has("enabled") ? Boolean.valueOf(jSONObject.getBoolean("enabled")) : null;
        this.f4741b = jSONObject.has("numOfSeconds") ? Integer.valueOf(jSONObject.getInt("numOfSeconds")) : num;
        this.c = o8.Second;
    }

    @Nullable
    public final Boolean a() {
        return this.a;
    }

    @Nullable
    public final Integer b() {
        return this.f4741b;
    }

    @NotNull
    public final o8 c() {
        return this.c;
    }
}
