package oOOO0O0O.oOo0000O;

import io.grpc.internal.OooO00o;
import oOOO0O0O.o0OOO0O0.Wja3o2vx62;
import oOOO0O0O.oO00ooOo.C7610Ooooooo;

public final class o0000OO0 implements C9614OooOoO {
    public volatile o00O0000 HISPj7KHQ7;
    public final /* synthetic */ OooO00o Wja3o2vx62;

    public o0000OO0(OooO00o oooO00o) {
        this.Wja3o2vx62 = oooO00o;
    }

    public final Oooo000 HISPj7KHQ7(C9687o000Oooo o000oooo) {
        OooO00o oooO00o = this.Wja3o2vx62;
        C7610Ooooooo OooO0O0 = oooO00o.subchannelPicker;
        if (oooO00o.shutdown.get()) {
            return oooO00o.delayedTransport;
        }
        if (OooO0O0 == null) {
            oooO00o.HISPj7KHQ7.execute(new Wja3o2vx62(this, 17));
            return oooO00o.delayedTransport;
        }
        Oooo000 cWbN6pumKk = oo000o.cWbN6pumKk(OooO0O0.HISPj7KHQ7(o000oooo), o000oooo.HISPj7KHQ7().OooO00o());
        return cWbN6pumKk != null ? cWbN6pumKk : oooO00o.delayedTransport;
    }
}
