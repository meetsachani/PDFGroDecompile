package oOOO0O0O.oOO000oo;

import java.math.BigInteger;
import java.util.Enumeration;
import oOOO0O0O.oO0oooOo.C8816OooO0Oo;
import oOOO0O0O.oO0oooOo.C8817OooO0o;
import oOOO0O0O.oO0oooOo.C8825OooOOO0;
import oOOO0O0O.oO0oooOo.C8827OooOOOo;
import oOOO0O0O.oO0oooOo.C8862OoooOoO;
import oOOO0O0O.oO0oooOo.C8875SJowARcXwM;

public final class cWbN6pumKk extends C8817OooO0o {
    private BigInteger modulus;
    private BigInteger publicExponent;

    public cWbN6pumKk(BigInteger bigInteger, BigInteger bigInteger2) {
        this.modulus = bigInteger;
        this.publicExponent = bigInteger2;
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [oOOO0O0O.oOO000oo.cWbN6pumKk, java.lang.Object] */
    public static cWbN6pumKk OooO00o(C8825OooOOO0 oooOOO0) {
        if (oooOOO0 == null) {
            return null;
        }
        C8827OooOOOo OooOOO0 = C8827OooOOOo.OooOOO0(oooOOO0);
        ? obj = new Object();
        if (OooOOO0.size() == 2) {
            Enumeration OooOOOo = OooOOO0.OooOOOo();
            obj.modulus = C8816OooO0Oo.OooOO0O(OooOOOo.nextElement()).OooOO0o();
            obj.publicExponent = C8816OooO0Oo.OooOO0O(OooOOOo.nextElement()).OooOO0o();
            return obj;
        }
        throw new IllegalArgumentException(C8900eyd3OXAZgV.DxDJysLV5r(OooOOO0, new StringBuilder("Bad sequence size: ")));
    }

    public final C8825OooOOO0 BsUTWEAMAI() {
        C8875SJowARcXwM sJowARcXwM = new C8875SJowARcXwM(2);
        sJowARcXwM.HISPj7KHQ7(new C8816OooO0Oo(this.modulus));
        sJowARcXwM.HISPj7KHQ7(new C8816OooO0Oo(this.publicExponent));
        return new C8862OoooOoO(sJowARcXwM);
    }

    public final BigInteger OooO0O0() {
        return this.modulus;
    }

    public final BigInteger OooO0OO() {
        return this.publicExponent;
    }
}
