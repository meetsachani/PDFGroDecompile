package kotlinx.coroutines;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oOo00OoO.C9868R7N8DF4OVS;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

final class CoroutineDispatcher$Key$1 extends Lambda implements Function1<C9868R7N8DF4OVS, eyd3OXAZgV> {
    public static final CoroutineDispatcher$Key$1 INSTANCE = new CoroutineDispatcher$Key$1();

    public CoroutineDispatcher$Key$1() {
        super(1);
    }

    @Nullable
    public final eyd3OXAZgV invoke(@NotNull C9868R7N8DF4OVS r7n8df4ovs) {
        if (r7n8df4ovs instanceof eyd3OXAZgV) {
            return (eyd3OXAZgV) r7n8df4ovs;
        }
        return null;
    }
}
