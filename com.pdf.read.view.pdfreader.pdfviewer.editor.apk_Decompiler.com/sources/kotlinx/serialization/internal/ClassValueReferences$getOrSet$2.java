package kotlinx.serialization.internal;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

public final class ClassValueReferences$getOrSet$2 extends Lambda implements Function0<Object> {
    final /* synthetic */ Function0<Object> $factory;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ClassValueReferences$getOrSet$2(Function0<Object> function0) {
        super(0);
        this.$factory = function0;
    }

    public final Object invoke() {
        return this.$factory.invoke();
    }
}
