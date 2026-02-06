package org.koin.androidx.viewmodel.parameter;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.KClass;
import org.jetbrains.annotations.Nullable;

final class AndroidParametersHolder$getOrNull$1 extends Lambda implements Function0<Object> {
    final /* synthetic */ KClass<?> $clazz;
    final /* synthetic */ HISPj7KHQ7 this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public AndroidParametersHolder$getOrNull$1(HISPj7KHQ7 hISPj7KHQ7, KClass<?> kClass) {
        super(0);
        this.this$0 = hISPj7KHQ7;
        this.$clazz = kClass;
    }

    @Nullable
    public final Object invoke() {
        return AndroidParametersHolder$getOrNull$1.super.DxDJysLV5r(this.$clazz);
    }
}
