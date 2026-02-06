package oOOO0O0O.oOo0000O;

import io.grpc.ConnectivityState;
import io.grpc.internal.HISPj7KHQ7;
import io.grpc.internal.OooO00o;
import java.util.concurrent.ScheduledExecutorService;
import oOOO0O0O.o0OOO0O0.Wja3o2vx62;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;
import oOOO0O0O.oO00ooOo.C7555OooO0OO;
import oOOO0O0O.oO00ooOo.C7601OoooOoo;
import oOOO0O0O.oO00ooOo.C7604OooooO0;
import oOOO0O0O.oO00ooOo.C7609OoooooO;
import oOOO0O0O.oO00ooOo.C7610Ooooooo;
import oOOO0O0O.oO00ooOo.o0000OO0;

/* renamed from: oOOO0O0O.oOo0000O.o0000OOo  reason: case insensitive filesystem */
public final class C9655o0000OOo extends C7604OooooO0 {
    public HISPj7KHQ7 HISPj7KHQ7;
    public final /* synthetic */ OooO00o Wja3o2vx62;

    public C9655o0000OOo(OooO00o oooO00o) {
        this.Wja3o2vx62 = oooO00o;
    }

    public final void BsUTWEAMAI() {
        OooO00o oooO00o = this.Wja3o2vx62;
        oooO00o.HISPj7KHQ7.DxDJysLV5r();
        oooO00o.HISPj7KHQ7.execute(new Wja3o2vx62(this, 19));
    }

    public final o0000OO0 DxDJysLV5r() {
        return this.Wja3o2vx62.HISPj7KHQ7;
    }

    public final C7609OoooooO HISPj7KHQ7(C7601OoooOoo ooooOoo) {
        OooO00o oooO00o = this.Wja3o2vx62;
        oooO00o.HISPj7KHQ7.DxDJysLV5r();
        C5505OooOOO0.OoooOoO(!oooO00o.terminating, "Channel is being terminated");
        return new C9660o0000o(oooO00o, ooooOoo);
    }

    public final void R7N8DF4OVS(ConnectivityState connectivityState, C7610Ooooooo ooooooo) {
        OooO00o oooO00o = this.Wja3o2vx62;
        oooO00o.HISPj7KHQ7.DxDJysLV5r();
        C5505OooOOO0.OoooO0O(connectivityState, "newState");
        C5505OooOOO0.OoooO0O(ooooooo, "newPicker");
        oooO00o.HISPj7KHQ7.execute(new oOOO0O0O.OooOOoo.OooO00o(this, ooooooo, connectivityState, false, 11));
    }

    public final C7555OooO0OO Wja3o2vx62() {
        return this.Wja3o2vx62.channelLogger;
    }

    public final ScheduledExecutorService eyd3OXAZgV() {
        return this.Wja3o2vx62.scheduledExecutor;
    }
}
