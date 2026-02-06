package com.ironsource;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public interface mi {
    int a(@NotNull String str);

    void a(int i, @NotNull String str);

    void a(long j, @NotNull String str);

    @Nullable
    Long b(@NotNull String str);
}
