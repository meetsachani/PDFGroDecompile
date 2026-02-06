package com.moloco.sdk.publisher;

import com.moloco.sdk.publisher.MolocoAdError;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;

public final class MolocoAdErrorKt {
    @NotNull
    public static final MolocoAdError createAdErrorInfo(@NotNull String str, @NotNull MolocoAdError.ErrorType errorType) {
        C8255OooO0o0.OooOOO0(str, "adUnitId");
        C8255OooO0o0.OooOOO0(errorType, "errorType");
        return new MolocoAdError("Moloco", str, errorType, (String) null, 8, (C8263OyIbF7L6XB) null);
    }
}
