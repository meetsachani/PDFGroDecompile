package com.inmobi.unification.sdk.model.Initialization;

import androidx.annotation.Keep;
import org.jetbrains.annotations.NotNull;

@Keep
public final class TimeoutConfigurations$MediationConfig {
    @NotNull
    private TimeoutConfigurations$ABConfig ab = new TimeoutConfigurations$ABConfig();
    @NotNull
    private TimeoutConfigurations$NonABConfig nonAb = new TimeoutConfigurations$NonABConfig();
    @NotNull
    private TimeoutConfigurations$PreloadConfig preload = new TimeoutConfigurations$PreloadConfig();

    @NotNull
    public final TimeoutConfigurations$ABConfig getABConfig() {
        return this.ab;
    }

    @NotNull
    public final TimeoutConfigurations$NonABConfig getNonABConfig() {
        return this.nonAb;
    }

    @NotNull
    public final TimeoutConfigurations$PreloadConfig getPreloadConfig() {
        return this.preload;
    }

    public final boolean isValid() {
        return this.ab.isValid() && this.nonAb.isValid() && this.preload.isValid();
    }
}
