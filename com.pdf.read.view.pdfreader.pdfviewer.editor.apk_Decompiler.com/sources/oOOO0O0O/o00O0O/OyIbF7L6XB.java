package oOOO0O0O.o00O0O;

import androidx.compose.foundation.text.OooO0OO;
import androidx.compose.ui.node.R7N8DF4OVS;
import oOOO0O0O.o00000OO.eyd3OXAZgV;
import oOOO0O0O.o0000OO.C1174OooO0Oo;
import oOOO0O0O.o00Oo0.OooO;
import oOOO0O0O.o00Oo0.OooOO0;

public final class OyIbF7L6XB implements OooO0OO {
    public final /* synthetic */ OooO0OO HISPj7KHQ7;
    public final /* synthetic */ OooO Wja3o2vx62;
    private long dragTotalDistance = eyd3OXAZgV.Zero;
    private long lastPosition = eyd3OXAZgV.Zero;

    public OyIbF7L6XB(OooO0OO oooO0OO, OooO oooO) {
        this.HISPj7KHQ7 = oooO0OO;
        this.Wja3o2vx62 = oooO;
        int i = eyd3OXAZgV.HISPj7KHQ7;
    }

    public final void DxDJysLV5r(long j) {
        OooO0OO oooO0OO = this.HISPj7KHQ7;
        C1174OooO0Oo Wja3o2vx622 = oooO0OO.SJowARcXwM().Wja3o2vx62();
        if (Wja3o2vx622 != null && ((R7N8DF4OVS) Wja3o2vx622).o00000Oo()) {
            long cWbN6pumKk = oooO0OO.SJowARcXwM().cWbN6pumKk();
            OooO oooO = this.Wja3o2vx62;
            if (androidx.compose.foundation.text.selection.R7N8DF4OVS.Wja3o2vx62(oooO, cWbN6pumKk)) {
                long OyIbF7L6XB = eyd3OXAZgV.OyIbF7L6XB(this.dragTotalDistance, j);
                this.dragTotalDistance = OyIbF7L6XB;
                long OyIbF7L6XB2 = eyd3OXAZgV.OyIbF7L6XB(this.lastPosition, OyIbF7L6XB);
                if (!OooO0OO.BsUTWEAMAI(oooO0OO, this.lastPosition, OyIbF7L6XB2)) {
                    if (((OooOO0) oooO).R7N8DF4OVS(Wja3o2vx622, OyIbF7L6XB2, this.lastPosition, oOOO0O0O.o00Oo0.OooO0OO.eyd3OXAZgV())) {
                        this.lastPosition = OyIbF7L6XB2;
                        this.dragTotalDistance = eyd3OXAZgV.Zero;
                    }
                }
            }
        }
    }

    public final void HISPj7KHQ7() {
    }

    public final void Wja3o2vx62(long j) {
        OooO0OO oooO0OO = this.HISPj7KHQ7;
        C1174OooO0Oo Wja3o2vx622 = oooO0OO.SJowARcXwM().Wja3o2vx62();
        OooO oooO = this.Wja3o2vx62;
        if (Wja3o2vx622 != null) {
            if (((R7N8DF4OVS) Wja3o2vx622).o00000Oo()) {
                if (OooO0OO.BsUTWEAMAI(oooO0OO, j, j)) {
                    ((OooOO0) oooO).SJowARcXwM(oooO0OO.SJowARcXwM().cWbN6pumKk());
                } else {
                    ((OooOO0) oooO).OyIbF7L6XB(Wja3o2vx622, j, oOOO0O0O.o00Oo0.OooO0OO.R7N8DF4OVS());
                }
                this.lastPosition = j;
            } else {
                return;
            }
        }
        if (androidx.compose.foundation.text.selection.R7N8DF4OVS.Wja3o2vx62(oooO, oooO0OO.SJowARcXwM().cWbN6pumKk())) {
            this.dragTotalDistance = eyd3OXAZgV.Zero;
        }
    }

    public final void eyd3OXAZgV() {
    }

    public final void onCancel() {
        long cWbN6pumKk = this.HISPj7KHQ7.SJowARcXwM().cWbN6pumKk();
        OooO oooO = this.Wja3o2vx62;
        if (androidx.compose.foundation.text.selection.R7N8DF4OVS.Wja3o2vx62(oooO, cWbN6pumKk)) {
            ((OooOO0) oooO).cWbN6pumKk();
        }
    }

    public final void onStop() {
        long cWbN6pumKk = this.HISPj7KHQ7.SJowARcXwM().cWbN6pumKk();
        OooO oooO = this.Wja3o2vx62;
        if (androidx.compose.foundation.text.selection.R7N8DF4OVS.Wja3o2vx62(oooO, cWbN6pumKk)) {
            ((OooOO0) oooO).cWbN6pumKk();
        }
    }
}
