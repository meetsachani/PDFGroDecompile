package com.ironsource.adapters.ironsource;

import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

public final class LoadAdData {
    @NotNull
    private final JSONObject localAdData;

    public LoadAdData() {
        this((JSONObject) null, 1, (C8263OyIbF7L6XB) null);
    }

    @Nullable
    public final String adUnitId() {
        String optString = this.localAdData.optString("adUnitId");
        C8255OooO0o0.OooOO0o(optString, "it");
        if (optString.length() > 0) {
            return optString;
        }
        return null;
    }

    public final boolean isMultipleAdObjectsFlow() {
        return this.localAdData.optBoolean("isMultipleAdUnits", false);
    }

    public LoadAdData(@Nullable JSONObject jSONObject) {
        this.localAdData = jSONObject == null ? new JSONObject() : jSONObject;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ LoadAdData(JSONObject jSONObject, int i, C8263OyIbF7L6XB oyIbF7L6XB) {
        this((i & 1) != 0 ? null : jSONObject);
    }
}
