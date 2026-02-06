package com.ironsource;

import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

public final class in {
    private final int a;

    /* renamed from: b  reason: collision with root package name */
    private final int f4843b;
    private final int c;
    private final boolean d;

    public in(@NotNull JSONObject jSONObject) {
        C8255OooO0o0.OooOOO0(jSONObject, "applicationLogger");
        this.a = jSONObject.optInt(jn.a, 3);
        this.f4843b = jSONObject.optInt(jn.f4861b, 3);
        this.c = jSONObject.optInt("console", 3);
        this.d = jSONObject.optBoolean(jn.d, false);
    }

    public final int a() {
        return this.c;
    }

    public final int b() {
        return this.f4843b;
    }

    public final int c() {
        return this.a;
    }

    public final boolean d() {
        return this.d;
    }
}
