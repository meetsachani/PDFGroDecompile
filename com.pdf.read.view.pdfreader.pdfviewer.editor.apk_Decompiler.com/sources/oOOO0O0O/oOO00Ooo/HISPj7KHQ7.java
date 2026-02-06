package oOOO0O0O.oOO00OOO;

import oOOO0O0O.oO0oooOo.C8812OooO;
import oOOO0O0O.oO0oooOo.C8817OooO0o;
import oOOO0O0O.oO0oooOo.C8825OooOOO0;
import oOOO0O0O.oO0oooOo.C8827OooOOOo;
import oOOO0O0O.oO0oooOo.C8862OoooOoO;
import oOOO0O0O.oO0oooOo.C8875SJowARcXwM;
import oOOO0O0O.oO0oooOo.C8877cWbN6pumKk;
import oOOO0O0O.oOO000oo.C8900eyd3OXAZgV;

public final class HISPj7KHQ7 extends C8817OooO0o {
    private C8812OooO algorithm;
    private C8877cWbN6pumKk parameters;

    public HISPj7KHQ7(C8812OooO oooO) {
        this.algorithm = oooO;
    }

    /* JADX WARNING: type inference failed for: r1v0, types: [java.lang.Object, oOOO0O0O.oOO00OOO.HISPj7KHQ7] */
    public static HISPj7KHQ7 OooO0O0(Object obj) {
        if (obj instanceof HISPj7KHQ7) {
            return (HISPj7KHQ7) obj;
        }
        if (obj == null) {
            return null;
        }
        C8827OooOOOo OooOOO0 = C8827OooOOOo.OooOOO0(obj);
        ? obj2 = new Object();
        if (OooOOO0.size() < 1 || OooOOO0.size() > 2) {
            throw new IllegalArgumentException(C8900eyd3OXAZgV.DxDJysLV5r(OooOOO0, new StringBuilder("Bad sequence size: ")));
        }
        obj2.algorithm = C8812OooO.OooOOOO(OooOOO0.OooOOOO(0));
        if (OooOOO0.size() == 2) {
            obj2.parameters = OooOOO0.OooOOOO(1);
        } else {
            obj2.parameters = null;
        }
        return obj2;
    }

    public final C8825OooOOO0 BsUTWEAMAI() {
        C8875SJowARcXwM sJowARcXwM = new C8875SJowARcXwM(2);
        sJowARcXwM.HISPj7KHQ7(this.algorithm);
        C8877cWbN6pumKk cwbn6pumkk = this.parameters;
        if (cwbn6pumkk != null) {
            sJowARcXwM.HISPj7KHQ7(cwbn6pumkk);
        }
        return new C8862OoooOoO(sJowARcXwM);
    }

    public final C8812OooO OooO00o() {
        return this.algorithm;
    }

    public final C8877cWbN6pumKk OooO0OO() {
        return this.parameters;
    }

    public HISPj7KHQ7(C8812OooO oooO, C8877cWbN6pumKk cwbn6pumkk) {
        this.algorithm = oooO;
        this.parameters = cwbn6pumkk;
    }
}
