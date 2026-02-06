package com.google.ads.mediation.vungle;

import android.content.Context;
import oOOO0O0O.oO0OOOo0.OooOOOO;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public interface SdkWrapper {
    @Nullable
    String getBiddingToken(@NotNull Context context);

    @NotNull
    String getSdkVersion();

    void init(@NotNull Context context, @NotNull String str, @NotNull OooOOOO oooOOOO);

    boolean isInitialized();
}
