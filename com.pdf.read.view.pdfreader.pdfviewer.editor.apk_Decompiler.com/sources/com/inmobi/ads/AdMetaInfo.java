package com.inmobi.ads;

import com.inmobi.media.C6067x0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

public final class AdMetaInfo {
    public final String a;

    /* renamed from: b  reason: collision with root package name */
    public final JSONObject f4314b;

    public AdMetaInfo(@NotNull String str, @Nullable JSONObject jSONObject) {
        C8255OooO0o0.OooOOO0(str, "creativeID");
        this.a = str;
        this.f4314b = jSONObject;
    }

    public final double getBid() {
        JSONObject jSONObject = this.f4314b;
        if (jSONObject != null) {
            return jSONObject.optDouble(C6067x0.BUYER_PRICE);
        }
        return 0.0d;
    }

    @NotNull
    public final JSONObject getBidInfo() {
        JSONObject jSONObject = this.f4314b;
        return jSONObject == null ? new JSONObject() : jSONObject;
    }

    @Nullable
    public final String getBidKeyword() {
        JSONObject jSONObject = this.f4314b;
        if (jSONObject != null) {
            return jSONObject.optString("bidKeyword");
        }
        return null;
    }

    @NotNull
    public final String getCreativeID() {
        return this.a;
    }
}
