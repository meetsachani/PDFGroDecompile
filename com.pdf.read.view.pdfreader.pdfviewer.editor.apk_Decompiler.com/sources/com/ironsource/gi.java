package com.ironsource;

import android.content.Context;
import org.jetbrains.annotations.NotNull;

public interface gi {
    void a(@NotNull Context context, @NotNull String str, int i);

    void a(@NotNull Context context, @NotNull String str, long j);

    int b(@NotNull Context context, @NotNull String str, int i);

    long b(@NotNull Context context, @NotNull String str, long j);
}
