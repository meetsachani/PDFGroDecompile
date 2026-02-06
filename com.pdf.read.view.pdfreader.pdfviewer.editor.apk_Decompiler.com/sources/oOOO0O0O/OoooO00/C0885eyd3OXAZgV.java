package oOOO0O0O.Ooooo00;

import androidx.compose.runtime.BsUTWEAMAI;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import oOOO0O0O.o00oO0o.C3031Oooo00o;
import oOOO0O0O.o00oO0o.C3036Oooo0oO;
import oOOO0O0O.o0O000oo.C3595DxDJysLV5r;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.Ooooo00.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C0885eyd3OXAZgV {
    private long finishedTimeNanos = Long.MIN_VALUE;
    private final C3036Oooo0oO isRunning$delegate;
    private long lastFrameTimeNanos;
    private final Function0<Unit> onCancel;
    private final long startTimeNanos;
    private final Object targetValue;
    private final Oooo0 typeConverter;
    private final C3036Oooo0oO value$delegate;
    private C0880OyIbF7L6XB velocityVector;

    public C0885eyd3OXAZgV(Object obj, Oooo0 oooo0, C0880OyIbF7L6XB oyIbF7L6XB, long j, Object obj2, long j2, Function0 function0) {
        C8255OooO0o0.OooOOO0(oooo0, "typeConverter");
        C8255OooO0o0.OooOOO0(oyIbF7L6XB, "initialVelocityVector");
        this.typeConverter = oooo0;
        this.targetValue = obj2;
        this.startTimeNanos = j2;
        this.onCancel = function0;
        C3031Oooo00o oooo00o = C3031Oooo00o.o0000Oo;
        this.value$delegate = BsUTWEAMAI.cWbN6pumKk(obj, oooo00o);
        this.velocityVector = C3595DxDJysLV5r.OooOOOO(oyIbF7L6XB);
        this.lastFrameTimeNanos = j;
        this.isRunning$delegate = BsUTWEAMAI.cWbN6pumKk(Boolean.TRUE, oooo00o);
    }

    public final Object BsUTWEAMAI() {
        return this.value$delegate.getValue();
    }

    public final long DxDJysLV5r() {
        return this.startTimeNanos;
    }

    public final void HISPj7KHQ7() {
        OooO0O0();
        this.onCancel.invoke();
    }

    public final void OooO00o(long j) {
        this.lastFrameTimeNanos = j;
    }

    public final void OooO0O0() {
        this.isRunning$delegate.setValue(Boolean.FALSE);
    }

    public final void OooO0OO(Object obj) {
        this.value$delegate.setValue(obj);
    }

    public final void OooO0Oo(C0880OyIbF7L6XB oyIbF7L6XB) {
        C8255OooO0o0.OooOOO0(oyIbF7L6XB, "<set-?>");
        this.velocityVector = oyIbF7L6XB;
    }

    public final void OyIbF7L6XB(long j) {
        this.finishedTimeNanos = j;
    }

    public final Object R7N8DF4OVS() {
        return ((C0867Oooo0O0) this.typeConverter).HISPj7KHQ7().invoke(this.velocityVector);
    }

    public final boolean SJowARcXwM() {
        return ((Boolean) this.isRunning$delegate.getValue()).booleanValue();
    }

    public final long Wja3o2vx62() {
        return this.finishedTimeNanos;
    }

    public final C0880OyIbF7L6XB cWbN6pumKk() {
        return this.velocityVector;
    }

    public final long eyd3OXAZgV() {
        return this.lastFrameTimeNanos;
    }
}
