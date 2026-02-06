package oOOO0O0O.OooOoO0;

import android.view.Window;
import oOOO0O0O.OooOooO.C0494OooO0oO;
import oOOO0O0O.OooOooO.C0500cWbN6pumKk;

public final class OooOO0 implements C0494OooO0oO {
    public final /* synthetic */ OooOO0O o0000OO0;

    public OooOO0(OooOO0O oooOO0O) {
        this.o0000OO0 = oooOO0O;
    }

    public final void HISPj7KHQ7(C0500cWbN6pumKk cwbn6pumkk, boolean z) {
        C0500cWbN6pumKk OooO = cwbn6pumkk.OooO();
        boolean z2 = OooO != cwbn6pumkk;
        if (z2) {
            cwbn6pumkk = OooO;
        }
        OooOO0O oooOO0O = this.o0000OO0;
        OooO OooOOOo = oooOO0O.OooOOOo(cwbn6pumkk);
        if (OooOOOo == null) {
            return;
        }
        if (z2) {
            oooOO0O.OooO(OooOOOo.DxDJysLV5r, OooOOOo, OooO);
            oooOO0O.OooOO0(OooOOOo, true);
            return;
        }
        oooOO0O.OooOO0(OooOOOo, z);
    }

    public final boolean Wja3o2vx62(C0500cWbN6pumKk cwbn6pumkk) {
        Window.Callback callback;
        if (cwbn6pumkk != null) {
            return true;
        }
        OooOO0O oooOO0O = this.o0000OO0;
        if (!oooOO0O.o0000o0 || (callback = oooOO0O.o000O000.getCallback()) == null || oooOO0O.o0000o) {
            return true;
        }
        callback.onMenuOpened(108, cwbn6pumkk);
        return true;
    }
}
