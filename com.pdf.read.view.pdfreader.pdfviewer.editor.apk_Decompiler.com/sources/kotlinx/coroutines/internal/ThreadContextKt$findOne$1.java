package kotlinx.coroutines.internal;

import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0oOoO0.o0OOO0o;
import oOOO0O0O.oOo00OoO.C9868R7N8DF4OVS;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

final class ThreadContextKt$findOne$1 extends Lambda implements Function2<o0OOO0o, C9868R7N8DF4OVS, o0OOO0o> {
    public static final ThreadContextKt$findOne$1 INSTANCE = new ThreadContextKt$findOne$1();

    public ThreadContextKt$findOne$1() {
        super(2);
    }

    @Nullable
    public final o0OOO0o invoke(@Nullable o0OOO0o o0ooo0o, @NotNull C9868R7N8DF4OVS r7n8df4ovs) {
        if (o0ooo0o != null) {
            return o0ooo0o;
        }
        if (r7n8df4ovs instanceof o0OOO0o) {
            return (o0OOO0o) r7n8df4ovs;
        }
        return null;
    }
}
