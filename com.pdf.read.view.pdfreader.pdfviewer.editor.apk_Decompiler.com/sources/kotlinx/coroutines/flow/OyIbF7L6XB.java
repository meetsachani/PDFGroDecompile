package kotlinx.coroutines.flow;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.oO0oOoo0.C8442BsUTWEAMAI;
import oOOO0O0O.oO0oOoo0.C8501OooooOo;
import oOOO0O0O.oO0oOoo0.C8507R7N8DF4OVS;
import org.jetbrains.annotations.NotNull;

public abstract /* synthetic */ class OyIbF7L6XB {
    @NotNull
    private static final Function2<Object, Object, Boolean> defaultAreEquivalent = FlowKt__DistinctKt$defaultAreEquivalent$1.INSTANCE;
    @NotNull
    private static final Function1<Object, Object> defaultKeySelector = FlowKt__DistinctKt$defaultKeySelector$1.INSTANCE;

    public static final C8507R7N8DF4OVS HISPj7KHQ7(C8507R7N8DF4OVS r7n8df4ovs) {
        if (r7n8df4ovs instanceof C8501OooooOo) {
            return r7n8df4ovs;
        }
        Function1<Object, Object> function1 = defaultKeySelector;
        Function2<Object, Object, Boolean> function2 = defaultAreEquivalent;
        if (r7n8df4ovs instanceof C8442BsUTWEAMAI) {
            C8442BsUTWEAMAI bsUTWEAMAI = (C8442BsUTWEAMAI) r7n8df4ovs;
            if (bsUTWEAMAI.o0000OO0 == function1 && bsUTWEAMAI.o0000OO == function2) {
                return r7n8df4ovs;
            }
        }
        return new C8442BsUTWEAMAI(r7n8df4ovs, function1, function2);
    }
}
