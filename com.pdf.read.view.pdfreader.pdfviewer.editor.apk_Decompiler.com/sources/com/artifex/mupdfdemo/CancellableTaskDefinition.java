package com.artifex.mupdfdemo;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public interface CancellableTaskDefinition<Params, Result> {
    void doCancel();

    void doCleanup();

    @Nullable
    Result doInBackground(@NotNull Params... paramsArr);
}
