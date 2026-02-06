package oOOO0O0O.oOo00o00;

import oOOO0O0O.oO0oooOo.C8813OooO00o;
import oOOO0O0O.oO0oooOo.C8817OooO0o;
import oOOO0O0O.oO0oooOo.C8821OooOO0;
import oOOO0O0O.oO0oooOo.C8825OooOOO0;
import oOOO0O0O.oO0oooOo.C8827OooOOOo;
import oOOO0O0O.oO0oooOo.C8862OoooOoO;
import oOOO0O0O.oO0oooOo.C8875SJowARcXwM;
import oOOO0O0O.oO0oooOo.C8877cWbN6pumKk;

public final class R7N8DF4OVS extends C8817OooO0o {
    private C8813OooO00o date;
    private C8821OooOO0 keyIdentifier;
    private C9877OooO0o0 other;

    /* JADX WARNING: type inference failed for: r0v3, types: [oOOO0O0O.oOo00o00.R7N8DF4OVS, java.lang.Object] */
    public static R7N8DF4OVS OooO00o(C8877cWbN6pumKk cwbn6pumkk) {
        C8877cWbN6pumKk OooOOOO;
        if (cwbn6pumkk == null || (cwbn6pumkk instanceof R7N8DF4OVS)) {
            return (R7N8DF4OVS) cwbn6pumkk;
        }
        if (cwbn6pumkk instanceof C8827OooOOOo) {
            C8827OooOOOo oooOOOo = (C8827OooOOOo) cwbn6pumkk;
            ? obj = new Object();
            obj.keyIdentifier = (C8821OooOO0) oooOOOo.OooOOOO(0);
            int size = oooOOOo.size();
            if (size != 1) {
                if (size == 2) {
                    boolean z = oooOOOo.OooOOOO(1) instanceof C8813OooO00o;
                    OooOOOO = oooOOOo.OooOOOO(1);
                    if (z) {
                        obj.date = (C8813OooO00o) OooOOOO;
                    }
                } else if (size == 3) {
                    obj.date = (C8813OooO00o) oooOOOo.OooOOOO(1);
                    OooOOOO = oooOOOo.OooOOOO(2);
                } else {
                    throw new IllegalArgumentException("Invalid KEKIdentifier");
                }
                obj.other = C9877OooO0o0.OooO00o(OooOOOO);
            }
            return obj;
        }
        throw new IllegalArgumentException("Invalid KEKIdentifier: ".concat(cwbn6pumkk.getClass().getName()));
    }

    public final C8825OooOOO0 BsUTWEAMAI() {
        C8875SJowARcXwM sJowARcXwM = new C8875SJowARcXwM(3);
        sJowARcXwM.HISPj7KHQ7(this.keyIdentifier);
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
        return this.keyIdentifier;
    }
}
