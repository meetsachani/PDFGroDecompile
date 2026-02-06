package kotlinx.coroutines;

import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import oOOO0O0O.oO0oOoO0.C8391OoooOO0;
import oOOO0O0O.oO0oOoO0.C8402Oooooo;
import oOOO0O0O.oO0oo0O0.C8586R7N8DF4OVS;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

final /* synthetic */ class JobSupport$onJoin$1 extends FunctionReferenceImpl implements Function3<OyIbF7L6XB, C8586R7N8DF4OVS, Object, Unit> {
    public static final JobSupport$onJoin$1 INSTANCE = new JobSupport$onJoin$1();

    public JobSupport$onJoin$1() {
        super(3, OyIbF7L6XB.class, "registerSelectForOnJoin", "registerSelectForOnJoin(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;)V", 0);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        invoke((OyIbF7L6XB) obj, (C8586R7N8DF4OVS) obj2, obj3);
        return Unit.INSTANCE;
    }

    public final void invoke(@NotNull OyIbF7L6XB oyIbF7L6XB, @NotNull C8586R7N8DF4OVS r7n8df4ovs, @Nullable Object obj) {
        Object Oooo0oo;
        int i = OyIbF7L6XB.o0000OO0;
        do {
            Oooo0oo = oyIbF7L6XB.Oooo0oo();
            if (!(Oooo0oo instanceof C8391OoooOO0)) {
                r7n8df4ovs.eyd3OXAZgV(Unit.INSTANCE);
                return;
            }
        } while (oyIbF7L6XB.OooooOo(Oooo0oo) < 0);
        r7n8df4ovs.Wja3o2vx62(oyIbF7L6XB.OooOOOo(false, true, new C8402Oooooo(oyIbF7L6XB, r7n8df4ovs)));
    }
}
