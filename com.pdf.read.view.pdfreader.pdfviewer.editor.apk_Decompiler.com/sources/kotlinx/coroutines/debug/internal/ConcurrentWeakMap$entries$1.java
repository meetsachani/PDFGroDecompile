package kotlinx.coroutines.debug.internal;

import java.util.Map;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0oOoOo.C8436eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;

final class ConcurrentWeakMap$entries$1 extends Lambda implements Function2<Object, Object, Map.Entry<Object, Object>> {
    public static final ConcurrentWeakMap$entries$1 INSTANCE = new ConcurrentWeakMap$entries$1();

    public ConcurrentWeakMap$entries$1() {
        super(2);
    }

    @NotNull
    public final Map.Entry<Object, Object> invoke(@NotNull Object obj, @NotNull Object obj2) {
        return new C8436eyd3OXAZgV(obj, obj2);
    }
}
