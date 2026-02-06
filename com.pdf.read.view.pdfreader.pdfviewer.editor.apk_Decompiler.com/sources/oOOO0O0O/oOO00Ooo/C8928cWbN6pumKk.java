package oOOO0O0O.oOO00OOo;

import oOOO0O0O.o00oO0o.C3038OoooO;
import oOOO0O0O.oO0oooOo.C8812OooO;
import oOOO0O0O.oO0oooOo.C8817OooO0o;
import oOOO0O0O.oO0oooOo.C8818OooO0o0;
import oOOO0O0O.oO0oooOo.C8825OooOOO0;
import oOOO0O0O.oO0oooOo.C8854OoooO;
import oOOO0O0O.oO0oooOo.C8874R7N8DF4OVS;
import oOOO0O0O.oO0oooOo.C8877cWbN6pumKk;

/* renamed from: oOOO0O0O.oOO00OOo.cWbN6pumKk  reason: case insensitive filesystem */
public final class C8928cWbN6pumKk extends C8817OooO0o implements C8874R7N8DF4OVS {
    private C8825OooOOO0 params;

    public C8928cWbN6pumKk() {
        this.params = C8854OoooO.o0000OO0;
    }

    public static C8928cWbN6pumKk OooO00o(C8877cWbN6pumKk cwbn6pumkk) {
        if (cwbn6pumkk == null || (cwbn6pumkk instanceof C8928cWbN6pumKk)) {
            return (C8928cWbN6pumKk) cwbn6pumkk;
        }
        if (cwbn6pumkk instanceof C8825OooOOO0) {
            return new C8928cWbN6pumKk((C8825OooOOO0) cwbn6pumkk);
        }
        if (cwbn6pumkk instanceof byte[]) {
            try {
                return new C8928cWbN6pumKk(C8825OooOOO0.OooO0oo((byte[]) cwbn6pumkk));
            } catch (Exception e) {
                throw new IllegalArgumentException(C3038OoooO.OooO0Oo(e, new StringBuilder("unable to parse encoded data: ")));
            }
        } else {
            throw new IllegalArgumentException("unknown object in getInstance()");
        }
    }

    public final C8825OooOOO0 BsUTWEAMAI() {
        return this.params;
    }

    public final C8825OooOOO0 OooO0O0() {
        return this.params;
    }

    public final boolean OooO0OO() {
        return this.params instanceof C8818OooO0o0;
    }

    public final boolean OooO0Oo() {
        return this.params instanceof C8812OooO;
    }

    public C8928cWbN6pumKk(C8812OooO oooO) {
        this.params = oooO;
    }

    public C8928cWbN6pumKk(C8825OooOOO0 oooOOO0) {
        this.params = oooOOO0;
    }

    public C8928cWbN6pumKk(C8924OyIbF7L6XB oyIbF7L6XB) {
        this.params = null;
        this.params = oyIbF7L6XB.BsUTWEAMAI();
    }
}
