package oOOO0O0O.OooOoO0;

import oOOO0O0O.OooOo0O.C0456R7N8DF4OVS;
import oOOO0O0O.OooOo0O.cWbN6pumKk;

public final class OooO00o implements Runnable {
    public final /* synthetic */ OooOO0O o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ OooO00o(OooOO0O oooOO0O, int i) {
        this.o0000OO0 = i;
        this.o0000OO = oooOO0O;
    }

    public final void run() {
        switch (this.o0000OO0) {
            case 0:
                OooOO0O oooOO0O = this.o0000OO;
                if ((oooOO0O.o0000o0O & 1) != 0) {
                    oooOO0O.OooOOO(0);
                }
                if ((oooOO0O.o0000o0O & 4096) != 0) {
                    oooOO0O.OooOOO(108);
                }
                oooOO0O.o0000o0o = false;
                oooOO0O.o0000o0O = 0;
                return;
            default:
                OooOO0O oooOO0O2 = this.o0000OO;
                oooOO0O2.o0000OO.showAtLocation(oooOO0O2.o0000OOO, 55, 0, 0);
                cWbN6pumKk cwbn6pumkk = oooOO0O2.o0000OoO;
                if (cwbn6pumkk != null) {
                    cwbn6pumkk.Wja3o2vx62();
                }
                if (oooOO0O2.OooOoO0()) {
                    oooOO0O2.o0000OOO.setAlpha(0.0f);
                    cWbN6pumKk HISPj7KHQ7 = C0456R7N8DF4OVS.HISPj7KHQ7(oooOO0O2.o0000OOO);
                    HISPj7KHQ7.HISPj7KHQ7(1.0f);
                    oooOO0O2.o0000OoO = HISPj7KHQ7;
                    HISPj7KHQ7.eyd3OXAZgV(new OooO0OO(this, 0));
                    return;
                }
                oooOO0O2.o0000OOO.setAlpha(1.0f);
                oooOO0O2.o0000OOO.setVisibility(0);
                return;
        }
    }
}
