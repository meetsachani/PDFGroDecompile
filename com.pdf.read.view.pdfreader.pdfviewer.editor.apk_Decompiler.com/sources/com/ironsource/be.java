package com.ironsource;

import android.app.Activity;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.unity3d.mediation.LevelPlayAdInfo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public interface be {
    void a(@NotNull Activity activity);

    void a(@NotNull qd qdVar);

    void a(@NotNull qd qdVar, @Nullable IronSourceError ironSourceError);

    void a(@NotNull qd qdVar, @NotNull LevelPlayAdInfo levelPlayAdInfo);

    void b(@NotNull qd qdVar);

    void b(@NotNull qd qdVar, @Nullable IronSourceError ironSourceError);

    void b(@NotNull qd qdVar, @NotNull LevelPlayAdInfo levelPlayAdInfo);

    void loadAd();
}
