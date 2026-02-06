package com.moloco.sdk.publisher;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public interface AdLoad {

    public interface Listener {
        void onAdLoadFailed(@NotNull MolocoAdError molocoAdError);

        void onAdLoadSuccess(@NotNull MolocoAd molocoAd);
    }

    boolean isLoaded();

    void load(@NotNull String str, @Nullable Listener listener);
}
