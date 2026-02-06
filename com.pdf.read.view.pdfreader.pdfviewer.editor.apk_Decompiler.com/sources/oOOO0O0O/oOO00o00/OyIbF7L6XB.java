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

public final class OyIbF7L6XB extends C8817OooO0o {
    private HISPj7KHQ7 keyEncryptionAlgorithm;
    private OooO0O0 originator;
    private C8827OooOOOo recipientEncryptedKeys;
    private C8821OooOO0 ukm;
    private C8816OooO0Oo version;

    /* JADX WARNING: type inference failed for: r1v1, types: [java.lang.Object, oOOO0O0O.oOo00o00.OyIbF7L6XB] */
    public static OyIbF7L6XB OooO00o(C8833OooOo00 oooOo00) {
        C8827OooOOOo OooOOO = C8827OooOOOo.OooOOO(oooOo00, false);
        if (OooOOO == null) {
            return null;
        }
        C8827OooOOOo OooOOO0 = C8827OooOOOo.OooOOO0(OooOOO);
        ? obj = new Object();
        obj.version = (C8816OooO0Oo) OooOOO0.OooOOOO(0);
        obj.originator = OooO0O0.OooO00o((C8833OooOo00) OooOOO0.OooOOOO(1));
        int i = 2;
        if (OooOOO0.OooOOOO(2) instanceof C8833OooOo00) {
            obj.ukm = C8821OooOO0.OooOO0o((C8833OooOo00) OooOOO0.OooOOOO(2), true);
            i = 3;
        }
        obj.keyEncryptionAlgorithm = HISPj7KHQ7.OooO0O0(OooOOO0.OooOOOO(i));
        obj.recipientEncryptedKeys = (C8827OooOOOo) OooOOO0.OooOOOO(i + 1);
        return obj;
    }

    public final C8825OooOOO0 BsUTWEAMAI() {
        C8875SJowARcXwM sJowARcXwM = new C8875SJowARcXwM(5);
        sJowARcXwM.HISPj7KHQ7(this.version);
        sJowARcXwM.HISPj7KHQ7(new C8833OooOo00(true, 0, this.originator));
        C8821OooOO0 oooOO0 = this.ukm;
        if (oooOO0 != null) {
            sJowARcXwM.HISPj7KHQ7(new C8833OooOo00(true, 1, oooOO0));
        }
        sJowARcXwM.HISPj7KHQ7(this.keyEncryptionAlgorithm);
        sJowARcXwM.HISPj7KHQ7(this.recipientEncryptedKeys);
        return new C8862OoooOoO(sJowARcXwM);
    }

    public final HISPj7KHQ7 OooO0O0() {
        return this.keyEncryptionAlgorithm;
    }

    public final C8827OooOOOo OooO0OO() {
        return this.recipientEncryptedKeys;
    }
}
