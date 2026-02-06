package com.vungle.ads;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

public final class NativeAd$createMediaAspectRatio$1 extends Lambda implements Function2<Integer, Integer, Unit> {
    final /* synthetic */ NativeAd this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public NativeAd$createMediaAspectRatio$1(NativeAd nativeAd) {
        super(2);
        this.this$0 = nativeAd;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke(((Number) obj).intValue(), ((Number) obj2).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(int i, int i2) {
        this.this$0.aspectRatio = ((float) i) / ((float) i2);
    }
}
