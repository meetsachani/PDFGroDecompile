package com.google.ads.mediation.line;

import android.content.Context;
import oOOO0O0O.o0OO0Ooo.SJowARcXwM;
import org.jetbrains.annotations.NotNull;

public interface SdkWrapper {
    @NotNull
    String getSdkVersion();

    void initialize(@NotNull Context context, @NotNull SJowARcXwM sJowARcXwM);

    boolean isInitialized();
}
