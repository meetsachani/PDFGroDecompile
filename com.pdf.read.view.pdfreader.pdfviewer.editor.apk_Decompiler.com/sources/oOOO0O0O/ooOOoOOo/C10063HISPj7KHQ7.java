package oOOO0O0O.ooooOoOO;

import java.math.BigInteger;
import java.security.interfaces.DSAParams;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.oO0oooOo.C8812OooO;
import oOOO0O0O.oOO000oO.C8897Wja3o2vx62;
import oOOO0O0O.oOO00OOo.C8922OooO0o;
import oOOO0O0O.oOOO00oO.C9190BsUTWEAMAI;
import oOOO0O0O.ooooOOo0.C10059SJowARcXwM;

/* renamed from: oOOO0O0O.ooooOoOO.HISPj7KHQ7  reason: case insensitive filesystem */
public abstract class C10063HISPj7KHQ7 {
    static {
        C8812OooO oooO = C8922OooO0o.OoooOoo;
        C8812OooO oooO2 = C8897Wja3o2vx62.HISPj7KHQ7;
        C8812OooO oooO3 = C8922OooO0o.OoooOoo;
    }

    public static String HISPj7KHQ7(BigInteger bigInteger, DSAParams dSAParams) {
        return new C9190BsUTWEAMAI(C3607eyd3OXAZgV.OooOOOO(bigInteger.toByteArray(), dSAParams.getP().toByteArray(), dSAParams.getQ().toByteArray(), dSAParams.getG().toByteArray())).toString();
    }

    public static C10059SJowARcXwM Wja3o2vx62(DSAParams dSAParams) {
        if (dSAParams != null) {
            return new C10059SJowARcXwM(dSAParams.getP(), dSAParams.getQ(), dSAParams.getG());
        }
        return null;
    }
}
