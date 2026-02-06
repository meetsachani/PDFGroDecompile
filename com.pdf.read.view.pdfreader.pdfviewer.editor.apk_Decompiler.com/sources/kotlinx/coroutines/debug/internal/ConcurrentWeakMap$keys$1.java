package kotlinx.coroutines.debug.internal;

import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

final class ConcurrentWeakMap$keys$1 extends Lambda implements Function2<Object, Object, Object> {
    public static final ConcurrentWeakMap$keys$1 INSTANCE = new ConcurrentWeakMap$keys$1();

    public ConcurrentWeakMap$keys$1() {
        super(2);
    }

    @NotNull
    public final Object invoke(@NotNull Object obj, @NotNull Object obj2) {
        return obj;
    }
}
