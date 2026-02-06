package oOOO0O0O.Ooooo00;

import androidx.compose.runtime.BsUTWEAMAI;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o00oO0o.C3031Oooo00o;
import oOOO0O0O.o00oO0o.C3036Oooo0oO;
import oOOO0O0O.o00oO0o.o00000O;
import oOOO0O0O.o0O000oo.C3595DxDJysLV5r;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.Ooooo00.BsUTWEAMAI  reason: case insensitive filesystem */
public final class C0831BsUTWEAMAI implements o00000O {
    private long finishedTimeNanos;
    private boolean isRunning;
    private long lastFrameTimeNanos;
    private final Oooo0 typeConverter;
    private final C3036Oooo0oO value$delegate;
    private C0880OyIbF7L6XB velocityVector;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0831BsUTWEAMAI(Oooo0 oooo0, Object obj, C0880OyIbF7L6XB oyIbF7L6XB, int i) {
        this(oooo0, obj, (i & 4) != 0 ? null : oyIbF7L6XB, Long.MIN_VALUE, Long.MIN_VALUE, false);
    }

    public final Object BsUTWEAMAI() {
        return ((C0867Oooo0O0) this.typeConverter).HISPj7KHQ7().invoke(this.velocityVector);
    }

    public final Oooo0 DxDJysLV5r() {
        return this.typeConverter;
    }

    public final void OooO00o(long j) {
        this.lastFrameTimeNanos = j;
    }

    public final void OooO0O0(boolean z) {
        this.isRunning = z;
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

    public final C0880OyIbF7L6XB R7N8DF4OVS() {
        return this.velocityVector;
    }

    public final long Wja3o2vx62() {
        return this.finishedTimeNanos;
    }

    public final boolean cWbN6pumKk() {
        return this.isRunning;
    }

    public final long eyd3OXAZgV() {
        return this.lastFrameTimeNanos;
    }

    public final Object getValue() {
        return this.value$delegate.getValue();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AnimationState(value=");
        sb.append(this.value$delegate.getValue());
        sb.append(", velocity=");
        sb.append(BsUTWEAMAI());
        sb.append(", isRunning=");
        sb.append(this.isRunning);
        sb.append(", lastFrameTimeNanos=");
        sb.append(this.lastFrameTimeNanos);
        sb.append(", finishedTimeNanos=");
        return C0810OooO0o.OooO(sb, this.finishedTimeNanos, ')');
    }

    public C0831BsUTWEAMAI(Oooo0 oooo0, Object obj, C0880OyIbF7L6XB oyIbF7L6XB, long j, long j2, boolean z) {
        C8255OooO0o0.OooOOO0(oooo0, "typeConverter");
        this.typeConverter = oooo0;
        this.value$delegate = BsUTWEAMAI.cWbN6pumKk(obj, C3031Oooo00o.o0000Oo);
        this.velocityVector = oyIbF7L6XB != null ? C3595DxDJysLV5r.OooOOOO(oyIbF7L6XB) : C3607eyd3OXAZgV.OooOOoo(oooo0, obj);
        this.lastFrameTimeNanos = j;
        this.finishedTimeNanos = j2;
        this.isRunning = z;
    }
}
