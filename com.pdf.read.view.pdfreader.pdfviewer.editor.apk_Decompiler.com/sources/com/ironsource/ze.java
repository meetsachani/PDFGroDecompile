package com.ironsource;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

public final class ze implements ve {
    @NotNull
    private final JSONObject a;

    public static final class a {
        @NotNull
        public static final a a = new a();

        /* renamed from: b  reason: collision with root package name */
        public static final boolean f5379b = false;
        private static final int c = af.SendEvent.b();
        public static final int d = 24;

        private a() {
        }

        public final int a() {
            return c;
        }
    }

    public ze(@Nullable JSONObject jSONObject) {
        this.a = jSONObject == null ? new JSONObject() : jSONObject;
    }

    public long a() {
        return ((long) this.a.optInt(e4.f, 24)) * 1000;
    }

    @NotNull
    public af b() {
        return af.f4617b.a(this.a.optInt("strategy", a.a.a()));
    }

    public boolean c() {
        return this.a.optBoolean(com.ironsource.mediationsdk.metadata.a.j, false);
    }
}
