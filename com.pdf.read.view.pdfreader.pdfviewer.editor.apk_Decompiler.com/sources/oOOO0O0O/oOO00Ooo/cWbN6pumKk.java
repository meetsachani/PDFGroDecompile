package oOOO0O0O.oOO00OOO;

import oOOO0O0O.oO0oooOo.C8809BsUTWEAMAI;
import oOOO0O0O.oO0oooOo.C8816OooO0Oo;
import oOOO0O0O.oO0oooOo.C8817OooO0o;
import oOOO0O0O.oO0oooOo.C8825OooOOO0;
import oOOO0O0O.oO0oooOo.C8827OooOOOo;
import oOOO0O0O.oO0oooOo.C8862OoooOoO;
import oOOO0O0O.oO0oooOo.C8875SJowARcXwM;

public final class cWbN6pumKk extends C8817OooO0o {
    public C8816OooO0Oo o0000OO;
    public C8809BsUTWEAMAI o0000OO0;

    /* JADX WARNING: type inference failed for: r1v0, types: [oOOO0O0O.oOO00OOO.cWbN6pumKk, java.lang.Object] */
    public static cWbN6pumKk OooO00o(C8825OooOOO0 oooOOO0) {
        if (oooOOO0 == null) {
            return null;
        }
        C8827OooOOOo OooOOO0 = C8827OooOOOo.OooOOO0(oooOOO0);
        ? obj = new Object();
        obj.o0000OO0 = C8809BsUTWEAMAI.o0000OO;
        obj.o0000OO = null;
        if (OooOOO0.size() == 0) {
            obj.o0000OO0 = null;
            obj.o0000OO = null;
        } else {
            if (OooOOO0.OooOOOO(0) instanceof C8809BsUTWEAMAI) {
                obj.o0000OO0 = C8809BsUTWEAMAI.OooOO0o(OooOOO0.OooOOOO(0));
            } else {
                obj.o0000OO0 = null;
                obj.o0000OO = C8816OooO0Oo.OooOO0O(OooOOO0.OooOOOO(0));
            }
            if (OooOOO0.size() > 1) {
                if (obj.o0000OO0 != null) {
                    obj.o0000OO = C8816OooO0Oo.OooOO0O(OooOOO0.OooOOOO(1));
                } else {
                    throw new IllegalArgumentException("wrong sequence in constructor");
                }
            }
        }
        return obj;
    }

    public final C8825OooOOO0 BsUTWEAMAI() {
        C8875SJowARcXwM sJowARcXwM = new C8875SJowARcXwM(2);
        C8809BsUTWEAMAI bsUTWEAMAI = this.o0000OO0;
        if (bsUTWEAMAI != null) {
            sJowARcXwM.HISPj7KHQ7(bsUTWEAMAI);
        }
        C8816OooO0Oo oooO0Oo = this.o0000OO;
        if (oooO0Oo != null) {
            sJowARcXwM.HISPj7KHQ7(oooO0Oo);
        }
        return new C8862OoooOoO(sJowARcXwM);
    }

    public final boolean OooO0O0() {
        C8809BsUTWEAMAI bsUTWEAMAI = this.o0000OO0;
        return bsUTWEAMAI != null && bsUTWEAMAI.OooOOO0();
    }

    public final String toString() {
        C8816OooO0Oo oooO0Oo = this.o0000OO;
        if (oooO0Oo == null) {
            return "BasicConstraints: isCa(" + OooO0O0() + ")";
        }
        return "BasicConstraints: isCa(" + OooO0O0() + "), pathLenConstraint = " + oooO0Oo.OooOOO0();
    }
}
