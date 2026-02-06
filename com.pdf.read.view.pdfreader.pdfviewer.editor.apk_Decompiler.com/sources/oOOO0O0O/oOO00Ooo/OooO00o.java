package oOOO0O0O.oOO00OOO;

import java.math.BigInteger;
import java.util.Enumeration;
import oOOO0O0O.oO0oooOo.C8816OooO0Oo;
import oOOO0O0O.oO0oooOo.C8817OooO0o;
import oOOO0O0O.oO0oooOo.C8825OooOOO0;
import oOOO0O0O.oO0oooOo.C8827OooOOOo;
import oOOO0O0O.oO0oooOo.C8862OoooOoO;
import oOOO0O0O.oO0oooOo.C8875SJowARcXwM;
import oOOO0O0O.oO0oooOo.C8877cWbN6pumKk;
import oOOO0O0O.oOO000oo.C8900eyd3OXAZgV;

public final class OooO00o extends C8817OooO0o {
    public C8816OooO0Oo o0000OO;
    public C8816OooO0Oo o0000OO0;
    public C8816OooO0Oo o0000OOO;

    public OooO00o(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3) {
        this.o0000OO0 = new C8816OooO0Oo(bigInteger);
        this.o0000OO = new C8816OooO0Oo(bigInteger2);
        this.o0000OOO = new C8816OooO0Oo(bigInteger3);
    }

    /* JADX WARNING: type inference failed for: r0v1, types: [java.lang.Object, oOOO0O0O.oOO00OOO.OooO00o] */
    public static OooO00o OooO00o(C8877cWbN6pumKk cwbn6pumkk) {
        if (cwbn6pumkk instanceof OooO00o) {
            return (OooO00o) cwbn6pumkk;
        }
        if (cwbn6pumkk == null) {
            return null;
        }
        C8827OooOOOo OooOOO0 = C8827OooOOOo.OooOOO0(cwbn6pumkk);
        ? obj = new Object();
        if (OooOOO0.size() == 3) {
            Enumeration OooOOOo = OooOOO0.OooOOOo();
            obj.o0000OO0 = C8816OooO0Oo.OooOO0O(OooOOOo.nextElement());
            obj.o0000OO = C8816OooO0Oo.OooOO0O(OooOOOo.nextElement());
            obj.o0000OOO = C8816OooO0Oo.OooOO0O(OooOOOo.nextElement());
            return obj;
        }
        throw new IllegalArgumentException(C8900eyd3OXAZgV.DxDJysLV5r(OooOOO0, new StringBuilder("Bad sequence size: ")));
    }

    public final C8825OooOOO0 BsUTWEAMAI() {
        C8875SJowARcXwM sJowARcXwM = new C8875SJowARcXwM(3);
        sJowARcXwM.HISPj7KHQ7(this.o0000OO0);
        sJowARcXwM.HISPj7KHQ7(this.o0000OO);
        sJowARcXwM.HISPj7KHQ7(this.o0000OOO);
        return new C8862OoooOoO(sJowARcXwM);
    }
}
