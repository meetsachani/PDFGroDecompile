package oOOO0O0O.oOo0000O;

import io.grpc.ConnectivityState;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;
import oOOO0O0O.oO00ooOo.C7569OooOOo0;
import oOOO0O0O.oO00ooOo.C7599OoooOo0;
import oOOO0O0O.oO00ooOo.C7604OooooO0;
import oOOO0O0O.oO00ooOo.C7605OooooOO;
import oOOO0O0O.oO00ooOo.C7607Oooooo;
import oOOO0O0O.oO00ooOo.C7609OoooooO;
import oOOO0O0O.oO00ooOo.C7610Ooooooo;
import oOOO0O0O.oO00ooOo.C7622o0000oO;
import oOOO0O0O.oO00ooOo.C7629ooOO;
import oOOO0O0O.oO0O000.C7670OooOO0o;
import oOOO0O0O.oO0O000.R7N8DF4OVS;

/* renamed from: oOOO0O0O.oOo0000O.o000Ooo0  reason: case insensitive filesystem */
public final class C9685o000Ooo0 extends C7629ooOO {
    private ConnectivityState currentState = ConnectivityState.IDLE;
    /* access modifiers changed from: private */
    public final C7604OooooO0 helper;
    private C7609OoooooO subchannel;

    public C9685o000Ooo0(C7604OooooO0 oooooO0) {
        C5505OooOOO0.OoooO0O(oooooO0, "helper");
        this.helper = oooooO0;
    }

    public static void cWbN6pumKk(C9685o000Ooo0 o000ooo0, C7609OoooooO ooooooO, C7569OooOOo0 oooOOo0) {
        C7610Ooooooo ooooooo;
        C7610Ooooooo o000oooo;
        o000ooo0.getClass();
        ConnectivityState Wja3o2vx62 = oooOOo0.Wja3o2vx62();
        if (Wja3o2vx62 != ConnectivityState.SHUTDOWN) {
            ConnectivityState connectivityState = ConnectivityState.TRANSIENT_FAILURE;
            if (Wja3o2vx62 == connectivityState || Wja3o2vx62 == ConnectivityState.IDLE) {
                o000ooo0.helper.BsUTWEAMAI();
            }
            if (o000ooo0.currentState == connectivityState) {
                if (Wja3o2vx62 != ConnectivityState.CONNECTING) {
                    if (Wja3o2vx62 == ConnectivityState.IDLE) {
                        o000ooo0.BsUTWEAMAI();
                        return;
                    }
                } else {
                    return;
                }
            }
            int i = C9680o000Oo0o.HISPj7KHQ7[Wja3o2vx62.ordinal()];
            if (i != 1) {
                if (i == 2) {
                    ooooooo = new C9682o000OoOO(C7605OooooOO.R7N8DF4OVS());
                } else if (i == 3) {
                    o000oooo = new C9682o000OoOO(C7605OooooOO.cWbN6pumKk(ooooooO, (C7670OooOO0o) null));
                } else if (i == 4) {
                    ooooooo = new C9682o000OoOO(C7605OooooOO.BsUTWEAMAI(oooOOo0.eyd3OXAZgV()));
                } else {
                    throw new IllegalArgumentException("Unsupported state:" + Wja3o2vx62);
                }
                o000ooo0.currentState = Wja3o2vx62;
                o000ooo0.helper.R7N8DF4OVS(Wja3o2vx62, ooooooo);
            }
            o000oooo = new C9683o000OoOo(o000ooo0, ooooooO);
            ooooooo = o000oooo;
            o000ooo0.currentState = Wja3o2vx62;
            o000ooo0.helper.R7N8DF4OVS(Wja3o2vx62, ooooooo);
        }
    }

    public final void BsUTWEAMAI() {
        C7609OoooooO ooooooO = this.subchannel;
        if (ooooooO != null) {
            ooooooO.R7N8DF4OVS();
        }
    }

    public final C7622o0000oO HISPj7KHQ7(C7607Oooooo oooooo) {
        Boolean bool;
        List HISPj7KHQ7 = oooooo.HISPj7KHQ7();
        if (HISPj7KHQ7.isEmpty()) {
            C7622o0000oO o0000oo = C7622o0000oO.OooO00o;
            C7622o0000oO OooO0OO = o0000oo.OooO0OO("NameResolver returned no usable address. addrs=" + oooooo.HISPj7KHQ7() + ", attrs=" + oooooo.Wja3o2vx62());
            eyd3OXAZgV(OooO0OO);
            return OooO0OO;
        }
        if ((oooooo.eyd3OXAZgV() instanceof C9677o000Oo) && (bool = ((C9677o000Oo) oooooo.eyd3OXAZgV()).HISPj7KHQ7) != null && bool.booleanValue()) {
            ArrayList arrayList = new ArrayList(HISPj7KHQ7);
            Collections.shuffle(arrayList, new Random());
            HISPj7KHQ7 = arrayList;
        }
        C7609OoooooO ooooooO = this.subchannel;
        if (ooooooO == null) {
            C7604OooooO0 oooooO0 = this.helper;
            C7599OoooOo0 ooooOo0 = new C7599OoooOo0();
            ooooOo0.DxDJysLV5r(HISPj7KHQ7);
            C7609OoooooO HISPj7KHQ72 = oooooO0.HISPj7KHQ7(ooooOo0.eyd3OXAZgV());
            HISPj7KHQ72.SJowARcXwM(new R7N8DF4OVS(1, this, HISPj7KHQ72));
            this.subchannel = HISPj7KHQ72;
            ConnectivityState connectivityState = ConnectivityState.CONNECTING;
            C9682o000OoOO o000oooo = new C9682o000OoOO(C7605OooooOO.cWbN6pumKk(HISPj7KHQ72, (C7670OooOO0o) null));
            this.currentState = connectivityState;
            this.helper.R7N8DF4OVS(connectivityState, o000oooo);
            HISPj7KHQ72.R7N8DF4OVS();
        } else {
            ooooooO.OyIbF7L6XB(HISPj7KHQ7);
        }
        return C7622o0000oO.HISPj7KHQ7;
    }

    public final void R7N8DF4OVS() {
        C7609OoooooO ooooooO = this.subchannel;
        if (ooooooO != null) {
            ooooooO.cWbN6pumKk();
        }
    }

    public final void eyd3OXAZgV(C7622o0000oO o0000oo) {
        C7609OoooooO ooooooO = this.subchannel;
        if (ooooooO != null) {
            ooooooO.cWbN6pumKk();
            this.subchannel = null;
        }
        ConnectivityState connectivityState = ConnectivityState.TRANSIENT_FAILURE;
        C9682o000OoOO o000oooo = new C9682o000OoOO(C7605OooooOO.BsUTWEAMAI(o0000oo));
        this.currentState = connectivityState;
        this.helper.R7N8DF4OVS(connectivityState, o000oooo);
    }
}
