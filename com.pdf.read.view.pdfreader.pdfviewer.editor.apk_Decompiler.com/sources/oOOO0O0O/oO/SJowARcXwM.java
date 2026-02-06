package oOOO0O0O.oO;

import oOOO0O0O.oO0oooOo.C8817OooO0o;
import oOOO0O0O.oO0oooOo.C8825OooOOO0;
import oOOO0O0O.oO0oooOo.C8827OooOOOo;
import oOOO0O0O.oO0oooOo.C8833OooOo00;
import oOOO0O0O.oO0oooOo.C8862OoooOoO;
import oOOO0O0O.oO0oooOo.C8875SJowARcXwM;
import oOOO0O0O.oO0oooOo.C8877cWbN6pumKk;

public final class SJowARcXwM extends C8817OooO0o {
    private final cWbN6pumKk sessionEncryptedKey;
    private final OyIbF7L6XB transportParameters;

    public SJowARcXwM(C8827OooOOOo oooOOOo) {
        C8877cWbN6pumKk OooOOOO = oooOOOo.OooOOOO(0);
        this.sessionEncryptedKey = OooOOOO instanceof cWbN6pumKk ? (cWbN6pumKk) OooOOOO : OooOOOO != null ? new cWbN6pumKk(C8827OooOOOo.OooOOO0(OooOOOO)) : null;
        this.transportParameters = new OyIbF7L6XB(C8827OooOOOo.OooOOO(C8833OooOo00.OooOOO0(oooOOOo.OooOOOO(1)), false));
    }

    public final C8825OooOOO0 BsUTWEAMAI() {
        C8875SJowARcXwM sJowARcXwM = new C8875SJowARcXwM(2);
        sJowARcXwM.HISPj7KHQ7(this.sessionEncryptedKey);
        OyIbF7L6XB oyIbF7L6XB = this.transportParameters;
        if (oyIbF7L6XB != null) {
            sJowARcXwM.HISPj7KHQ7(new C8833OooOo00(false, 0, oyIbF7L6XB));
        }
        return new C8862OoooOoO(sJowARcXwM);
    }

    public final cWbN6pumKk OooO00o() {
        return this.sessionEncryptedKey;
    }

    public final OyIbF7L6XB OooO0O0() {
        return this.transportParameters;
    }
}
