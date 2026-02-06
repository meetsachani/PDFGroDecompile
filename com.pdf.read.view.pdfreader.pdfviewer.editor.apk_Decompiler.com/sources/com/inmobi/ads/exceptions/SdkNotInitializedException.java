package com.inmobi.ads.exceptions;

import androidx.annotation.Keep;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

@Keep
public final class SdkNotInitializedException extends IllegalStateException {
    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public SdkNotInitializedException(@NotNull String str) {
        super("Please initialize the SDK before creating " + str + " ad");
        C8255OooO0o0.OooOOO0(str, "adType");
    }
}
