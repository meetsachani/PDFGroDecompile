package com.moloco.sdk.publisher;

import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class MolocoAdKt {
    @NotNull
    public static final MolocoAd createAdInfo(@NotNull String str, @Nullable Float f) {
        C8255OooO0o0.OooOOO0(str, "adUnitId");
        return new MolocoAd("Moloco", str, f);
    }

    public static /* synthetic */ MolocoAd createAdInfo$default(String str, Float f, int i, Object obj) {
        if ((i & 2) != 0) {
            f = null;
        }
        return createAdInfo(str, f);
    }
}
