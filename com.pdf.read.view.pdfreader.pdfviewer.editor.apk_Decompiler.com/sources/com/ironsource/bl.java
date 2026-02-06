package com.ironsource;

import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

public final class bl implements pt<JSONObject> {
    @NotNull
    private final pt<String> a;

    public bl(@NotNull pt<String> ptVar) {
        C8255OooO0o0.OooOOO0(ptVar, "serverResponse");
        this.a = ptVar;
    }

    @NotNull
    /* renamed from: b */
    public JSONObject a() {
        return new JSONObject(this.a.a());
    }
}
