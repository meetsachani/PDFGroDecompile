package oOOO0O0O.oO0oOoo;

import kotlin.Unit;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.internal.HISPj7KHQ7;
import kotlinx.coroutines.flow.internal.Wja3o2vx62;
import oOOO0O0O.oO0oOoo0.C8507R7N8DF4OVS;
import oOOO0O0O.oO0oOoo0.C8510cWbN6pumKk;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

public final class BsUTWEAMAI extends Wja3o2vx62 {
    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public BsUTWEAMAI(C8507R7N8DF4OVS r7n8df4ovs, C9869SJowARcXwM sJowARcXwM, int i, BufferOverflow bufferOverflow, int i2) {
        super(r7n8df4ovs, (i2 & 2) != 0 ? EmptyCoroutineContext.INSTANCE : sJowARcXwM, (i2 & 4) != 0 ? -3 : i, (i2 & 8) != 0 ? BufferOverflow.SUSPEND : bufferOverflow);
    }

    public final Object OyIbF7L6XB(C8510cWbN6pumKk cwbn6pumkk, C9872eyd3OXAZgV eyd3oxazgv) {
        Object collect = this.o0000OOo.collect(cwbn6pumkk, eyd3oxazgv);
        return collect == CoroutineSingletons.COROUTINE_SUSPENDED ? collect : Unit.INSTANCE;
    }

    public final HISPj7KHQ7 R7N8DF4OVS(C9869SJowARcXwM sJowARcXwM, int i, BufferOverflow bufferOverflow) {
        return new Wja3o2vx62(this.o0000OOo, sJowARcXwM, i, bufferOverflow);
    }

    public final C8507R7N8DF4OVS cWbN6pumKk() {
        return this.o0000OOo;
    }
}
