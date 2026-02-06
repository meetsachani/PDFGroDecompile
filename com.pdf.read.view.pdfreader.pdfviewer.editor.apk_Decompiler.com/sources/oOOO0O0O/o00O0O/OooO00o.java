package oOOO0O0O.o00O0O;

import androidx.compose.foundation.text.OooO0OO;
import androidx.compose.ui.node.R7N8DF4OVS;
import oOOO0O0O.o00000OO.eyd3OXAZgV;
import oOOO0O0O.o0000OO.C1174OooO0Oo;
import oOOO0O0O.o00Oo0.C2356OooO0Oo;
import oOOO0O0O.o00Oo0.C2361R7N8DF4OVS;
import oOOO0O0O.o00Oo0.OooO;
import oOOO0O0O.o00Oo0.OooOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class OooO00o implements C2361R7N8DF4OVS {
    private long lastPosition = eyd3OXAZgV.Zero;
    public final /* synthetic */ OooO o0000OO;
    public final /* synthetic */ OooO0OO o0000OO0;

    public OooO00o(OooO0OO oooO0OO, OooO oooO) {
        this.o0000OO0 = oooO0OO;
        this.o0000OO = oooO;
        int i = eyd3OXAZgV.HISPj7KHQ7;
    }

    public final boolean HISPj7KHQ7(long j, C2356OooO0Oo oooO0Oo) {
        C8255OooO0o0.OooOOO0(oooO0Oo, "adjustment");
        OooO0OO oooO0OO = this.o0000OO0;
        C1174OooO0Oo Wja3o2vx62 = oooO0OO.SJowARcXwM().Wja3o2vx62();
        if (Wja3o2vx62 == null || !((R7N8DF4OVS) Wja3o2vx62).o00000Oo()) {
            return false;
        }
        OooOO0 oooOO0 = (OooOO0) this.o0000OO;
        oooOO0.OyIbF7L6XB(Wja3o2vx62, j, oooO0Oo);
        this.lastPosition = j;
        return androidx.compose.foundation.text.selection.R7N8DF4OVS.Wja3o2vx62(oooOO0, oooO0OO.SJowARcXwM().cWbN6pumKk());
    }

    public final boolean OooO0OO(long j) {
        OooO0OO oooO0OO = this.o0000OO0;
        C1174OooO0Oo Wja3o2vx62 = oooO0OO.SJowARcXwM().Wja3o2vx62();
        if (Wja3o2vx62 == null) {
            return true;
        }
        if (!((R7N8DF4OVS) Wja3o2vx62).o00000Oo()) {
            return false;
        }
        long cWbN6pumKk = oooO0OO.SJowARcXwM().cWbN6pumKk();
        OooO oooO = this.o0000OO;
        if (!androidx.compose.foundation.text.selection.R7N8DF4OVS.Wja3o2vx62(oooO, cWbN6pumKk)) {
            return false;
        }
        if (!((OooOO0) oooO).R7N8DF4OVS(Wja3o2vx62, j, this.lastPosition, oOOO0O0O.o00Oo0.OooO0OO.DxDJysLV5r())) {
            return true;
        }
        this.lastPosition = j;
        return true;
    }

    public final boolean OooOO0O(long j, C2356OooO0Oo oooO0Oo) {
        C8255OooO0o0.OooOOO0(oooO0Oo, "adjustment");
        OooO0OO oooO0OO = this.o0000OO0;
        C1174OooO0Oo Wja3o2vx62 = oooO0OO.SJowARcXwM().Wja3o2vx62();
        if (Wja3o2vx62 != null) {
            if (!((R7N8DF4OVS) Wja3o2vx62).o00000Oo()) {
                return false;
            }
            long cWbN6pumKk = oooO0OO.SJowARcXwM().cWbN6pumKk();
            OooO oooO = this.o0000OO;
            if (!androidx.compose.foundation.text.selection.R7N8DF4OVS.Wja3o2vx62(oooO, cWbN6pumKk)) {
                return false;
            }
            if (((OooOO0) oooO).R7N8DF4OVS(Wja3o2vx62, j, this.lastPosition, oooO0Oo)) {
                this.lastPosition = j;
            }
        }
        return true;
    }
}
