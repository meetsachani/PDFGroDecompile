package oOOO0O0O.o0000oo0;

import androidx.compose.ui.text.input.Wja3o2vx62;
import java.util.List;
import oOOO0O0O.o0000o0O.BsUTWEAMAI;
import oOOO0O0O.o0000o0O.DxDJysLV5r;
import oOOO0O0O.o0000o0O.OooOOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o0000oo0.BsUTWEAMAI  reason: case insensitive filesystem */
public final class C1367BsUTWEAMAI {
    private C1389R7N8DF4OVS mBuffer;
    private Wja3o2vx62 mBufferState;

    public C1367BsUTWEAMAI() {
        Wja3o2vx62 wja3o2vx62 = new Wja3o2vx62(BsUTWEAMAI.Wja3o2vx62(), OooOOO0.Zero, (OooOOO0) null);
        this.mBufferState = wja3o2vx62;
        this.mBuffer = new C1389R7N8DF4OVS(wja3o2vx62.eyd3OXAZgV(), this.mBufferState.BsUTWEAMAI());
    }

    public final Wja3o2vx62 HISPj7KHQ7(List list) {
        C8255OooO0o0.OooOOO0(list, "editCommands");
        int size = list.size();
        for (int i = 0; i < size; i++) {
            ((C1368DxDJysLV5r) list.get(i)).HISPj7KHQ7(this.mBuffer);
        }
        Wja3o2vx62 wja3o2vx62 = new Wja3o2vx62(this.mBuffer.OooO0oO(), this.mBuffer.OyIbF7L6XB(), this.mBuffer.DxDJysLV5r());
        this.mBufferState = wja3o2vx62;
        return wja3o2vx62;
    }

    public final void Wja3o2vx62(Wja3o2vx62 wja3o2vx62, C1384OooOOOO oooOOOO) {
        C8255OooO0o0.OooOOO0(wja3o2vx62, "value");
        boolean z = true;
        boolean z2 = !C8255OooO0o0.OooO0o(wja3o2vx62.DxDJysLV5r(), this.mBuffer.DxDJysLV5r());
        boolean z3 = false;
        if (!C8255OooO0o0.OooO0o(this.mBufferState.eyd3OXAZgV(), wja3o2vx62.eyd3OXAZgV())) {
            this.mBuffer = new C1389R7N8DF4OVS(wja3o2vx62.eyd3OXAZgV(), wja3o2vx62.BsUTWEAMAI());
        } else if (!OooOOO0.Wja3o2vx62(this.mBufferState.BsUTWEAMAI(), wja3o2vx62.BsUTWEAMAI())) {
            this.mBuffer.OooO0o(OooOOO0.BsUTWEAMAI(wja3o2vx62.BsUTWEAMAI()), OooOOO0.DxDJysLV5r(wja3o2vx62.BsUTWEAMAI()));
            z3 = true;
            z = false;
        } else {
            z = false;
        }
        if (wja3o2vx62.DxDJysLV5r() == null) {
            this.mBuffer.HISPj7KHQ7();
        } else if (!OooOOO0.eyd3OXAZgV(wja3o2vx62.DxDJysLV5r().SJowARcXwM())) {
            this.mBuffer.OooO0o0(OooOOO0.BsUTWEAMAI(wja3o2vx62.DxDJysLV5r().SJowARcXwM()), OooOOO0.DxDJysLV5r(wja3o2vx62.DxDJysLV5r().SJowARcXwM()));
        }
        if (z || (!z3 && z2)) {
            this.mBuffer.HISPj7KHQ7();
            wja3o2vx62 = Wja3o2vx62.Wja3o2vx62(wja3o2vx62, (DxDJysLV5r) null, 0, 3);
        }
        Wja3o2vx62 wja3o2vx622 = this.mBufferState;
        this.mBufferState = wja3o2vx62;
        if (oooOOOO != null) {
            oooOOOO.eyd3OXAZgV(wja3o2vx622, wja3o2vx62);
        }
    }

    public final Wja3o2vx62 eyd3OXAZgV() {
        return this.mBufferState;
    }
}
