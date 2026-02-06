package com.ironsource;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

public final class r8 implements uc {
    @NotNull
    private final JSONObject a;

    public static final class a {
        @NotNull
        public static final a a = new a();

        /* renamed from: b  reason: collision with root package name */
        public static final boolean f5095b = false;

        private a() {
        }
    }

    public r8(@Nullable JSONObject jSONObject) {
        this.a = jSONObject == null ? new JSONObject() : jSONObject;
    }

    public boolean c() {
        return this.a.optBoolean("clickCheck", false);
    }
}
