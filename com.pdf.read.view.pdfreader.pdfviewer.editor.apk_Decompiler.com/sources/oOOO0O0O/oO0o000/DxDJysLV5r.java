package oOOO0O0O.oO0O000;

import io.grpc.ConnectivityState;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;
import oOOO0O0O.oO00ooOo.C7604OooooO0;
import oOOO0O0O.oO00ooOo.C7610Ooooooo;
import oOOO0O0O.oO00ooOo.C7629ooOO;

public final class DxDJysLV5r extends HISPj7KHQ7 {
    public C7629ooOO HISPj7KHQ7;
    public final /* synthetic */ BsUTWEAMAI Wja3o2vx62;

    public DxDJysLV5r(BsUTWEAMAI bsUTWEAMAI) {
        this.Wja3o2vx62 = bsUTWEAMAI;
    }

    public final void R7N8DF4OVS(ConnectivityState connectivityState, C7610Ooooooo ooooooo) {
        C7629ooOO oooo = this.HISPj7KHQ7;
        BsUTWEAMAI bsUTWEAMAI = this.Wja3o2vx62;
        if (oooo == bsUTWEAMAI.pendingLb) {
            C5505OooOOO0.OoooOoO(bsUTWEAMAI.currentLbIsReady, "there's pending lb while current lb has been out of READY");
            bsUTWEAMAI.pendingState = connectivityState;
            bsUTWEAMAI.pendingPicker = ooooooo;
            if (connectivityState == ConnectivityState.READY) {
                bsUTWEAMAI.OooO0oO();
            }
        } else if (this.HISPj7KHQ7 == bsUTWEAMAI.currentLb) {
            bsUTWEAMAI.currentLbIsReady = connectivityState == ConnectivityState.READY;
            if (bsUTWEAMAI.currentLbIsReady || bsUTWEAMAI.pendingLb == bsUTWEAMAI.defaultBalancer) {
                bsUTWEAMAI.helper.R7N8DF4OVS(connectivityState, ooooooo);
            } else {
                bsUTWEAMAI.OooO0oO();
            }
        }
    }

    public final C7604OooooO0 cWbN6pumKk() {
        return this.Wja3o2vx62.helper;
    }
}
