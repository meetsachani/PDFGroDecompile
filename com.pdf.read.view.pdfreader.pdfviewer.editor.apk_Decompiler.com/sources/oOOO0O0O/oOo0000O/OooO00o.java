package oOOO0O0O.oOo0000O;

import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import io.grpc.internal.OooO0OO;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;
import oOOO0O0O.o0oO0Ooo.C4815DxDJysLV5r;
import oOOO0O0O.oO00ooOo.C7571OooOo;
import oOOO0O0O.oO00ooo0.OooO;

public final class OooO00o implements C9629Oooo0oo {
    /* access modifiers changed from: private */
    public final OooO0OO appListener;
    /* access modifiers changed from: private */
    public final OooO0OO deframer;
    private final o000Oo0 storedListener;

    public OooO00o(o000Oo0 o000oo0, BsUTWEAMAI bsUTWEAMAI, OooO0OO oooO0OO) {
        C5505OooOOO0.OoooO0O(o000oo0, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        o00O0OO o00o0oo = new o00O0OO(o000oo0);
        this.storedListener = o00o0oo;
        OooO0OO oooO0OO2 = new OooO0OO(o00o0oo, bsUTWEAMAI);
        this.appListener = oooO0OO2;
        oooO0OO.OooOo0o(oooO0OO2);
        this.deframer = oooO0OO;
    }

    public final void DxDJysLV5r(int i) {
        this.deframer.DxDJysLV5r(i);
    }

    public final void OyIbF7L6XB(C7571OooOo oooOo) {
        this.deframer.OyIbF7L6XB(oooOo);
    }

    public final void Wja3o2vx62(OooO oooO) {
        this.storedListener.HISPj7KHQ7(new SJowARcXwM(this, new C4815DxDJysLV5r(14, this, oooO), new cWbN6pumKk(oooO)));
    }

    public final void close() {
        this.deframer.OooOoOO();
        this.storedListener.HISPj7KHQ7(new OyIbF7L6XB(this, new R7N8DF4OVS(this, 2)));
    }

    public final void eyd3OXAZgV() {
        this.storedListener.HISPj7KHQ7(new OyIbF7L6XB(this, new R7N8DF4OVS(this, 1)));
    }

    public final void request() {
        this.storedListener.HISPj7KHQ7(new OyIbF7L6XB(this, new R7N8DF4OVS(this, 0)));
    }
}
