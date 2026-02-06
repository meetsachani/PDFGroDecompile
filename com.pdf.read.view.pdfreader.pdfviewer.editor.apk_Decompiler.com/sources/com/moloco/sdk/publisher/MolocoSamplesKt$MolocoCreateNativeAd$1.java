package com.moloco.sdk.publisher;

import com.moloco.sdk.publisher.AdLoad;
import com.moloco.sdk.publisher.MolocoAdError;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.Nullable;

public final class MolocoSamplesKt$MolocoCreateNativeAd$1 extends Lambda implements Function2<NativeAd, MolocoAdError.AdCreateError, Unit> {
    public static final MolocoSamplesKt$MolocoCreateNativeAd$1 INSTANCE = new MolocoSamplesKt$MolocoCreateNativeAd$1();

    public MolocoSamplesKt$MolocoCreateNativeAd$1() {
        super(2);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((NativeAd) obj, (MolocoAdError.AdCreateError) obj2);
        return Unit.INSTANCE;
    }

    public final void invoke(@Nullable NativeAd nativeAd, @Nullable MolocoAdError.AdCreateError adCreateError) {
        if (nativeAd != null) {
            nativeAd.load("bid_response", (AdLoad.Listener) null);
        }
    }
}
