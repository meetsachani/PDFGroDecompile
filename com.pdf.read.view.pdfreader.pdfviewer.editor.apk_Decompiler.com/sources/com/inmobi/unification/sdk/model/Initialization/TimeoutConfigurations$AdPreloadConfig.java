package com.inmobi.unification.sdk.model.Initialization;

import androidx.annotation.Keep;
import com.inmobi.media.Ec;
import com.ironsource.m5;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

@Keep
public final class TimeoutConfigurations$AdPreloadConfig {
    @NotNull
    private JSONObject loadRetryInterval;
    @NotNull
    private JSONObject loadTimeout;
    @NotNull
    private JSONObject maxLoadRetries;
    @NotNull
    private JSONObject muttTimeout;
    @NotNull
    private JSONObject preloadTimeout;

    public TimeoutConfigurations$AdPreloadConfig() {
        this.preloadTimeout = new JSONObject();
        this.muttTimeout = new JSONObject();
        this.loadTimeout = new JSONObject();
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
    public final JSONObject getPreloadTimeout() {
        return this.preloadTimeout;
    }

    @NotNull
    public final JSONObject getRetryInterval() {
        return this.loadRetryInterval;
    }

    public final boolean isValid() {
        Ec.Companion.getClass();
        return ((Boolean) Ec.validator.invoke(this.loadTimeout, 0)).booleanValue() && ((Boolean) Ec.validator.invoke(this.loadRetryInterval, 1)).booleanValue() && ((Boolean) Ec.validator.invoke(this.maxLoadRetries, 1)).booleanValue();
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public TimeoutConfigurations$AdPreloadConfig(@NotNull JSONObject jSONObject, @NotNull JSONObject jSONObject2, @NotNull JSONObject jSONObject3, @NotNull JSONObject jSONObject4, @NotNull JSONObject jSONObject5) {
        this();
        C8255OooO0o0.OooOOO0(jSONObject, "preloadTimeout");
        C8255OooO0o0.OooOOO0(jSONObject2, "muttTimeout");
        C8255OooO0o0.OooOOO0(jSONObject3, m5.t);
        C8255OooO0o0.OooOOO0(jSONObject4, "retryInterval");
        C8255OooO0o0.OooOOO0(jSONObject5, "maxRetries");
        this.preloadTimeout = jSONObject;
        this.muttTimeout = jSONObject2;
        this.loadTimeout = jSONObject3;
        this.loadRetryInterval = jSONObject4;
        this.maxLoadRetries = jSONObject5;
    }
}
