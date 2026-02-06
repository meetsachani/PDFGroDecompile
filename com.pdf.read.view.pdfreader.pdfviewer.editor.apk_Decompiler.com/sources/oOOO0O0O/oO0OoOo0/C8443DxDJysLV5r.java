package oOOO0O0O.oO0oOoo0;

import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.internal.HISPj7KHQ7;
import oOOO0O0O.oO0oOooo.C8524OooO0o0;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0oOoo0.DxDJysLV5r  reason: case insensitive filesystem */
public class C8443DxDJysLV5r extends HISPj7KHQ7 {
    @NotNull
    private final Function2<C8524OooO0o0, C9872eyd3OXAZgV<? super Unit>, Object> block;

    public C8443DxDJysLV5r(Function2 function2, C9869SJowARcXwM sJowARcXwM, int i, BufferOverflow bufferOverflow) {
        super(sJowARcXwM, i, bufferOverflow);
        this.block = function2;
    }

    public Object BsUTWEAMAI(C8524OooO0o0 oooO0o0, C9872eyd3OXAZgV eyd3oxazgv) {
        Object invoke = this.block.invoke(oooO0o0, eyd3oxazgv);
        return invoke == CoroutineSingletons.COROUTINE_SUSPENDED ? invoke : Unit.INSTANCE;
    }

    public HISPj7KHQ7 R7N8DF4OVS(C9869SJowARcXwM sJowARcXwM, int i, BufferOverflow bufferOverflow) {
        return new C8443DxDJysLV5r(this.block, sJowARcXwM, i, bufferOverflow);
    }

    public final String toString() {
        return "block[" + this.block + "] -> " + super.toString();
    }
}
