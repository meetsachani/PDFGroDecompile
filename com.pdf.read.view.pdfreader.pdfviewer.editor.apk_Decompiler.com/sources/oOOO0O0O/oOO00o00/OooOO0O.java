package oOOO0O0O.oOo00o00;

import oOOO0O0O.oO0oooOo.C8813OooO00o;
import oOOO0O0O.oO0oooOo.C8817OooO0o;
import oOOO0O0O.oO0oooOo.C8821OooOO0;
import oOOO0O0O.oO0oooOo.C8825OooOOO0;
import oOOO0O0O.oO0oooOo.C8827OooOOOo;
import oOOO0O0O.oO0oooOo.C8833OooOo00;
import oOOO0O0O.oO0oooOo.C8862OoooOoO;
import oOOO0O0O.oO0oooOo.C8875SJowARcXwM;

public final class OooOO0O extends C8817OooO0o {
    private C8813OooO00o date;
    private C9877OooO0o0 other;
    private C8821OooOO0 subjectKeyIdentifier;

    /* JADX WARNING: type inference failed for: r1v1, types: [java.lang.Object, oOOO0O0O.oOo00o00.OooOO0O] */
    public static OooOO0O OooO00o(C8833OooOo00 oooOo00) {
        C8827OooOOOo OooOOO = C8827OooOOOo.OooOOO(oooOo00, false);
        if (OooOOO == null) {
            return null;
        }
        C8827OooOOOo OooOOO0 = C8827OooOOOo.OooOOO0(OooOOO);
        ? obj = new Object();
        obj.subjectKeyIdentifier = C8821OooOO0.OooOO0O(OooOOO0.OooOOOO(0));
        int size = OooOOO0.size();
        if (size == 1) {
            return obj;
        }
        if (size != 2) {
            if (size == 3) {
                obj.date = C8813OooO00o.OooOOO(OooOOO0.OooOOOO(1));
            } else {
                throw new IllegalArgumentException("Invalid RecipientKeyIdentifier");
            }
        } else if (OooOOO0.OooOOOO(1) instanceof C8813OooO00o) {
            obj.date = C8813OooO00o.OooOOO(OooOOO0.OooOOOO(1));
            return obj;
        }
        obj.other = C9877OooO0o0.OooO00o(OooOOO0.OooOOOO(2));
        return obj;
    }

    public final C8825OooOOO0 BsUTWEAMAI() {
        C8875SJowARcXwM sJowARcXwM = new C8875SJowARcXwM(3);
        sJowARcXwM.HISPj7KHQ7(this.subjectKeyIdentifier);
        C8813OooO00o oooO00o = this.date;
        if (oooO00o != null) {
            sJowARcXwM.HISPj7KHQ7(oooO00o);
        }
        C9877OooO0o0 oooO0o0 = this.other;
        if (oooO0o0 != null) {
            sJowARcXwM.HISPj7KHQ7(oooO0o0);
        }
        return new C8862OoooOoO(sJowARcXwM);
    }

    public final C8821OooOO0 OooO0O0() {
        return this.subjectKeyIdentifier;
    }
}
