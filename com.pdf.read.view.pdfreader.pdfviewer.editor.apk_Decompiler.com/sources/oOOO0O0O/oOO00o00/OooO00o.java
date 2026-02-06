package oOOO0O0O.oOo00o00;

import oOOO0O0O.oO0oooOo.C8816OooO0Oo;
import oOOO0O0O.oO0oooOo.C8817OooO0o;
import oOOO0O0O.oO0oooOo.C8821OooOO0;
import oOOO0O0O.oO0oooOo.C8825OooOOO0;
import oOOO0O0O.oO0oooOo.C8827OooOOOo;
import oOOO0O0O.oO0oooOo.C8862OoooOoO;
import oOOO0O0O.oO0oooOo.C8875SJowARcXwM;
import oOOO0O0O.oOO00OOO.HISPj7KHQ7;

public final class OooO00o extends C8817OooO0o {
    private C8821OooOO0 encryptedKey;
    private HISPj7KHQ7 keyEncryptionAlgorithm;
    private OooO rid;
    private C8816OooO0Oo version;

    /* JADX WARNING: type inference failed for: r0v1, types: [java.lang.Object, oOOO0O0O.oOo00o00.OooO00o] */
    public static OooO00o OooO0O0(Object obj) {
        if (obj instanceof OooO00o) {
            return (OooO00o) obj;
        }
        if (obj == null) {
            return null;
        }
        C8827OooOOOo OooOOO0 = C8827OooOOOo.OooOOO0(obj);
        ? obj2 = new Object();
        obj2.version = (C8816OooO0Oo) OooOOO0.OooOOOO(0);
        obj2.rid = OooO.OooO0O0(OooOOO0.OooOOOO(1));
        obj2.keyEncryptionAlgorithm = HISPj7KHQ7.OooO0O0(OooOOO0.OooOOOO(2));
        obj2.encryptedKey = (C8821OooOO0) OooOOO0.OooOOOO(3);
        return obj2;
    }

    public final C8825OooOOO0 BsUTWEAMAI() {
        C8875SJowARcXwM sJowARcXwM = new C8875SJowARcXwM(4);
        sJowARcXwM.HISPj7KHQ7(this.version);
        sJowARcXwM.HISPj7KHQ7(this.rid);
        sJowARcXwM.HISPj7KHQ7(this.keyEncryptionAlgorithm);
        sJowARcXwM.HISPj7KHQ7(this.encryptedKey);
        return new C8862OoooOoO(sJowARcXwM);
    }

    public final C8821OooOO0 OooO00o() {
        return this.encryptedKey;
    }

    public final HISPj7KHQ7 OooO0OO() {
        return this.keyEncryptionAlgorithm;
    }

    public final OooO OooO0Oo() {
        return this.rid;
    }
}
