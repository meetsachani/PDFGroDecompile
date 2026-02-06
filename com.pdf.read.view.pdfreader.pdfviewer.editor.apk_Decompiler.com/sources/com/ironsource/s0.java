package com.ironsource;

import com.ironsource.mediationsdk.logger.IronSourceError;
import org.jetbrains.annotations.NotNull;

public interface s0<T> {
    void a(T t);

    void onAdLoadFailed(@NotNull IronSourceError ironSourceError);
}
