package kotlinx.coroutines;

import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oOo00OoO.C9868R7N8DF4OVS;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import org.jetbrains.annotations.NotNull;

final class CoroutineContextKt$foldCopies$1 extends Lambda implements Function2<C9869SJowARcXwM, C9868R7N8DF4OVS, C9869SJowARcXwM> {
    public static final CoroutineContextKt$foldCopies$1 INSTANCE = new CoroutineContextKt$foldCopies$1();

    public CoroutineContextKt$foldCopies$1() {
        super(2);
    }

    @NotNull
    public final C9869SJowARcXwM invoke(@NotNull C9869SJowARcXwM sJowARcXwM, @NotNull C9868R7N8DF4OVS r7n8df4ovs) {
        return sJowARcXwM.plus(r7n8df4ovs);
    }
}
