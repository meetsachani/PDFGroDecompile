package oOOO0O0O.oO;

import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.oO0oooOo.C8812OooO;
import oOOO0O0O.oO0oooOo.C8817OooO0o;
import oOOO0O0O.oO0oooOo.C8821OooOO0;
import oOOO0O0O.oO0oooOo.C8825OooOOO0;
import oOOO0O0O.oO0oooOo.C8827OooOOOo;
import oOOO0O0O.oO0oooOo.C8833OooOo00;
import oOOO0O0O.oO0oooOo.C8862OoooOoO;
import oOOO0O0O.oO0oooOo.C8875SJowARcXwM;
import oOOO0O0O.oOO000oo.C8900eyd3OXAZgV;
import oOOO0O0O.oOO00OOO.OooOOO;

public final class OyIbF7L6XB extends C8817OooO0o {
    private final C8812OooO encryptionParamSet;
    private final OooOOO ephemeralPublicKey;
    private final byte[] ukm;

    public OyIbF7L6XB(C8827OooOOOo oooOOOo) {
        if (oooOOOo.size() == 2) {
            this.encryptionParamSet = C8812OooO.OooOOOO(oooOOOo.OooOOOO(0));
            this.ukm = C8821OooOO0.OooOO0O(oooOOOo.OooOOOO(1)).o0000OO0;
            this.ephemeralPublicKey = null;
        } else if (oooOOOo.size() == 3) {
            this.encryptionParamSet = C8812OooO.OooOOOO(oooOOOo.OooOOOO(0));
            this.ephemeralPublicKey = OooOOO.OooO0OO(C8827OooOOOo.OooOOO(C8833OooOo00.OooOOO0(oooOOOo.OooOOOO(1)), false));
            this.ukm = C8821OooOO0.OooOO0O(oooOOOo.OooOOOO(2)).o0000OO0;
        } else {
            throw new IllegalArgumentException(C8900eyd3OXAZgV.DxDJysLV5r(oooOOOo, new StringBuilder("unknown sequence length: ")));
        }
    }

    public final C8825OooOOO0 BsUTWEAMAI() {
        C8875SJowARcXwM sJowARcXwM = new C8875SJowARcXwM(3);
        sJowARcXwM.HISPj7KHQ7(this.encryptionParamSet);
        OooOOO oooOOO = this.ephemeralPublicKey;
        if (oooOOO != null) {
            sJowARcXwM.HISPj7KHQ7(new C8833OooOo00(false, 0, oooOOO));
        }
        sJowARcXwM.HISPj7KHQ7(new C8821OooOO0(this.ukm));
        return new C8862OoooOoO(sJowARcXwM);
    }

    public final C8812OooO OooO00o() {
        return this.encryptionParamSet;
    }

    public final OooOOO OooO0O0() {
        return this.ephemeralPublicKey;
    }

    public final byte[] OooO0OO() {
        return C3607eyd3OXAZgV.OooO0o(this.ukm);
    }
}
