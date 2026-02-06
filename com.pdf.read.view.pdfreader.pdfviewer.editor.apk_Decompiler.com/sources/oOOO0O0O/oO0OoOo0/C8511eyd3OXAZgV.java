package oOOO0O0O.oO0oOoo0;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.Unit;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.BsUTWEAMAI;
import kotlinx.coroutines.flow.internal.HISPj7KHQ7;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oO0oOoo.OooO0OO;
import oOOO0O0O.oO0oOooo.C8524OooO0o0;
import oOOO0O0O.oO0oOooo.C8525OooO0oO;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0oOoo0.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C8511eyd3OXAZgV extends HISPj7KHQ7 {
    private static final /* synthetic */ AtomicIntegerFieldUpdater consumed$volatile$FU = AtomicIntegerFieldUpdater.newUpdater(C8511eyd3OXAZgV.class, "consumed$volatile");
    @NotNull
    private final C8525OooO0oO channel;
    private final boolean consume;
    private volatile /* synthetic */ int consumed$volatile;

    public /* synthetic */ C8511eyd3OXAZgV(C8525OooO0oO oooO0oO, boolean z) {
        this(oooO0oO, z, EmptyCoroutineContext.INSTANCE, -3, BufferOverflow.SUSPEND);
    }

    public final Object BsUTWEAMAI(C8524OooO0o0 oooO0o0, C9872eyd3OXAZgV eyd3oxazgv) {
        Object OyIbF7L6XB = BsUTWEAMAI.OyIbF7L6XB(new OooO0OO(oooO0o0), this.channel, this.consume, eyd3oxazgv);
        return OyIbF7L6XB == CoroutineSingletons.COROUTINE_SUSPENDED ? OyIbF7L6XB : Unit.INSTANCE;
    }

    public final String DxDJysLV5r() {
        return "channel=" + this.channel;
    }

    public final HISPj7KHQ7 R7N8DF4OVS(C9869SJowARcXwM sJowARcXwM, int i, BufferOverflow bufferOverflow) {
        return new C8511eyd3OXAZgV(this.channel, this.consume, sJowARcXwM, i, bufferOverflow);
    }

    public final C8525OooO0oO SJowARcXwM(C8365OooOo0 oooOo0) {
        if (!this.consume || consumed$volatile$FU.getAndSet(this, 1) == 0) {
            return this.o0000OO == -3 ? this.channel : super.SJowARcXwM(oooOo0);
        }
        throw new IllegalStateException("ReceiveChannel.consumeAsFlow can be collected just once".toString());
    }

    public final C8507R7N8DF4OVS cWbN6pumKk() {
        return new C8511eyd3OXAZgV(this.channel, this.consume);
    }

    public final Object collect(C8510cWbN6pumKk cwbn6pumkk, C9872eyd3OXAZgV eyd3oxazgv) {
        if (this.o0000OO != -3) {
            Object collect = super.collect(cwbn6pumkk, eyd3oxazgv);
            return collect == CoroutineSingletons.COROUTINE_SUSPENDED ? collect : Unit.INSTANCE;
        } else if (!this.consume || consumed$volatile$FU.getAndSet(this, 1) == 0) {
            Object OyIbF7L6XB = BsUTWEAMAI.OyIbF7L6XB(cwbn6pumkk, this.channel, this.consume, eyd3oxazgv);
            return OyIbF7L6XB == CoroutineSingletons.COROUTINE_SUSPENDED ? OyIbF7L6XB : Unit.INSTANCE;
        } else {
            throw new IllegalStateException("ReceiveChannel.consumeAsFlow can be collected just once".toString());
        }
    }

    public C8511eyd3OXAZgV(C8525OooO0oO oooO0oO, boolean z, C9869SJowARcXwM sJowARcXwM, int i, BufferOverflow bufferOverflow) {
        super(sJowARcXwM, i, bufferOverflow);
        this.channel = oooO0oO;
        this.consume = z;
        this.consumed$volatile = 0;
    }
}
