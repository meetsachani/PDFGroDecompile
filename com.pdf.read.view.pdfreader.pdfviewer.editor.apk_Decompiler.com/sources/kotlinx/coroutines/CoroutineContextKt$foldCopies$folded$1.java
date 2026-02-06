package kotlinx.coroutines;

import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref$ObjectRef;
import oOOO0O0O.oOo00OoO.C9868R7N8DF4OVS;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import org.jetbrains.annotations.NotNull;

final class CoroutineContextKt$foldCopies$folded$1 extends Lambda implements Function2<C9869SJowARcXwM, C9868R7N8DF4OVS, C9869SJowARcXwM> {
    final /* synthetic */ boolean $isNewCoroutine;
    final /* synthetic */ Ref$ObjectRef<C9869SJowARcXwM> $leftoverContext;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public CoroutineContextKt$foldCopies$folded$1(Ref$ObjectRef<C9869SJowARcXwM> ref$ObjectRef, boolean z) {
        super(2);
        this.$leftoverContext = ref$ObjectRef;
        this.$isNewCoroutine = z;
    }

    @NotNull
    public final C9869SJowARcXwM invoke(@NotNull C9869SJowARcXwM sJowARcXwM, @NotNull C9868R7N8DF4OVS r7n8df4ovs) {
        return sJowARcXwM.plus(r7n8df4ovs);
    }
}
