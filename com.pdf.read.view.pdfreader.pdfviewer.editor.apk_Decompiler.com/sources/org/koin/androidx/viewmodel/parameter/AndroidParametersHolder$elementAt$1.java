package org.koin.androidx.viewmodel.parameter;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.KClass;

final class AndroidParametersHolder$elementAt$1 extends Lambda implements Function0<Object> {
    final /* synthetic */ KClass<?> $clazz;
    final /* synthetic */ int $i;
    final /* synthetic */ HISPj7KHQ7 this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public AndroidParametersHolder$elementAt$1(HISPj7KHQ7 hISPj7KHQ7, int i, KClass<?> kClass) {
        super(0);
        this.this$0 = hISPj7KHQ7;
        this.$i = i;
        this.$clazz = kClass;
    }

    public final Object invoke() {
        return this.this$0.Wja3o2vx62(this.$i, this.$clazz);
    }
}
