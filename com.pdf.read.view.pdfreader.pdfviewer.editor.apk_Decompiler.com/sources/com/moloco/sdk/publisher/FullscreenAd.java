package com.moloco.sdk.publisher;

import com.moloco.sdk.publisher.AdShowListener;
import org.jetbrains.annotations.Nullable;

public interface FullscreenAd<T extends AdShowListener> extends AdLoad, Destroyable {
    void show(@Nullable T t);
}
