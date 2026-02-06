package oOOO0O0O.oOo00o00;

import oOOO0O0O.oO0oooOo.C8812OooO;
import oOOO0O0O.oO0oooOo.C8817OooO0o;
import oOOO0O0O.oO0oooOo.C8821OooOO0;
import oOOO0O0O.oO0oooOo.C8825OooOOO0;
import oOOO0O0O.oO0oooOo.C8827OooOOOo;
import oOOO0O0O.oO0oooOo.C8833OooOo00;
import oOOO0O0O.oO0oooOo.C8875SJowARcXwM;
import oOOO0O0O.oO0oooOo.C8877cWbN6pumKk;
import oOOO0O0O.oOO00OOO.HISPj7KHQ7;

/* renamed from: oOOO0O0O.oOo00o00.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C9881eyd3OXAZgV extends C8817OooO0o {
    private HISPj7KHQ7 contentEncryptionAlgorithm;
    private C8812OooO contentType;
    private C8821OooOO0 encryptedContent;

    /* JADX WARNING: type inference failed for: r0v1, types: [oOOO0O0O.oOo00o00.eyd3OXAZgV, java.lang.Object] */
    public static C9881eyd3OXAZgV OooO0Oo(C8877cWbN6pumKk cwbn6pumkk) {
        if (cwbn6pumkk instanceof C9881eyd3OXAZgV) {
            return (C9881eyd3OXAZgV) cwbn6pumkk;
        }
        if (cwbn6pumkk == null) {
            return null;
        }
        C8827OooOOOo OooOOO0 = C8827OooOOOo.OooOOO0(cwbn6pumkk);
        ? obj = new Object();
        if (OooOOO0.size() >= 2) {
            obj.contentType = (C8812OooO) OooOOO0.OooOOOO(0);
            obj.contentEncryptionAlgorithm = HISPj7KHQ7.OooO0O0(OooOOO0.OooOOOO(1));
            if (OooOOO0.size() > 2) {
                obj.encryptedContent = C8821OooOO0.OooOO0o((C8833OooOo00) OooOOO0.OooOOOO(2), false);
            }
            return obj;
        }
        throw new IllegalArgumentException("Truncated Sequence Found");
    }

    public final C8825OooOOO0 BsUTWEAMAI() {
        C8875SJowARcXwM sJowARcXwM = new C8875SJowARcXwM(3);
        sJowARcXwM.HISPj7KHQ7(this.contentType);
        sJowARcXwM.HISPj7KHQ7(this.contentEncryptionAlgorithm);
        C8821OooOO0 oooOO0 = this.encryptedContent;
        if (oooOO0 != null) {
            sJowARcXwM.HISPj7KHQ7(new C8833OooOo00(false, 0, oooOO0));
        }
        return new C8827OooOOOo(sJowARcXwM);
    }

    public final HISPj7KHQ7 OooO00o() {
        return this.contentEncryptionAlgorithm;
    }

    public final C8812OooO OooO0O0() {
        return this.contentType;
    }

    public final C8821OooOO0 OooO0OO() {
        return this.encryptedContent;
    }
}
