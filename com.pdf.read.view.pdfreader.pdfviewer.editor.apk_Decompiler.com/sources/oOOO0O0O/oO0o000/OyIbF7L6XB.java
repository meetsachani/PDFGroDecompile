package oOOO0O0O.oO0O000;

import io.grpc.ConnectivityState;
import oOOO0O0O.oO00ooOo.C7604OooooO0;
import oOOO0O0O.oO00ooOo.C7610Ooooooo;

public final class OyIbF7L6XB extends HISPj7KHQ7 {
    public final /* synthetic */ OooO00o HISPj7KHQ7;

    public OyIbF7L6XB(OooO00o oooO00o) {
        this.HISPj7KHQ7 = oooO00o;
    }

    public final void R7N8DF4OVS(ConnectivityState connectivityState, C7610Ooooooo ooooooo) {
        OooO00o oooO00o = this.HISPj7KHQ7;
        if (oooO00o.HISPj7KHQ7.childLbStates.containsKey(oooO00o.key)) {
            oooO00o.currentState = connectivityState;
            oooO00o.currentPicker = ooooooo;
            if (!oooO00o.deactivated) {
                OooO0OO oooO0OO = oooO00o.HISPj7KHQ7;
                if (!oooO0OO.BsUTWEAMAI) {
                    if (connectivityState == ConnectivityState.IDLE) {
                        oooO00o.lb.BsUTWEAMAI();
                    }
                    oooO0OO.OooO0o0();
                }
            }
        }
    }

    public final C7604OooooO0 cWbN6pumKk() {
        return this.HISPj7KHQ7.HISPj7KHQ7.helper;
    }
}
