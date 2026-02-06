package com.moloco.sdk.publisher;

import org.jetbrains.annotations.NotNull;

public interface MolocoInitializationListener {
    void onMolocoInitializationStatus(@NotNull MolocoInitStatus molocoInitStatus);
}
