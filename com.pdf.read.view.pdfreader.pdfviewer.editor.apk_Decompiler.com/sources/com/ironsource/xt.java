package com.ironsource;

import com.ironsource.d9;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

public final class xt {
    @NotNull
    private yt a;

    public xt(@NotNull JSONObject jSONObject) {
        C8255OooO0o0.OooOOO0(jSONObject, "config");
        this.a = yt.f5366b.a(jSONObject.optInt(d9.a.t, yt.CurrentlyLoadedAds.b()));
    }

    @NotNull
    public final yt a() {
        return this.a;
    }
}
