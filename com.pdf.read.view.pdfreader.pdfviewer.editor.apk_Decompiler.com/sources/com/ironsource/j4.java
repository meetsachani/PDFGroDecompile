package com.ironsource;

import com.ironsource.d9;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

public final class j4 {
    @NotNull
    private final JSONObject a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f4849b;
    @NotNull
    private final String c;
    private final boolean d;
    private final boolean e;
    private final int f;
    private final boolean g;
    private final boolean h;
    private final int i;
    private final boolean j;
    private final boolean k;
    @Nullable
    private final JSONObject l;

    public j4(@NotNull JSONObject jSONObject) {
        C8255OooO0o0.OooOOO0(jSONObject, "config");
        this.a = jSONObject;
        this.f4849b = jSONObject.optBoolean("isExternalArmEventsEnabled", true);
        String optString = jSONObject.optString("externalArmEventsUrl", qc.j);
        C8255OooO0o0.OooOO0o(optString, "config.optString(EXTERNA…AL_EVENTS_IMPRESSION_URL)");
        this.c = optString;
        this.d = jSONObject.optBoolean(ne.b1, true);
        this.e = jSONObject.optBoolean("radvid", false);
        this.f = jSONObject.optInt("uaeh", 0);
        this.g = jSONObject.optBoolean("sharedThreadPool", false);
        this.h = jSONObject.optBoolean("sharedThreadPoolADP", true);
        this.i = jSONObject.optInt(ne.R0, -1);
        this.j = jSONObject.optBoolean("axal", false);
        this.k = jSONObject.optBoolean("psrt", false);
        this.l = jSONObject.optJSONObject(d9.a.c);
    }

    public static /* synthetic */ j4 a(j4 j4Var, JSONObject jSONObject, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            jSONObject = j4Var.a;
        }
        return j4Var.a(jSONObject);
    }

    public final int b() {
        return this.i;
    }

    @Nullable
    public final JSONObject c() {
        return this.l;
    }

    @NotNull
    public final String d() {
        return this.c;
    }

    public final boolean e() {
        return this.k;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof j4) && C8255OooO0o0.OooO0o(this.a, ((j4) obj).a);
    }

    public final boolean f() {
        return this.e;
    }

    public final boolean g() {
        return this.d;
    }

    public final boolean h() {
        return this.g;
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    public final boolean i() {
        return this.h;
    }

    public final int j() {
        return this.f;
    }

    public final boolean k() {
        return this.j;
    }

    public final boolean l() {
        return this.f4849b;
    }

    @NotNull
    public String toString() {
        return "ApplicationGeneralSettings(config=" + this.a + ')';
    }

    @NotNull
    public final j4 a(@NotNull JSONObject jSONObject) {
        C8255OooO0o0.OooOOO0(jSONObject, "config");
        return new j4(jSONObject);
    }

    private final JSONObject a() {
        return this.a;
    }
}
