package kotlinx.coroutines.flow.internal;

import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0oOoO0.C8362OooOOo0;
import oOOO0O0O.oO0oOoO0.C8395OoooOoO;
import oOOO0O0O.oO0oo00O.C8567OooOOO0;
import oOOO0O0O.oOo00OoO.C9868R7N8DF4OVS;
import oOOO0O0O.oOo00OoO.C9871cWbN6pumKk;
import org.jetbrains.annotations.NotNull;

final class SafeCollector_commonKt$checkContext$result$1 extends Lambda implements Function2<Integer, C9868R7N8DF4OVS, Integer> {
    final /* synthetic */ SafeCollector<?> $this_checkContext;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public SafeCollector_commonKt$checkContext$result$1(SafeCollector<?> safeCollector) {
        super(2);
        this.$this_checkContext = safeCollector;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return invoke(((Number) obj).intValue(), (C9868R7N8DF4OVS) obj2);
    }

    @NotNull
    public final Integer invoke(int i, @NotNull C9868R7N8DF4OVS r7n8df4ovs) {
        C9871cWbN6pumKk key = r7n8df4ovs.getKey();
        C9868R7N8DF4OVS r7n8df4ovs2 = this.$this_checkContext.collectContext.get(key);
        if (key != C8362OooOOo0.o0000OO) {
            return Integer.valueOf(r7n8df4ovs != r7n8df4ovs2 ? Integer.MIN_VALUE : i + 1);
        }
        C8395OoooOoO ooooOoO = (C8395OoooOoO) r7n8df4ovs2;
        C8395OoooOoO ooooOoO2 = (C8395OoooOoO) r7n8df4ovs;
        while (true) {
            if (ooooOoO2 != null) {
                if (ooooOoO2 == ooooOoO || !(ooooOoO2 instanceof C8567OooOOO0)) {
                    break;
                }
                ooooOoO2 = ooooOoO2.getParent();
            } else {
                ooooOoO2 = null;
                break;
            }
        }
        if (ooooOoO2 == ooooOoO) {
            if (ooooOoO != null) {
                i++;
            }
            return Integer.valueOf(i);
        }
        throw new IllegalStateException(("Flow invariant is violated:\n\t\tEmission from another coroutine is detected.\n\t\tChild of " + ooooOoO2 + ", expected child of " + ooooOoO + ".\n\t\tFlowCollector is not thread-safe and concurrent emissions are prohibited.\n\t\tTo mitigate this restriction please use 'channelFlow' builder instead of 'flow'").toString());
    }
}
