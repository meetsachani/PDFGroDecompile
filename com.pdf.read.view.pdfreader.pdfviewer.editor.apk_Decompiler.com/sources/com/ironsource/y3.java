package com.ironsource;

import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

public final class y3 {
    @NotNull
    private final in a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f5353b;
    @NotNull
    private final c4 c;
    @NotNull
    private final j4 d;
    @NotNull
    private final w3 e;

    public y3(@NotNull JSONObject jSONObject) {
        C8255OooO0o0.OooOOO0(jSONObject, "applicationConfigurations");
        JSONObject optJSONObject = jSONObject.optJSONObject(a4.a);
        this.a = new in(optJSONObject == null ? new JSONObject() : optJSONObject);
        this.f5353b = jSONObject.optBoolean(a4.g, false);
        JSONObject optJSONObject2 = jSONObject.optJSONObject(a4.h);
        this.c = new c4(optJSONObject2 == null ? new JSONObject() : optJSONObject2);
        JSONObject optJSONObject3 = jSONObject.optJSONObject("settings");
        this.d = new j4(optJSONObject3 == null ? new JSONObject() : optJSONObject3);
        JSONObject optJSONObject4 = jSONObject.optJSONObject(a4.f);
        this.e = new w3(optJSONObject4 == null ? new JSONObject() : optJSONObject4);
    }

    @NotNull
    public final w3 a() {
        return this.e;
    }

    @NotNull
    public final c4 b() {
        return this.c;
    }

    @NotNull
    public final j4 c() {
        return this.d;
    }

    public final boolean d() {
        return this.f5353b;
    }

    @NotNull
    public final in e() {
        return this.a;
    }
}
