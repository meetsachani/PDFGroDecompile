package com.google.ads.mediation.facebook;

import com.facebook.ads.BuildConfig;
import org.jetbrains.annotations.NotNull;

public final class FacebookSdkWrapper {
    @NotNull
    public static final FacebookSdkWrapper INSTANCE = new FacebookSdkWrapper();

    private FacebookSdkWrapper() {
    }

    @NotNull
    public static final String getSdkVersion() {
        return BuildConfig.VERSION_NAME;
    }

    public static /* synthetic */ void getSdkVersion$annotations() {
    }
}
