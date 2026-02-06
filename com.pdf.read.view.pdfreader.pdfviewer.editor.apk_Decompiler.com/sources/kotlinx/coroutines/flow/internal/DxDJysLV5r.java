package kotlinx.coroutines.flow.internal;

import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.channels.BufferOverflow;
import oOOO0O0O.oO0oOoo0.C8507R7N8DF4OVS;
import oOOO0O0O.oO0oOoo0.C8510cWbN6pumKk;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;

public final class DxDJysLV5r extends Wja3o2vx62 {
    /* access modifiers changed from: private */
    @NotNull
    public final Function3<C8510cWbN6pumKk, Object, C9872eyd3OXAZgV<? super Unit>, Object> transform;

    public DxDJysLV5r(Function3 function3, C8507R7N8DF4OVS r7n8df4ovs, C9869SJowARcXwM sJowARcXwM, int i, BufferOverflow bufferOverflow) {
        super(r7n8df4ovs, sJowARcXwM, i, bufferOverflow);
        this.transform = function3;
    }

    public final Object OyIbF7L6XB(C8510cWbN6pumKk cwbn6pumkk, C9872eyd3OXAZgV eyd3oxazgv) {
        Object OooOo0O = C6887OooO0oo.OooOo0O(new ChannelFlowTransformLatest$flowCollect$3(this, cwbn6pumkk, (C9872eyd3OXAZgV<? super ChannelFlowTransformLatest$flowCollect$3>) null), eyd3oxazgv);
        return OooOo0O == CoroutineSingletons.COROUTINE_SUSPENDED ? OooOo0O : Unit.INSTANCE;
    }

    public final HISPj7KHQ7 R7N8DF4OVS(C9869SJowARcXwM sJowARcXwM, int i, BufferOverflow bufferOverflow) {
        return new DxDJysLV5r(this.transform, this.o0000OOo, sJowARcXwM, i, bufferOverflow);
    }
}
