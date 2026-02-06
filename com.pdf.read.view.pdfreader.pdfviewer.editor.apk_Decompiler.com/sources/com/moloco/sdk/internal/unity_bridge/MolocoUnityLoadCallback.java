package com.moloco.sdk.internal.unity_bridge;

import org.jetbrains.annotations.NotNull;

public interface MolocoUnityLoadCallback {
    void onAdLoadFailed(@NotNull String str, @NotNull String str2);

    void onAdLoadSuccess(@NotNull String str);
}
