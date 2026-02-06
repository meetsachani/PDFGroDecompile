package oOOO0O0O.oOO00OO0;

import oOOO0O0O.oO0oooOo.C8812OooO;
import oOOO0O0O.oO0oooOo.C8817OooO0o;
import oOOO0O0O.oO0oooOo.C8825OooOOO0;
import oOOO0O0O.oO0oooOo.C8827OooOOOo;
import oOOO0O0O.oO0oooOo.C8862OoooOoO;
import oOOO0O0O.oO0oooOo.C8875SJowARcXwM;
import oOOO0O0O.oO0oooOo.C8877cWbN6pumKk;

public final class HISPj7KHQ7 extends C8817OooO0o {
    private C8812OooO type;
    private C8877cWbN6pumKk value;

    /* JADX WARNING: type inference failed for: r0v2, types: [java.lang.Object, oOOO0O0O.oOO00OO0.HISPj7KHQ7] */
    public static HISPj7KHQ7 OooO00o(C8877cWbN6pumKk cwbn6pumkk) {
        if (cwbn6pumkk instanceof HISPj7KHQ7) {
            return (HISPj7KHQ7) cwbn6pumkk;
        }
        if (cwbn6pumkk != null) {
            C8827OooOOOo OooOOO0 = C8827OooOOOo.OooOOO0(cwbn6pumkk);
            ? obj = new Object();
            obj.type = (C8812OooO) OooOOO0.OooOOOO(0);
            obj.value = OooOOO0.OooOOOO(1);
            return obj;
        }
        throw new IllegalArgumentException("null value in getInstance()");
    }

    public final C8825OooOOO0 BsUTWEAMAI() {
        C8875SJowARcXwM sJowARcXwM = new C8875SJowARcXwM(2);
        sJowARcXwM.HISPj7KHQ7(this.type);
        sJowARcXwM.HISPj7KHQ7(this.value);
        return new C8862OoooOoO(sJowARcXwM);
    }

    public final C8812OooO OooO0O0() {
        return this.type;
    }

    public final C8877cWbN6pumKk OooO0OO() {
        return this.value;
    }
}
