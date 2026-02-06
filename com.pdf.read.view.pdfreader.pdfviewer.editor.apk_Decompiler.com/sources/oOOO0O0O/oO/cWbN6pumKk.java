package oOOO0O0O.oO;

import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.oO0oooOo.C8817OooO0o;
import oOOO0O0O.oO0oooOo.C8821OooOO0;
import oOOO0O0O.oO0oooOo.C8825OooOOO0;
import oOOO0O0O.oO0oooOo.C8827OooOOOo;
import oOOO0O0O.oO0oooOo.C8833OooOo00;
import oOOO0O0O.oO0oooOo.C8862OoooOoO;
import oOOO0O0O.oO0oooOo.C8875SJowARcXwM;
import oOOO0O0O.oOO000oo.C8900eyd3OXAZgV;

public final class cWbN6pumKk extends C8817OooO0o {
    private final byte[] encryptedKey;
    private final byte[] macKey;
    private final byte[] maskKey;

    public cWbN6pumKk(C8827OooOOOo oooOOOo) {
        if (oooOOOo.size() == 2) {
            this.encryptedKey = C3607eyd3OXAZgV.OooO0o(C8821OooOO0.OooOO0O(oooOOOo.OooOOOO(0)).o0000OO0);
            this.macKey = C3607eyd3OXAZgV.OooO0o(C8821OooOO0.OooOO0O(oooOOOo.OooOOOO(1)).o0000OO0);
            this.maskKey = null;
        } else if (oooOOOo.size() == 3) {
            this.encryptedKey = C3607eyd3OXAZgV.OooO0o(C8821OooOO0.OooOO0O(oooOOOo.OooOOOO(0)).o0000OO0);
            this.maskKey = C3607eyd3OXAZgV.OooO0o(C8821OooOO0.OooOO0o(C8833OooOo00.OooOOO0(oooOOOo.OooOOOO(1)), false).o0000OO0);
            this.macKey = C3607eyd3OXAZgV.OooO0o(C8821OooOO0.OooOO0O(oooOOOo.OooOOOO(2)).o0000OO0);
        } else {
            throw new IllegalArgumentException(C8900eyd3OXAZgV.DxDJysLV5r(oooOOOo, new StringBuilder("unknown sequence length: ")));
        }
    }

    public final C8825OooOOO0 BsUTWEAMAI() {
        C8875SJowARcXwM sJowARcXwM = new C8875SJowARcXwM(3);
        sJowARcXwM.HISPj7KHQ7(new C8821OooOO0(this.encryptedKey));
        if (this.maskKey != null) {
            sJowARcXwM.HISPj7KHQ7(new C8833OooOo00(false, 0, new C8821OooOO0(this.encryptedKey)));
        }
        sJowARcXwM.HISPj7KHQ7(new C8821OooOO0(this.macKey));
        return new C8862OoooOoO(sJowARcXwM);
    }

    public final byte[] OooO00o() {
        return C3607eyd3OXAZgV.OooO0o(this.encryptedKey);
    }

    public final byte[] OooO0O0() {
        return C3607eyd3OXAZgV.OooO0o(this.macKey);
    }
}
