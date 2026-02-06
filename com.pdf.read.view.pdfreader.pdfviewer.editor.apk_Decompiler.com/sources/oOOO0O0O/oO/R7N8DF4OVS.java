package oOOO0O0O.oO;

import oOOO0O0O.oO0oooOo.C8812OooO;
import oOOO0O0O.oO0oooOo.C8817OooO0o;
import oOOO0O0O.oO0oooOo.C8825OooOOO0;
import oOOO0O0O.oO0oooOo.C8827OooOOOo;
import oOOO0O0O.oO0oooOo.C8862OoooOoO;
import oOOO0O0O.oO0oooOo.C8875SJowARcXwM;
import oOOO0O0O.oO0oooOo.C8877cWbN6pumKk;

public final class R7N8DF4OVS extends C8817OooO0o {
    private C8812OooO digestParamSet;
    private C8812OooO encryptionParamSet;
    private C8812OooO publicKeyParamSet;

    public R7N8DF4OVS(C8812OooO oooO, C8812OooO oooO2) {
        this.publicKeyParamSet = oooO;
        this.digestParamSet = oooO2;
        this.encryptionParamSet = null;
    }

    /* JADX WARNING: type inference failed for: r0v1, types: [oOOO0O0O.oO.R7N8DF4OVS, java.lang.Object] */
    public static R7N8DF4OVS OooO0OO(C8877cWbN6pumKk cwbn6pumkk) {
        if (cwbn6pumkk instanceof R7N8DF4OVS) {
            return (R7N8DF4OVS) cwbn6pumkk;
        }
        if (cwbn6pumkk == null) {
            return null;
        }
        C8827OooOOOo OooOOO0 = C8827OooOOOo.OooOOO0(cwbn6pumkk);
        ? obj = new Object();
        obj.publicKeyParamSet = (C8812OooO) OooOOO0.OooOOOO(0);
        obj.digestParamSet = (C8812OooO) OooOOO0.OooOOOO(1);
        if (OooOOO0.size() > 2) {
            obj.encryptionParamSet = (C8812OooO) OooOOO0.OooOOOO(2);
        }
        return obj;
    }

    public final C8825OooOOO0 BsUTWEAMAI() {
        C8875SJowARcXwM sJowARcXwM = new C8875SJowARcXwM(3);
        sJowARcXwM.HISPj7KHQ7(this.publicKeyParamSet);
        sJowARcXwM.HISPj7KHQ7(this.digestParamSet);
        C8812OooO oooO = this.encryptionParamSet;
        if (oooO != null) {
            sJowARcXwM.HISPj7KHQ7(oooO);
        }
        return new C8862OoooOoO(sJowARcXwM);
    }

    public final C8812OooO OooO00o() {
        return this.digestParamSet;
    }

    public final C8812OooO OooO0O0() {
        return this.encryptionParamSet;
    }

    public final C8812OooO OooO0Oo() {
        return this.publicKeyParamSet;
    }

    public R7N8DF4OVS(C8812OooO oooO, C8812OooO oooO2, C8812OooO oooO3) {
        this.publicKeyParamSet = oooO;
        this.digestParamSet = oooO2;
        this.encryptionParamSet = oooO3;
    }
}
