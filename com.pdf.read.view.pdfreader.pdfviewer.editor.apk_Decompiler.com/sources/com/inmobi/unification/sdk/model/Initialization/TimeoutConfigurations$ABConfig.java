package com.inmobi.unification.sdk.model.Initialization;

import androidx.annotation.Keep;
import com.inmobi.media.Ec;
import org.jetbrains.annotations.NotNull;

@Keep
public final class TimeoutConfigurations$ABConfig {
    @NotNull
    private TimeoutConfigurations$AdABConfig audio = new TimeoutConfigurations$AdABConfig(Ec.defaultABAudioloadTimeout, Ec.defaultABAudioRetryInterval, Ec.defaultABAudioMaxRetries);
    @NotNull
    private TimeoutConfigurations$AdABConfig banner = new TimeoutConfigurations$AdABConfig(Ec.defaultABBannerloadTimeout, Ec.defaultABBannerRetryInterval, Ec.defaultABBannerMaxRetries);
    @NotNull

    /* renamed from: int  reason: not valid java name */
    private TimeoutConfigurations$AdABConfig f25int = new TimeoutConfigurations$AdABConfig(Ec.defaultABIntloadTimeout, Ec.defaultABIntRetryInterval, Ec.defaultABIntMaxRetries);
    @NotNull

    /* renamed from: native  reason: not valid java name */
    private TimeoutConfigurations$AdABConfig f26native = new TimeoutConfigurations$AdABConfig(Ec.defaultABNativeloadTimeout, Ec.defaultABNativeRetryInterval, Ec.defaultABNativeMaxRetries);

    public TimeoutConfigurations$ABConfig() {
        Ec.Companion.getClass();
    }

    @NotNull
    public final TimeoutConfigurations$AdABConfig getAudio() {
        return this.audio;
    }

    @NotNull
    public final TimeoutConfigurations$AdABConfig getBanner() {
        return this.banner;
    }

    @NotNull
    public final TimeoutConfigurations$AdABConfig getInterstitial() {
        return this.f25int;
    }

    @NotNull
    public final TimeoutConfigurations$AdABConfig getNative() {
        return this.f26native;
    }

    public final boolean isValid() {
        return this.banner.isValid() && this.f25int.isValid() && this.f26native.isValid() && this.audio.isValid();
    }
}
