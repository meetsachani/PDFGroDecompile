package oOOO0O0O.oOo00o00;

import oOOO0O0O.oO0oooOo.C8816OooO0Oo;
import oOOO0O0O.oO0oooOo.C8817OooO0o;
import oOOO0O0O.oO0oooOo.C8821OooOO0;
import oOOO0O0O.oO0oooOo.C8825OooOOO0;
import oOOO0O0O.oO0oooOo.C8827OooOOOo;
import oOOO0O0O.oO0oooOo.C8833OooOo00;
import oOOO0O0O.oO0oooOo.C8862OoooOoO;
import oOOO0O0O.oO0oooOo.C8875SJowARcXwM;
import oOOO0O0O.oOO00OOO.HISPj7KHQ7;

public final class cWbN6pumKk extends C8817OooO0o {
    private C8821OooOO0 encryptedKey;
    private R7N8DF4OVS kekid;
    private HISPj7KHQ7 keyEncryptionAlgorithm;
    private C8816OooO0Oo version;

    /* JADX WARNING: type inference failed for: r2v2, types: [oOOO0O0O.oOo00o00.cWbN6pumKk, java.lang.Object] */
    public static cWbN6pumKk OooO00o(C8833OooOo00 oooOo00, boolean z) {
        C8827OooOOOo OooOOO = C8827OooOOOo.OooOOO(oooOo00, z);
        if (OooOOO == null) {
            return null;
        }
        C8827OooOOOo OooOOO0 = C8827OooOOOo.OooOOO0(OooOOO);
        ? obj = new Object();
        obj.version = (C8816OooO0Oo) OooOOO0.OooOOOO(0);
        obj.kekid = R7N8DF4OVS.OooO00o(OooOOO0.OooOOOO(1));
        obj.keyEncryptionAlgorithm = HISPj7KHQ7.OooO0O0(OooOOO0.OooOOOO(2));
        obj.encryptedKey = (C8821OooOO0) OooOOO0.OooOOOO(3);
        return obj;
    }

    public final C8825OooOOO0 BsUTWEAMAI() {
        C8875SJowARcXwM sJowARcXwM = new C8875SJowARcXwM(4);
        sJowARcXwM.HISPj7KHQ7(this.version);
        sJowARcXwM.HISPj7KHQ7(this.kekid);
        sJowARcXwM.HISPj7KHQ7(this.keyEncryptionAlgorithm);
        sJowARcXwM.HISPj7KHQ7(this.encryptedKey);
        return new C8862OoooOoO(sJowARcXwM);
    }

    public final R7N8DF4OVS OooO0O0() {
        return this.kekid;
    }

    public final HISPj7KHQ7 OooO0OO() {
        return this.keyEncryptionAlgorithm;
    }
}
