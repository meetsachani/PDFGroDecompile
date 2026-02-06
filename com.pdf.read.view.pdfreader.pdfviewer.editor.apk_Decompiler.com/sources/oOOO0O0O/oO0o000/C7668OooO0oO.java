package oOOO0O0O.oO0O000;

import io.grpc.ConnectivityState;
import java.util.List;
import oOOO0O0O.oO00ooOo.C7578OooOoOO;
import oOOO0O0O.oO00ooOo.C7601OoooOoo;
import oOOO0O0O.oO00ooOo.C7604OooooO0;
import oOOO0O0O.oO00ooOo.C7609OoooooO;
import oOOO0O0O.oO00ooOo.C7610Ooooooo;

/* renamed from: oOOO0O0O.oO0O000.OooO0oO  reason: case insensitive filesystem */
public final class C7668OooO0oO extends HISPj7KHQ7 {
    public final /* synthetic */ C7672OooOOo HISPj7KHQ7;
    private C7604OooooO0 delegate;

    public C7668OooO0oO(C7672OooOOo oooOOo, C7604OooooO0 oooooO0) {
        this.HISPj7KHQ7 = oooOOo;
        this.delegate = new SJowARcXwM(oooooO0);
    }

    public final C7609OoooooO HISPj7KHQ7(C7601OoooOoo ooooOoo) {
        C7604OooooO0 oooooO0 = this.delegate;
        C7672OooOOo oooOOo = this.HISPj7KHQ7;
        OooOOOO oooOOOO = new OooOOOO(oooOOo, ooooOoo, oooooO0);
        List HISPj7KHQ72 = ooooOoo.HISPj7KHQ7();
        if (C7672OooOOo.OooO00o(HISPj7KHQ72) && oooOOo.BsUTWEAMAI.containsKey(((C7578OooOoOO) HISPj7KHQ72.get(0)).HISPj7KHQ7().get(0))) {
            C7667OooO0o0 oooO0o0 = (C7667OooO0o0) oooOOo.BsUTWEAMAI.get(((C7578OooOoOO) HISPj7KHQ72.get(0)).HISPj7KHQ7().get(0));
            oooO0o0.Wja3o2vx62(oooOOOO);
            if (oooO0o0.ejectionTimeNanos != null) {
                oooOOOO.OooO0o0();
            }
        }
        return oooOOOO;
    }

    public final void R7N8DF4OVS(ConnectivityState connectivityState, C7610Ooooooo ooooooo) {
        this.delegate.R7N8DF4OVS(connectivityState, new OooOOO0(ooooooo));
    }

    public final C7604OooooO0 cWbN6pumKk() {
        return this.delegate;
    }
}
