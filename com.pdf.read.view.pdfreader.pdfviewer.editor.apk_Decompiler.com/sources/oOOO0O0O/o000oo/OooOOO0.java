package oOOO0O0O.o000OO;

import androidx.compose.ui.input.pointer.PointerEventPass;
import androidx.compose.ui.node.R7N8DF4OVS;
import oOOO0O0O.o0000OO.C1174OooO0Oo;
import oOOO0O0O.o000Ooo.C1488OyIbF7L6XB;

public abstract class OooOOO0 {
    private boolean isAttached;
    private C1174OooO0Oo layoutCoordinates;

    public boolean OooOoo0() {
        return false;
    }

    public final C1174OooO0Oo OooooO0() {
        return this.layoutCoordinates;
    }

    public final long OooooOO() {
        C1174OooO0Oo oooO0Oo = this.layoutCoordinates;
        return oooO0Oo != null ? ((R7N8DF4OVS) oooO0Oo).OooOO0O() : C1488OyIbF7L6XB.Zero;
    }

    public final boolean OooooOo() {
        return this.isAttached;
    }

    public abstract void Oooooo(OooO0O0 oooO0O0, PointerEventPass pointerEventPass, long j);

    public abstract void Oooooo0();

    public final void OoooooO(boolean z) {
        this.isAttached = z;
    }

    public final void Ooooooo(R7N8DF4OVS r7n8df4ovs) {
        this.layoutCoordinates = r7n8df4ovs;
    }
}
