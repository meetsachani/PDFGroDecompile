package com.inmobi.unification.sdk.model.Initialization;

import androidx.annotation.Keep;
import com.inmobi.media.Ec;
import org.jetbrains.annotations.NotNull;

@Keep
public final class TimeoutConfigurations$NonABConfig {
    @NotNull
    private TimeoutConfigurations$AdNonABConfig audio = new TimeoutConfigurations$AdNonABConfig(Ec.defaultNonABAudioloadTimeout, Ec.defaultNonABAudioMuttTimeout, Ec.defaultNonABAudioRetryInterval, Ec.defaultNonABAudioMaxRetries);
    @NotNull
    private TimeoutConfigurations$AdNonABConfig banner = new TimeoutConfigurations$AdNonABConfig(Ec.defaultNonABBannerloadTimeout, Ec.defaultNonABBannerMuttTimeout, Ec.defaultNonABBannerRetryInterval, Ec.defaultNonABBannerMaxRetries);
    @NotNull

    /* renamed from: int  reason: not valid java name */
    private TimeoutConfigurations$AdNonABConfig f27int = new TimeoutConfigurations$AdNonABConfig(Ec.defaultNonABIntloadTimeout, Ec.defaultNonABIntMuttTimeout, Ec.defaultNonABIntRetryInterval, Ec.defaultNonABIntMaxRetries);
    @NotNull

    /* renamed from: native  reason: not valid java name */
    private TimeoutConfigurations$AdNonABConfig f28native = new TimeoutConfigurations$AdNonABConfig(Ec.defaultNonABNativeloadTimeout, Ec.defaultNonABNativeMuttTimeout, Ec.defaultNonABNativeRetryInterval, Ec.defaultNonABNativeMaxRetries);

    public TimeoutConfigurations$NonABConfig() {
        Ec.Companion.getClass();
    }

    @NotNull
    public final TimeoutConfigurations$AdNonABConfig getAudio() {
        return this.audio;
    }

    @NotNull
    public final TimeoutConfigurations$AdNonABConfig getBanner() {
        return this.banner;
    }

    @NotNull
    public final TimeoutConfigurations$AdNonABConfig getInterstitial() {
        return this.f27int;
    }

    @NotNull
    public final TimeoutConfigurations$AdNonABConfig getNative() {
        return this.f28native;
    }

    public final boolean isValid() {
        return this.banner.isValid() && this.f27int.isValid() && this.f28native.isValid() && this.audio.isValid();
    }
}
