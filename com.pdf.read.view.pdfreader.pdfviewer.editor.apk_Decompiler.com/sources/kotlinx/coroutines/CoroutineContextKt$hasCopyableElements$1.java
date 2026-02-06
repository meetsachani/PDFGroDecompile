package kotlinx.coroutines;

import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oOo00OoO.C9868R7N8DF4OVS;
import org.jetbrains.annotations.NotNull;

final class CoroutineContextKt$hasCopyableElements$1 extends Lambda implements Function2<Boolean, C9868R7N8DF4OVS, Boolean> {
    public static final CoroutineContextKt$hasCopyableElements$1 INSTANCE = new CoroutineContextKt$hasCopyableElements$1();

    public CoroutineContextKt$hasCopyableElements$1() {
        super(2);
    }

    @NotNull
    public final Boolean invoke(boolean z, @NotNull C9868R7N8DF4OVS r7n8df4ovs) {
        return Boolean.valueOf(z);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return invoke(((Boolean) obj).booleanValue(), (C9868R7N8DF4OVS) obj2);
    }
}
