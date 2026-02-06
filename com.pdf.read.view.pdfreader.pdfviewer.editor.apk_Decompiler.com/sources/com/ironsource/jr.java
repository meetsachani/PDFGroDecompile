package com.ironsource;

import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

public final class jr {
    @Nullable
    private final String a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private final Integer f4864b;

    public jr(@NotNull JSONObject jSONObject, @NotNull String str, @NotNull String str2) {
        C8255OooO0o0.OooOOO0(jSONObject, "features");
        C8255OooO0o0.OooOOO0(str, "nameKey");
        C8255OooO0o0.OooOOO0(str2, "amountKey");
        Integer num = null;
        this.a = jSONObject.has(str) ? jSONObject.getString(str) : null;
        this.f4864b = jSONObject.has(str2) ? Integer.valueOf(jSONObject.getInt(str2)) : num;
    }

    @Nullable
    public final Integer a() {
        return this.f4864b;
    }

    @Nullable
    public final String b() {
        return this.a;
    }
}
