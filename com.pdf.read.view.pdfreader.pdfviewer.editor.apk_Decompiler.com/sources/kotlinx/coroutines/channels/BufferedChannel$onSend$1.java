package kotlinx.coroutines.channels;

import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import oOOO0O0O.oO0oo0O0.C8586R7N8DF4OVS;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

final /* synthetic */ class BufferedChannel$onSend$1 extends FunctionReferenceImpl implements Function3<HISPj7KHQ7, C8586R7N8DF4OVS, Object, Unit> {
    public static final BufferedChannel$onSend$1 INSTANCE = new BufferedChannel$onSend$1();

    public BufferedChannel$onSend$1() {
        super(3, HISPj7KHQ7.class, "registerSelectForSend", "registerSelectForSend(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;)V", 0);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        invoke((HISPj7KHQ7) obj, (C8586R7N8DF4OVS) obj2, obj3);
        return Unit.INSTANCE;
    }

    public final void invoke(@NotNull HISPj7KHQ7 hISPj7KHQ7, @NotNull C8586R7N8DF4OVS r7n8df4ovs, @Nullable Object obj) {
        hISPj7KHQ7.Oooo00O(obj, r7n8df4ovs);
    }
}
