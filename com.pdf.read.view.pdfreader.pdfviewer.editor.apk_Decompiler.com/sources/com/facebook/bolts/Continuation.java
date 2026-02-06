package com.facebook.bolts;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public interface Continuation<TTaskResult, TContinuationResult> {
    @Nullable
    TContinuationResult then(@NotNull Task<TTaskResult> task) throws Exception;
}
