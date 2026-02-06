package com.google.ads.mediation.line;

import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public final class LineSdkWrapper {
    @NotNull
    public static final LineSdkWrapper INSTANCE = new LineSdkWrapper();
    @NotNull
    private static SdkWrapper delegate = new LineSdkWrapper$delegate$1();

    private LineSdkWrapper() {
    }

    @NotNull
    public final SdkWrapper getDelegate$line_release() {
        return delegate;
    }

    public final void setDelegate$line_release(@NotNull SdkWrapper sdkWrapper) {
        C8255OooO0o0.OooOOO0(sdkWrapper, "<set-?>");
        delegate = sdkWrapper;
    }
}
