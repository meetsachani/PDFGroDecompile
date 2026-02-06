package com.moloco.sdk.publisher;

import com.moloco.sdk.publisher.MolocoAdError;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class MolocoSamplesKt$MolocoInitializeSample$1$onMolocoInitializationStatus$1 implements MolocoBidTokenListener {
    public static final MolocoSamplesKt$MolocoInitializeSample$1$onMolocoInitializationStatus$1 INSTANCE = new MolocoSamplesKt$MolocoInitializeSample$1$onMolocoInitializationStatus$1();

    public final void onBidTokenResult(@NotNull String str, @Nullable MolocoAdError.ErrorType errorType) {
        C8255OooO0o0.OooOOO0(str, "bidToken");
    }
}
