package kotlinx.coroutines.internal;

import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0oOoO0.o0OOO0o;
import oOOO0O0O.oOo00OoO.C9868R7N8DF4OVS;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

final class ThreadContextKt$countAll$1 extends Lambda implements Function2<Object, C9868R7N8DF4OVS, Object> {
    public static final ThreadContextKt$countAll$1 INSTANCE = new ThreadContextKt$countAll$1();

    public ThreadContextKt$countAll$1() {
        super(2);
    }

    @Nullable
    public final Object invoke(@Nullable Object obj, @NotNull C9868R7N8DF4OVS r7n8df4ovs) {
        if (!(r7n8df4ovs instanceof o0OOO0o)) {
            return obj;
        }
        Integer num = obj instanceof Integer ? (Integer) obj : null;
        int intValue = num != null ? num.intValue() : 1;
        return intValue == 0 ? r7n8df4ovs : Integer.valueOf(intValue + 1);
    }
}
