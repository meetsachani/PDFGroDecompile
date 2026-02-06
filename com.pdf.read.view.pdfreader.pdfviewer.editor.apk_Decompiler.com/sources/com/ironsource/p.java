package com.ironsource;

import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

public final class p {
    @Nullable
    private final Boolean a;

    public p(@NotNull JSONObject jSONObject) {
        C8255OooO0o0.OooOOO0(jSONObject, "adFormatAuctionSettings");
        this.a = jSONObject.has("isLoadWhileShow") ? Boolean.valueOf(jSONObject.optBoolean("isLoadWhileShow")) : null;
    }

    @Nullable
    public final Boolean a() {
        return this.a;
    }
}
