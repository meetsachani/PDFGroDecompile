package oOOO0O0O.oOO00OOO;

import oOOO0O0O.oO0oooOo.C8812OooO;
import oOOO0O0O.oO0oooOo.C8817OooO0o;
import oOOO0O0O.oO0oooOo.C8825OooOOO0;
import oOOO0O0O.oO0oooOo.C8827OooOOOo;
import oOOO0O0O.oO0oooOo.C8829OooOOo0;
import oOOO0O0O.oO0oooOo.C8862OoooOoO;
import oOOO0O0O.oO0oooOo.C8875SJowARcXwM;
import oOOO0O0O.oO0oooOo.C8877cWbN6pumKk;
import oOOO0O0O.oOO000oo.C8900eyd3OXAZgV;

public final class DxDJysLV5r extends C8817OooO0o {
    private C8812OooO attrType;
    private C8829OooOOo0 attrValues;

    /* JADX WARNING: type inference failed for: r0v1, types: [oOOO0O0O.oOO00OOO.DxDJysLV5r, java.lang.Object] */
    public static DxDJysLV5r OooO0O0(C8877cWbN6pumKk cwbn6pumkk) {
        if (cwbn6pumkk instanceof DxDJysLV5r) {
            return (DxDJysLV5r) cwbn6pumkk;
        }
        if (cwbn6pumkk == null) {
            return null;
        }
        C8827OooOOOo OooOOO0 = C8827OooOOOo.OooOOO0(cwbn6pumkk);
        ? obj = new Object();
        if (OooOOO0.size() == 2) {
            obj.attrType = C8812OooO.OooOOOO(OooOOO0.OooOOOO(0));
            obj.attrValues = C8829OooOOo0.OooOO0o(OooOOO0.OooOOOO(1));
            return obj;
        }
        throw new IllegalArgumentException(C8900eyd3OXAZgV.DxDJysLV5r(OooOOO0, new StringBuilder("Bad sequence size: ")));
    }

    public final C8825OooOOO0 BsUTWEAMAI() {
        C8875SJowARcXwM sJowARcXwM = new C8875SJowARcXwM(2);
        sJowARcXwM.HISPj7KHQ7(this.attrType);
        sJowARcXwM.HISPj7KHQ7(this.attrValues);
        return new C8862OoooOoO(sJowARcXwM);
    }

    public final C8812OooO OooO00o() {
        return new C8812OooO(this.attrType.OooOOO());
    }
}
