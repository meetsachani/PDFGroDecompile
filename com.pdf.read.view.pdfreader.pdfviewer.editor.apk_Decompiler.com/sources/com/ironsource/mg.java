package com.ironsource;

import com.unity3d.mediation.rewarded.LevelPlayReward;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public interface mg {

    public interface a {
        void a(@NotNull String str, @NotNull String str2, int i);

        void b(@NotNull String str, @NotNull String str2, int i);
    }

    @Nullable
    LevelPlayReward a(@Nullable String str, @NotNull String str2);
}
