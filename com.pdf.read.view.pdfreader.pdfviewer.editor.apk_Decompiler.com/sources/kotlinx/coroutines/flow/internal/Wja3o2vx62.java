package kotlinx.coroutines.flow.internal;

import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.internal.eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoo.C8440Wja3o2vx62;
import oOOO0O0O.oO0oOoo.OooO00o;
import oOOO0O0O.oO0oOoo.OooO0OO;
import oOOO0O0O.oO0oOoo0.C8507R7N8DF4OVS;
import oOOO0O0O.oO0oOoo0.C8510cWbN6pumKk;
import oOOO0O0O.oO0oOooo.C8524OooO0o0;
import oOOO0O0O.oOo00OoO.C9864DxDJysLV5r;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

public abstract class Wja3o2vx62 extends HISPj7KHQ7 {
    public final C8507R7N8DF4OVS o0000OOo;

    public Wja3o2vx62(C8507R7N8DF4OVS r7n8df4ovs, C9869SJowARcXwM sJowARcXwM, int i, BufferOverflow bufferOverflow) {
        super(sJowARcXwM, i, bufferOverflow);
        this.o0000OOo = r7n8df4ovs;
    }

    public final Object BsUTWEAMAI(C8524OooO0o0 oooO0o0, C9872eyd3OXAZgV eyd3oxazgv) {
        Object OyIbF7L6XB = OyIbF7L6XB(new OooO0OO(oooO0o0), eyd3oxazgv);
        return OyIbF7L6XB == CoroutineSingletons.COROUTINE_SUSPENDED ? OyIbF7L6XB : Unit.INSTANCE;
    }

    public abstract Object OyIbF7L6XB(C8510cWbN6pumKk cwbn6pumkk, C9872eyd3OXAZgV eyd3oxazgv);

    public final Object collect(C8510cWbN6pumKk cwbn6pumkk, C9872eyd3OXAZgV eyd3oxazgv) {
        if (this.o0000OO == -3) {
            C9869SJowARcXwM context = eyd3oxazgv.getContext();
            C9869SJowARcXwM eyd3OXAZgV = kotlinx.coroutines.Wja3o2vx62.eyd3OXAZgV(context, this.o0000OO0);
            if (C8255OooO0o0.OooO0o(eyd3OXAZgV, context)) {
                Object OyIbF7L6XB = OyIbF7L6XB(cwbn6pumkk, eyd3oxazgv);
                return OyIbF7L6XB == CoroutineSingletons.COROUTINE_SUSPENDED ? OyIbF7L6XB : Unit.INSTANCE;
            }
            C9864DxDJysLV5r dxDJysLV5r = C9864DxDJysLV5r.o0000OO0;
            if (C8255OooO0o0.OooO0o(eyd3OXAZgV.get(dxDJysLV5r), context.get(dxDJysLV5r))) {
                C9869SJowARcXwM context2 = eyd3oxazgv.getContext();
                if (!(cwbn6pumkk instanceof OooO0OO ? true : cwbn6pumkk instanceof OooO00o)) {
                    cwbn6pumkk = new OooO00o(cwbn6pumkk, context2);
                }
                Object Wja3o2vx62 = C8440Wja3o2vx62.Wja3o2vx62(eyd3OXAZgV, cwbn6pumkk, eyd3OXAZgV.Wja3o2vx62(eyd3OXAZgV), new ChannelFlowOperator$collectWithContextUndispatched$2(this, (C9872eyd3OXAZgV<? super ChannelFlowOperator$collectWithContextUndispatched$2>) null), eyd3oxazgv);
                return Wja3o2vx62 == CoroutineSingletons.COROUTINE_SUSPENDED ? Wja3o2vx62 : Unit.INSTANCE;
            }
        }
        Object collect = super.collect(cwbn6pumkk, eyd3oxazgv);
        return collect == CoroutineSingletons.COROUTINE_SUSPENDED ? collect : Unit.INSTANCE;
    }

    public final String toString() {
        return this.o0000OOo + " -> " + super.toString();
    }
}
