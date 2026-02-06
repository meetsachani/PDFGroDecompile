package oOOO0O0O.oOo00o00;

import oOOO0O0O.oO0oooOo.C8817OooO0o;
import oOOO0O0O.oO0oooOo.C8821OooOO0;
import oOOO0O0O.oO0oooOo.C8825OooOOO0;
import oOOO0O0O.oO0oooOo.C8833OooOo00;
import oOOO0O0O.oO0oooOo.C8874R7N8DF4OVS;
import oOOO0O0O.oO0oooOo.C8877cWbN6pumKk;

public final class OooO extends C8817OooO0o implements C8874R7N8DF4OVS {
    private C8877cWbN6pumKk id;

    /* JADX WARNING: type inference failed for: r0v5, types: [oOOO0O0O.oOo00o00.OooO, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r0v6, types: [oOOO0O0O.oOo00o00.OooO, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r0v7, types: [oOOO0O0O.oOo00o00.OooO, java.lang.Object] */
    public static OooO OooO0O0(C8877cWbN6pumKk cwbn6pumkk) {
        if (cwbn6pumkk == null || (cwbn6pumkk instanceof OooO)) {
            return (OooO) cwbn6pumkk;
        }
        if (cwbn6pumkk instanceof C9873BsUTWEAMAI) {
            ? obj = new Object();
            obj.id = (C9873BsUTWEAMAI) cwbn6pumkk;
            return obj;
        } else if (cwbn6pumkk instanceof C8821OooOO0) {
            ? obj2 = new Object();
            obj2.id = new C8833OooOo00(2, 128, 0, (C8821OooOO0) cwbn6pumkk);
            return obj2;
        } else if (cwbn6pumkk instanceof C8825OooOOO0) {
            ? obj3 = new Object();
            obj3.id = (C8825OooOOO0) cwbn6pumkk;
            return obj3;
        } else {
            throw new IllegalArgumentException("Illegal object in RecipientIdentifier: ".concat(cwbn6pumkk.getClass().getName()));
        }
    }

    public final C8825OooOOO0 BsUTWEAMAI() {
        return this.id.BsUTWEAMAI();
    }

    public final C8817OooO0o OooO00o() {
        C8877cWbN6pumKk cwbn6pumkk = this.id;
        return cwbn6pumkk instanceof C8833OooOo00 ? C8821OooOO0.OooOO0o((C8833OooOo00) cwbn6pumkk, false) : C9873BsUTWEAMAI.OooO00o(cwbn6pumkk);
    }

    public final boolean OooO0OO() {
        return this.id instanceof C8833OooOo00;
    }
}
