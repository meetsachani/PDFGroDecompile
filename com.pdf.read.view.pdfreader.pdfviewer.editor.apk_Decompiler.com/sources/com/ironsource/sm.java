package com.ironsource;

import com.unity3d.mediation.LevelPlayAdError;
import com.unity3d.mediation.LevelPlayAdInfo;
import org.jetbrains.annotations.NotNull;

public interface sm {
    void a(@NotNull om omVar, @NotNull LevelPlayAdError levelPlayAdError);

    void a(@NotNull om omVar, @NotNull LevelPlayAdInfo levelPlayAdInfo);

    void b(@NotNull om omVar, @NotNull LevelPlayAdInfo levelPlayAdInfo);

    void c(@NotNull om omVar, @NotNull LevelPlayAdInfo levelPlayAdInfo);
}
