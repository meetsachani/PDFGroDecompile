package oOOO0O0O.oOo00o00;

import oOOO0O0O.oO0oooOo.C8817OooO0o;
import oOOO0O0O.oO0oooOo.C8825OooOOO0;
import oOOO0O0O.oO0oooOo.C8827OooOOOo;
import oOOO0O0O.oO0oooOo.C8833OooOo00;
import oOOO0O0O.oO0oooOo.C8874R7N8DF4OVS;
import oOOO0O0O.oO0oooOo.C8877cWbN6pumKk;

public final class SJowARcXwM extends C8817OooO0o implements C8874R7N8DF4OVS {
    private C9873BsUTWEAMAI issuerSerial;
    private OooOO0O rKeyID;

    /* JADX WARNING: type inference failed for: r3v5, types: [oOOO0O0O.oOo00o00.SJowARcXwM, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r0v7, types: [oOOO0O0O.oOo00o00.SJowARcXwM, java.lang.Object] */
    public static SJowARcXwM OooO00o(C8877cWbN6pumKk cwbn6pumkk) {
        if (cwbn6pumkk == null || (cwbn6pumkk instanceof SJowARcXwM)) {
            return (SJowARcXwM) cwbn6pumkk;
        }
        if (cwbn6pumkk instanceof C8827OooOOOo) {
            C9873BsUTWEAMAI OooO00o = C9873BsUTWEAMAI.OooO00o(cwbn6pumkk);
            ? obj = new Object();
            obj.issuerSerial = OooO00o;
            obj.rKeyID = null;
            return obj;
        }
        if (cwbn6pumkk instanceof C8833OooOo00) {
            C8833OooOo00 oooOo00 = (C8833OooOo00) cwbn6pumkk;
            if (oooOo00.o0000OOO == 0) {
                OooOO0O OooO00o2 = OooOO0O.OooO00o(oooOo00);
                ? obj2 = new Object();
                obj2.issuerSerial = null;
                obj2.rKeyID = OooO00o2;
                return obj2;
            }
        }
        throw new IllegalArgumentException("Invalid KeyAgreeRecipientIdentifier: ".concat(cwbn6pumkk.getClass().getName()));
    }

    public final C8825OooOOO0 BsUTWEAMAI() {
        C9873BsUTWEAMAI bsUTWEAMAI = this.issuerSerial;
        return bsUTWEAMAI != null ? bsUTWEAMAI.BsUTWEAMAI() : new C8833OooOo00(false, 0, this.rKeyID);
    }

    public final C9873BsUTWEAMAI OooO0O0() {
        return this.issuerSerial;
    }

    public final OooOO0O OooO0OO() {
        return this.rKeyID;
    }
}
