package oOOO0O0O.oOo00o00;

import oOOO0O0O.oO0oooOo.C8816OooO0Oo;
import oOOO0O0O.oO0oooOo.C8817OooO0o;
import oOOO0O0O.oO0oooOo.C8821OooOO0;
import oOOO0O0O.oO0oooOo.C8825OooOOO0;
import oOOO0O0O.oO0oooOo.C8827OooOOOo;
import oOOO0O0O.oO0oooOo.C8833OooOo00;
import oOOO0O0O.oO0oooOo.C8862OoooOoO;
import oOOO0O0O.oO0oooOo.C8875SJowARcXwM;
import oOOO0O0O.oO0oooOo.C8877cWbN6pumKk;
import oOOO0O0O.oOO00OOO.HISPj7KHQ7;

/* renamed from: oOOO0O0O.oOo00o00.OooO0oO  reason: case insensitive filesystem */
public final class C9878OooO0oO extends C8817OooO0o {
    private C8821OooOO0 encryptedKey;
    private HISPj7KHQ7 keyDerivationAlgorithm;
    private HISPj7KHQ7 keyEncryptionAlgorithm;
    private C8816OooO0Oo version;

    /* JADX WARNING: type inference failed for: r1v1, types: [oOOO0O0O.oOo00o00.OooO0oO, java.lang.Object] */
    public static C9878OooO0oO OooO00o(C8833OooOo00 oooOo00) {
        C8877cWbN6pumKk OooOOOO;
        C8827OooOOOo OooOOO = C8827OooOOOo.OooOOO(oooOo00, false);
        if (OooOOO == null) {
            return null;
        }
        C8827OooOOOo OooOOO0 = C8827OooOOOo.OooOOO0(OooOOO);
        ? obj = new Object();
        obj.version = (C8816OooO0Oo) OooOOO0.OooOOOO(0);
        if (OooOOO0.OooOOOO(1) instanceof C8833OooOo00) {
            obj.keyDerivationAlgorithm = HISPj7KHQ7.OooO0O0(C8827OooOOOo.OooOOO((C8833OooOo00) OooOOO0.OooOOOO(1), false));
            obj.keyEncryptionAlgorithm = HISPj7KHQ7.OooO0O0(OooOOO0.OooOOOO(2));
            OooOOOO = OooOOO0.OooOOOO(3);
        } else {
            obj.keyEncryptionAlgorithm = HISPj7KHQ7.OooO0O0(OooOOO0.OooOOOO(1));
            OooOOOO = OooOOO0.OooOOOO(2);
        }
        obj.encryptedKey = (C8821OooOO0) OooOOOO;
        return obj;
    }

    public final C8825OooOOO0 BsUTWEAMAI() {
        C8875SJowARcXwM sJowARcXwM = new C8875SJowARcXwM(4);
        sJowARcXwM.HISPj7KHQ7(this.version);
        HISPj7KHQ7 hISPj7KHQ7 = this.keyDerivationAlgorithm;
        if (hISPj7KHQ7 != null) {
            sJowARcXwM.HISPj7KHQ7(new C8833OooOo00(false, 0, hISPj7KHQ7));
        }
        sJowARcXwM.HISPj7KHQ7(this.keyEncryptionAlgorithm);
        sJowARcXwM.HISPj7KHQ7(this.encryptedKey);
        return new C8862OoooOoO(sJowARcXwM);
    }

    public final HISPj7KHQ7 OooO0O0() {
        return this.keyEncryptionAlgorithm;
    }
}
