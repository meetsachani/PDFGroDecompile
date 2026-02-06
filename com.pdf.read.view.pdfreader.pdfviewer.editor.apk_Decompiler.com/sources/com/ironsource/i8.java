package com.ironsource;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public interface i8 {
    @Nullable
    Long a(@NotNull String str);

    void a(@NotNull String str, int i);

    void a(@NotNull String str, long j);

    @Nullable
    Long b(@NotNull String str);

    void b(@NotNull String str, long j);

    @Nullable
    Integer c(@NotNull String str);
}
