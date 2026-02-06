package com.ironsource.mediationsdk.adunit.adapter.utility;

import com.ironsource.d9;
import com.ironsource.q9;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

public final class NativeAdProperties {
    @NotNull
    private final AdOptionsPosition adOptionsPosition;
    @NotNull
    private final AdOptionsPosition defaultAdOptionPosition = AdOptionsPosition.BOTTOM_LEFT;

    public NativeAdProperties(@NotNull JSONObject jSONObject) {
        C8255OooO0o0.OooOOO0(jSONObject, "config");
        this.adOptionsPosition = getAdOptionsPosition(jSONObject);
    }

    @NotNull
    public final AdOptionsPosition getAdOptionsPosition() {
        return this.adOptionsPosition;
    }

    private final AdOptionsPosition getAdOptionsPosition(JSONObject jSONObject) {
        String optString = jSONObject.optString(AdOptionsPosition.AD_OPTIONS_POSITION_KEY, this.defaultAdOptionPosition.toString());
        try {
            C8255OooO0o0.OooOO0o(optString, d9.h.L);
            return AdOptionsPosition.valueOf(optString);
        } catch (Exception e) {
            q9.d().a((Throwable) e);
            return this.defaultAdOptionPosition;
        }
    }
}
