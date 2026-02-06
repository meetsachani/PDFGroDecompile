package com.moloco.sdk.publisher;

import com.moloco.sdk.publisher.MolocoAdError;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public interface MolocoBidTokenListener {
    void onBidTokenResult(@NotNull String str, @Nullable MolocoAdError.ErrorType errorType);
}
