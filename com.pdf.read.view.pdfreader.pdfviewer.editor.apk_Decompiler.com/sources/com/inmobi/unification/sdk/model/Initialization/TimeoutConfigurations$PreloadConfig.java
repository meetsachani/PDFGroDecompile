package com.inmobi.unification.sdk.model.Initialization;

import androidx.annotation.Keep;
import com.inmobi.media.Ec;
import org.jetbrains.annotations.NotNull;

@Keep
public final class TimeoutConfigurations$PreloadConfig {
    @NotNull
    private TimeoutConfigurations$AdPreloadConfig audio = new TimeoutConfigurations$AdPreloadConfig(Ec.defaultPreloadAudioPreloadTimeout, Ec.defaultPreloadAudioMuttTimeout, Ec.defaultPreloadAudioloadTimeout, Ec.defaultPreloadAudioRetryInterval, Ec.defaultPreloadAudioMaxRetries);
    @NotNull
    private TimeoutConfigurations$AdPreloadConfig banner = new TimeoutConfigurations$AdPreloadConfig(Ec.defaultPreloadBannerPreloadTimeout, Ec.defaultPreloadBannerMuttTimeout, Ec.defaultPreloadBannerLoadTimeout, Ec.defaultPreloadBannerRetryInterval, Ec.defaultPreloadBannerMaxRetries);
    @NotNull

    /* renamed from: int  reason: not valid java name */
    private TimeoutConfigurations$AdPreloadConfig f29int = new TimeoutConfigurations$AdPreloadConfig(Ec.defaultPreloadIntPreloadTimeout, Ec.defaultPreloadIntMuttTimeout, Ec.defaultPreloadIntloadTimeout, Ec.defaultPreloadIntRetryInterval, Ec.defaultPreloadIntMaxRetries);
    @NotNull

    /* renamed from: native  reason: not valid java name */
    private TimeoutConfigurations$AdPreloadConfig f30native = new TimeoutConfigurations$AdPreloadConfig(Ec.defaultPreloadNativePreloadTimeout, Ec.defaultPreloadNativeMuttTimeout, Ec.defaultPreloadNativeloadTimeout, Ec.defaultPreloadNativeRetryInterval, Ec.defaultPreloadNativeMaxRetries);

    public TimeoutConfigurations$PreloadConfig() {
        Ec.Companion.getClass();
    }

    @NotNull
    public final TimeoutConfigurations$AdPreloadConfig getAudio() {
        return this.audio;
    }

    @NotNull
    public final TimeoutConfigurations$AdPreloadConfig getBanner() {
        return this.banner;
    }

    @NotNull
    public final TimeoutConfigurations$AdPreloadConfig getInterstitial() {
        return this.f29int;
    }

    @NotNull
    public final TimeoutConfigurations$AdPreloadConfig getNative() {
        return this.f30native;
    }

    public final boolean isValid() {
        return this.banner.isValid() && this.f29int.isValid() && this.f30native.isValid() && this.audio.isValid();
    }
}
