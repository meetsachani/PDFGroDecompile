package com.inmobi.media;

import com.inmobi.unification.sdk.model.Initialization.TimeoutConfigurations$MediationConfig;
import java.io.Serializable;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

public final class Ec implements Serializable {
    private static final int APPLOVIN_AB_DEFAULT_AUDIO_LOAD_TIMEOUT = 9500;
    private static final int APPLOVIN_AB_DEFAULT_AUDIO_MAX_RETRIES = 3;
    private static final int APPLOVIN_AB_DEFAULT_AUDIO_RETRY_INTERVAL = 1000;
    private static final int APPLOVIN_AB_DEFAULT_BANNER_LOAD_TIMEOUT = 9500;
    private static final int APPLOVIN_AB_DEFAULT_BANNER_MAX_RETRIES = 3;
    private static final int APPLOVIN_AB_DEFAULT_BANNER_RETRY_INTERVAL = 1000;
    private static final int APPLOVIN_AB_DEFAULT_INTERSTITIAL_LOAD_TIMEOUT = 29500;
    private static final int APPLOVIN_AB_DEFAULT_INTERSTITIAL_MAX_RETRIES = 3;
    private static final int APPLOVIN_AB_DEFAULT_INTERSTITIAL_RETRY_INTERVAL = 1000;
    private static final int APPLOVIN_AB_DEFAULT_NATIVE_LOAD_TIMEOUT = 14500;
    private static final int APPLOVIN_AB_DEFAULT_NATIVE_MAX_RETRIES = 3;
    private static final int APPLOVIN_AB_DEFAULT_NATIVE_RETRY_INTERVAL = 1000;
    @NotNull
    private static final String APPLOVIN_KEY = "c_applovin";
    private static final int APPLOVIN_NONAB_DEFAULT_AUDIO_LOAD_TIMEOUT = 9500;
    private static final int APPLOVIN_NONAB_DEFAULT_AUDIO_MAX_RETRIES = 3;
    private static final int APPLOVIN_NONAB_DEFAULT_AUDIO_MUTT_TIMEOUT = 9500;
    private static final int APPLOVIN_NONAB_DEFAULT_AUDIO_RETRY_INTERVAL = 1000;
    private static final int APPLOVIN_NONAB_DEFAULT_BANNER_LOAD_TIMEOUT = 9500;
    private static final int APPLOVIN_NONAB_DEFAULT_BANNER_MAX_RETRIES = 3;
    private static final int APPLOVIN_NONAB_DEFAULT_BANNER_MUTT_TIMEOUT = 9500;
    private static final int APPLOVIN_NONAB_DEFAULT_BANNER_RETRY_INTERVAL = 1000;
    private static final int APPLOVIN_NONAB_DEFAULT_INTERSTITIAL_LOAD_TIMEOUT = 14500;
    private static final int APPLOVIN_NONAB_DEFAULT_INTERSTITIAL_MAX_RETRIES = 3;
    private static final int APPLOVIN_NONAB_DEFAULT_INTERSTITIAL_MUTT_TIMEOUT = 14500;
    private static final int APPLOVIN_NONAB_DEFAULT_INTERSTITIAL_RETRY_INTERVAL = 1000;
    private static final int APPLOVIN_NONAB_DEFAULT_NATIVE_LOAD_TIMEOUT = 14500;
    private static final int APPLOVIN_NONAB_DEFAULT_NATIVE_MAX_RETRIES = 3;
    private static final int APPLOVIN_NONAB_DEFAULT_NATIVE_MUTT_TIMEOUT = 14500;
    private static final int APPLOVIN_NONAB_DEFAULT_NATIVE_RETRY_INTERVAL = 1000;
    @NotNull
    public static final Cc Companion = new Cc();
    private static final int DEFAULT_AB_AUDIO_LOAD_TIMEOUT = 14500;
    private static final int DEFAULT_AB_BANNER_LOAD_TIMEOUT = 14500;
    private static final int DEFAULT_AB_INTERSTITIAL_LOAD_TIMEOUT = 29500;
    private static final int DEFAULT_AB_NATIVE_LOAD_TIMEOUT = 14500;
    @NotNull
    private static final String DEFAULT_KEY = "default";
    private static final int DEFAULT_MAX_RETRIES = 3;
    private static final int DEFAULT_NONAB_AUDIO_LOAD_TIMEOUT = 29500;
    private static final int DEFAULT_NONAB_AUDIO_MUTT_TIMEOUT = 29500;
    private static final int DEFAULT_NONAB_BANNER_LOAD_TIMEOUT = 29500;
    private static final int DEFAULT_NONAB_BANNER_MUTT_TIMEOUT = 29500;
    private static final int DEFAULT_NONAB_INTERSTITIAL_LOAD_TIMEOUT = 29500;
    private static final int DEFAULT_NONAB_INTERSTITIAL_MUTT_TIMEOUT = 29500;
    private static final int DEFAULT_NONAB_NATIVE_LOAD_TIMEOUT = 29500;
    private static final int DEFAULT_NONAB_NATIVE_MUTT_TIMEOUT = 29500;
    private static final int DEFAULT_RETRY_INTERVAL = 1000;
    public static final int DEFAULT_TIMEOUT = 15000;
    /* access modifiers changed from: private */
    @NotNull
    public static final JSONObject defaultABAudioMaxRetries = Ac.a(DEFAULT_KEY, 3, APPLOVIN_KEY, 3);
    /* access modifiers changed from: private */
    @NotNull
    public static final JSONObject defaultABAudioRetryInterval = Ac.a(DEFAULT_KEY, 1000, APPLOVIN_KEY, 1000);
    /* access modifiers changed from: private */
    @NotNull
    public static final JSONObject defaultABAudioloadTimeout = Ac.a(DEFAULT_KEY, 14500, APPLOVIN_KEY, 9500);
    /* access modifiers changed from: private */
    @NotNull
    public static final JSONObject defaultABBannerMaxRetries = Ac.a(DEFAULT_KEY, 3, APPLOVIN_KEY, 3);
    /* access modifiers changed from: private */
    @NotNull
    public static final JSONObject defaultABBannerRetryInterval = Ac.a(DEFAULT_KEY, 1000, APPLOVIN_KEY, 1000);
    /* access modifiers changed from: private */
    @NotNull
    public static final JSONObject defaultABBannerloadTimeout = Ac.a(DEFAULT_KEY, 14500, APPLOVIN_KEY, 9500);
    /* access modifiers changed from: private */
    @NotNull
    public static final JSONObject defaultABIntMaxRetries = Ac.a(DEFAULT_KEY, 3, APPLOVIN_KEY, 3);
    /* access modifiers changed from: private */
    @NotNull
    public static final JSONObject defaultABIntRetryInterval = Ac.a(DEFAULT_KEY, 1000, APPLOVIN_KEY, 1000);
    /* access modifiers changed from: private */
    @NotNull
    public static final JSONObject defaultABIntloadTimeout = Ac.a(DEFAULT_KEY, 29500, APPLOVIN_KEY, 29500);
    /* access modifiers changed from: private */
    @NotNull
    public static final JSONObject defaultABNativeMaxRetries = Ac.a(DEFAULT_KEY, 3, APPLOVIN_KEY, 3);
    /* access modifiers changed from: private */
    @NotNull
    public static final JSONObject defaultABNativeRetryInterval = Ac.a(DEFAULT_KEY, 1000, APPLOVIN_KEY, 1000);
    /* access modifiers changed from: private */
    @NotNull
    public static final JSONObject defaultABNativeloadTimeout = Ac.a(DEFAULT_KEY, 14500, APPLOVIN_KEY, 14500);
    /* access modifiers changed from: private */
    @NotNull
    public static final JSONObject defaultNonABAudioMaxRetries = Ac.a(DEFAULT_KEY, 3, APPLOVIN_KEY, 3);
    /* access modifiers changed from: private */
    @NotNull
    public static final JSONObject defaultNonABAudioMuttTimeout = Ac.a(DEFAULT_KEY, 29500, APPLOVIN_KEY, 9500);
    /* access modifiers changed from: private */
    @NotNull
    public static final JSONObject defaultNonABAudioRetryInterval = Ac.a(DEFAULT_KEY, 1000, APPLOVIN_KEY, 1000);
    /* access modifiers changed from: private */
    @NotNull
    public static final JSONObject defaultNonABAudioloadTimeout = Ac.a(DEFAULT_KEY, 29500, APPLOVIN_KEY, 9500);
    /* access modifiers changed from: private */
    @NotNull
    public static final JSONObject defaultNonABBannerMaxRetries = Ac.a(DEFAULT_KEY, 3, APPLOVIN_KEY, 3);
    /* access modifiers changed from: private */
    @NotNull
    public static final JSONObject defaultNonABBannerMuttTimeout = Ac.a(DEFAULT_KEY, 29500, APPLOVIN_KEY, 9500);
    /* access modifiers changed from: private */
    @NotNull
    public static final JSONObject defaultNonABBannerRetryInterval = Ac.a(DEFAULT_KEY, 1000, APPLOVIN_KEY, 1000);
    /* access modifiers changed from: private */
    @NotNull
    public static final JSONObject defaultNonABBannerloadTimeout = Ac.a(DEFAULT_KEY, 29500, APPLOVIN_KEY, 9500);
    /* access modifiers changed from: private */
    @NotNull
    public static final JSONObject defaultNonABIntMaxRetries = Ac.a(DEFAULT_KEY, 3, APPLOVIN_KEY, 3);
    /* access modifiers changed from: private */
    @NotNull
    public static final JSONObject defaultNonABIntMuttTimeout = Ac.a(DEFAULT_KEY, 29500, APPLOVIN_KEY, 14500);
    /* access modifiers changed from: private */
    @NotNull
    public static final JSONObject defaultNonABIntRetryInterval = Ac.a(DEFAULT_KEY, 1000, APPLOVIN_KEY, 1000);
    /* access modifiers changed from: private */
    @NotNull
    public static final JSONObject defaultNonABIntloadTimeout = Ac.a(DEFAULT_KEY, 29500, APPLOVIN_KEY, 14500);
    /* access modifiers changed from: private */
    @NotNull
    public static final JSONObject defaultNonABNativeMaxRetries = Ac.a(DEFAULT_KEY, 3, APPLOVIN_KEY, 3);
    /* access modifiers changed from: private */
    @NotNull
    public static final JSONObject defaultNonABNativeMuttTimeout = Ac.a(DEFAULT_KEY, 29500, APPLOVIN_KEY, 14500);
    /* access modifiers changed from: private */
    @NotNull
    public static final JSONObject defaultNonABNativeRetryInterval = Ac.a(DEFAULT_KEY, 1000, APPLOVIN_KEY, 1000);
    /* access modifiers changed from: private */
    @NotNull
    public static final JSONObject defaultNonABNativeloadTimeout = Ac.a(DEFAULT_KEY, 29500, APPLOVIN_KEY, 14500);
    /* access modifiers changed from: private */
    @NotNull
    public static final JSONObject defaultPreloadAudioMaxRetries = C6107zc.a(DEFAULT_KEY, 3);
    /* access modifiers changed from: private */
    @NotNull
    public static final JSONObject defaultPreloadAudioMuttTimeout = C6107zc.a(DEFAULT_KEY, 29500);
    /* access modifiers changed from: private */
    @NotNull
    public static final JSONObject defaultPreloadAudioPreloadTimeout = C6107zc.a(DEFAULT_KEY, 29500);
    /* access modifiers changed from: private */
    @NotNull
    public static final JSONObject defaultPreloadAudioRetryInterval = C6107zc.a(DEFAULT_KEY, 1000);
    /* access modifiers changed from: private */
    @NotNull
    public static final JSONObject defaultPreloadAudioloadTimeout = C6107zc.a(DEFAULT_KEY, 14500);
    /* access modifiers changed from: private */
    @NotNull
    public static final JSONObject defaultPreloadBannerLoadTimeout = C6107zc.a(DEFAULT_KEY, 14500);
    /* access modifiers changed from: private */
    @NotNull
    public static final JSONObject defaultPreloadBannerMaxRetries = C6107zc.a(DEFAULT_KEY, 3);
    /* access modifiers changed from: private */
    @NotNull
    public static final JSONObject defaultPreloadBannerMuttTimeout = C6107zc.a(DEFAULT_KEY, 29500);
    /* access modifiers changed from: private */
    @NotNull
    public static final JSONObject defaultPreloadBannerPreloadTimeout = C6107zc.a(DEFAULT_KEY, 29500);
    /* access modifiers changed from: private */
    @NotNull
    public static final JSONObject defaultPreloadBannerRetryInterval = C6107zc.a(DEFAULT_KEY, 1000);
    /* access modifiers changed from: private */
    @NotNull
    public static final JSONObject defaultPreloadIntMaxRetries = C6107zc.a(DEFAULT_KEY, 3);
    /* access modifiers changed from: private */
    @NotNull
    public static final JSONObject defaultPreloadIntMuttTimeout = C6107zc.a(DEFAULT_KEY, 29500);
    /* access modifiers changed from: private */
    @NotNull
    public static final JSONObject defaultPreloadIntPreloadTimeout = C6107zc.a(DEFAULT_KEY, 29500);
    /* access modifiers changed from: private */
    @NotNull
    public static final JSONObject defaultPreloadIntRetryInterval = C6107zc.a(DEFAULT_KEY, 1000);
    /* access modifiers changed from: private */
    @NotNull
    public static final JSONObject defaultPreloadIntloadTimeout = C6107zc.a(DEFAULT_KEY, 29500);
    /* access modifiers changed from: private */
    @NotNull
    public static final JSONObject defaultPreloadNativeMaxRetries = C6107zc.a(DEFAULT_KEY, 3);
    /* access modifiers changed from: private */
    @NotNull
    public static final JSONObject defaultPreloadNativeMuttTimeout = C6107zc.a(DEFAULT_KEY, 29500);
    /* access modifiers changed from: private */
    @NotNull
    public static final JSONObject defaultPreloadNativePreloadTimeout = C6107zc.a(DEFAULT_KEY, 29500);
    /* access modifiers changed from: private */
    @NotNull
    public static final JSONObject defaultPreloadNativeRetryInterval = C6107zc.a(DEFAULT_KEY, 1000);
    /* access modifiers changed from: private */
    @NotNull
    public static final JSONObject defaultPreloadNativeloadTimeout = C6107zc.a(DEFAULT_KEY, 14500);
    /* access modifiers changed from: private */
    @NotNull
    public static final Function2<JSONObject, Integer, Boolean> validator = Bc.a;
    @NotNull
    private TimeoutConfigurations$MediationConfig mediationConfig = new TimeoutConfigurations$MediationConfig();
    private int step4s = 15000;

    @NotNull
    public final TimeoutConfigurations$MediationConfig X() {
        return this.mediationConfig;
    }

    public final int Y() {
        return this.step4s;
    }

    public final boolean Z() {
        return Y() >= 0 && this.mediationConfig.isValid();
    }

    public final void a0() {
        int i = this.step4s;
        if (i <= 0) {
            i = 15000;
        }
        this.step4s = i;
    }
}
