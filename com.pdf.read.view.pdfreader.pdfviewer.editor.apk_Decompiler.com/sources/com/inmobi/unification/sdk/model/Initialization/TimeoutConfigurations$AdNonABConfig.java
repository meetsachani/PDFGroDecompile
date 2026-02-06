package com.inmobi.unification.sdk.model.Initialization;

import androidx.annotation.Keep;
import com.inmobi.media.Ec;
import com.ironsource.m5;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

@Keep
public final class TimeoutConfigurations$AdNonABConfig {
    @NotNull
    private JSONObject loadRetryInterval;
    @NotNull
    private JSONObject loadTimeout;
    @NotNull
    private JSONObject maxLoadRetries;
    @NotNull
    private JSONObject muttTimeout;

    public TimeoutConfigurations$AdNonABConfig() {
        this.loadTimeout = new JSONObject();
        this.muttTimeout = new JSONObject();
        this.loadRetryInterval = new JSONObject();
        this.maxLoadRetries = new JSONObject();
    }

    @NotNull
    public final JSONObject getLoadTimeout() {
        return this.loadTimeout;
    }

    @NotNull
    public final JSONObject getMaxRetries() {
        return this.maxLoadRetries;
    }

    @NotNull
    public final JSONObject getMuttTimeout() {
        return this.muttTimeout;
    }

    @NotNull
    public final JSONObject getRetryInterval() {
        return this.loadRetryInterval;
    }

    public final boolean isValid() {
        Ec.Companion.getClass();
        return ((Boolean) Ec.validator.invoke(this.muttTimeout, 0)).booleanValue() && ((Boolean) Ec.validator.invoke(this.loadTimeout, 0)).booleanValue() && ((Boolean) Ec.validator.invoke(this.loadRetryInterval, 1)).booleanValue() && ((Boolean) Ec.validator.invoke(this.maxLoadRetries, 1)).booleanValue();
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public TimeoutConfigurations$AdNonABConfig(@NotNull JSONObject jSONObject, @NotNull JSONObject jSONObject2, @NotNull JSONObject jSONObject3, @NotNull JSONObject jSONObject4) {
        this();
        C8255OooO0o0.OooOOO0(jSONObject, m5.t);
        C8255OooO0o0.OooOOO0(jSONObject2, "muttTimeout");
        C8255OooO0o0.OooOOO0(jSONObject3, "retryInterval");
        C8255OooO0o0.OooOOO0(jSONObject4, "maxRetries");
        this.loadTimeout = jSONObject;
        this.muttTimeout = jSONObject2;
        this.loadRetryInterval = jSONObject3;
        this.maxLoadRetries = jSONObject4;
    }
}
