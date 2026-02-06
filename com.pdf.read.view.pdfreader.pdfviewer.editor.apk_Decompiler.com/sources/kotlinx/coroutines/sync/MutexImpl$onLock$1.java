package kotlinx.coroutines.sync;

import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oo0O0.C8586R7N8DF4OVS;
import oOOO0O0O.oO0oo0O0.C8589cWbN6pumKk;
import oOOO0O0O.oO0oo0OO.C8595Wja3o2vx62;
import oOOO0O0O.oO0oo0OO.C8596eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

final /* synthetic */ class MutexImpl$onLock$1 extends FunctionReferenceImpl implements Function3<Wja3o2vx62, C8586R7N8DF4OVS, Object, Unit> {
    public static final MutexImpl$onLock$1 INSTANCE = new MutexImpl$onLock$1();

    public MutexImpl$onLock$1() {
        super(3, Wja3o2vx62.class, "onLockRegFunction", "onLockRegFunction(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;)V", 0);
    }

    public final void invoke(@NotNull Wja3o2vx62 wja3o2vx62, @NotNull C8586R7N8DF4OVS r7n8df4ovs, @Nullable Object obj) {
        if (obj == null) {
            wja3o2vx62.getClass();
        } else if (wja3o2vx62.OooO0Oo(obj) == 1) {
            r7n8df4ovs.eyd3OXAZgV(C8596eyd3OXAZgV.ON_LOCK_ALREADY_LOCKED_BY_OWNER);
            return;
        }
        C8255OooO0o0.OooOO0O(r7n8df4ovs, "null cannot be cast to non-null type kotlinx.coroutines.selects.SelectInstanceInternal<*>");
        C8595Wja3o2vx62 wja3o2vx622 = new C8595Wja3o2vx62(wja3o2vx62, (C8589cWbN6pumKk) r7n8df4ovs, obj);
        while (wja3o2vx62.cWbN6pumKk() <= 0) {
            if (wja3o2vx62.R7N8DF4OVS(wja3o2vx622)) {
                return;
            }
        }
        wja3o2vx622.eyd3OXAZgV(Unit.INSTANCE);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        invoke((Wja3o2vx62) obj, (C8586R7N8DF4OVS) obj2, obj3);
        return Unit.INSTANCE;
    }
}
