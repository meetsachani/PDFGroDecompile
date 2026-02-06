package com.facebook.internal;

import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOo00.C8337OooOOo0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class InternalSettings {
    @NotNull
    public static final InternalSettings INSTANCE = new Object();
    @NotNull
    private static final String UNITY_PREFIX = "Unity.";
    @Nullable
    private static volatile String customUserAgent;

    @Nullable
    public static final String getCustomUserAgent() {
        return customUserAgent;
    }

    public static final boolean isUnityApp() {
        String str = customUserAgent;
        return str != null && C8337OooOOo0.o0ooOOo(str, UNITY_PREFIX, false);
    }

    public static /* synthetic */ void isUnityApp$annotations() {
    }

    public static final void setCustomUserAgent(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "value");
        customUserAgent = str;
    }
}
