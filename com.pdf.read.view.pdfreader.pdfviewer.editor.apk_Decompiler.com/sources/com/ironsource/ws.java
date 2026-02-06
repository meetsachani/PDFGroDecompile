package com.ironsource;

import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

public final class ws {
    @NotNull
    private final qt a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final br f5328b;
    @NotNull
    private final dr c;
    @NotNull
    private final v8 d;
    @NotNull
    private final nc e;

    public ws(@NotNull qt qtVar) {
        C8255OooO0o0.OooOOO0(qtVar, "fullResponse");
        this.a = qtVar;
        JSONObject optJSONObject = qtVar.i().optJSONObject(xs.a);
        this.f5328b = new br(optJSONObject == null ? new JSONObject() : optJSONObject);
        JSONObject optJSONObject2 = qtVar.i().optJSONObject(xs.f5349b);
        this.c = new dr(optJSONObject2 == null ? new JSONObject() : optJSONObject2);
        JSONObject optJSONObject3 = qtVar.i().optJSONObject("configurations");
        this.d = new v8(optJSONObject3 == null ? new JSONObject() : optJSONObject3);
        JSONObject optJSONObject4 = qtVar.i().optJSONObject(xs.d);
        this.e = new nc(optJSONObject4 == null ? new JSONObject() : optJSONObject4);
    }

    @NotNull
    public final v8 a() {
        return this.d;
    }

    @NotNull
    public final nc b() {
        return this.e;
    }

    @NotNull
    public final qt c() {
        return this.a;
    }

    @NotNull
    public final br d() {
        return this.f5328b;
    }

    @NotNull
    public final dr e() {
        return this.c;
    }
}
