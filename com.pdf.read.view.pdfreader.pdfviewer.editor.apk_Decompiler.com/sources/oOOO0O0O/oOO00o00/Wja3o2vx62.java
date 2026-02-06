package oOOO0O0O.oOO00O00;

import java.math.BigInteger;
import java.util.Enumeration;
import oOOO0O0O.oO0oooOo.C8816OooO0Oo;
import oOOO0O0O.oO0oooOo.C8817OooO0o;
import oOOO0O0O.oO0oooOo.C8821OooOO0;
import oOOO0O0O.oO0oooOo.C8825OooOOO0;
import oOOO0O0O.oO0oooOo.C8827OooOOOo;
import oOOO0O0O.oO0oooOo.C8833OooOo00;
import oOOO0O0O.oO0oooOo.C8862OoooOoO;
import oOOO0O0O.oO0oooOo.C8875SJowARcXwM;
import oOOO0O0O.oO0oooOo.C8877cWbN6pumKk;
import oOOO0O0O.oO0oooOo.C8878eyd3OXAZgV;
import oOOO0O0O.oOO00OOo.C8928cWbN6pumKk;
import oOOO0O0O.oOOO00oO.C9195eyd3OXAZgV;

public final class Wja3o2vx62 extends C8817OooO0o {
    private C8827OooOOOo seq;

    public Wja3o2vx62(BigInteger bigInteger, C8878eyd3OXAZgV eyd3oxazgv, C8928cWbN6pumKk cwbn6pumkk) {
        BigInteger bigInteger2 = C9195eyd3OXAZgV.HISPj7KHQ7;
        byte[] byteArray = bigInteger.toByteArray();
        if (byteArray[0] == 0 && byteArray.length != 1) {
            int length = byteArray.length - 1;
            byte[] bArr = new byte[length];
            System.arraycopy(byteArray, 1, bArr, 0, length);
            byteArray = bArr;
        }
        C8875SJowARcXwM sJowARcXwM = new C8875SJowARcXwM(4);
        sJowARcXwM.HISPj7KHQ7(new C8816OooO0Oo(1));
        sJowARcXwM.HISPj7KHQ7(new C8821OooOO0(byteArray));
        sJowARcXwM.HISPj7KHQ7(new C8833OooOo00(true, 0, cwbn6pumkk));
        if (eyd3oxazgv != null) {
            sJowARcXwM.HISPj7KHQ7(new C8833OooOo00(true, 1, eyd3oxazgv));
            sJowARcXwM.HISPj7KHQ7(new C8833OooOo00(true, 1, eyd3oxazgv));
        }
        this.seq = new C8862OoooOoO(sJowARcXwM);
    }

    public final C8825OooOOO0 BsUTWEAMAI() {
        return this.seq;
    }

    public final BigInteger OooO00o() {
        return new BigInteger(1, ((C8821OooOO0) this.seq.OooOOOO(1)).o0000OO0);
    }

    public final C8878eyd3OXAZgV OooO0O0() {
        C8825OooOOO0 oooOOO0;
        Enumeration OooOOOo = this.seq.OooOOOo();
        while (true) {
            if (!OooOOOo.hasMoreElements()) {
                oooOOO0 = null;
                break;
            }
            C8877cWbN6pumKk cwbn6pumkk = (C8877cWbN6pumKk) OooOOOo.nextElement();
            if (cwbn6pumkk instanceof C8833OooOo00) {
                C8833OooOo00 oooOo00 = (C8833OooOo00) cwbn6pumkk;
                if (oooOo00.o0000OOO == 1) {
                    oooOOO0 = oooOo00.OooOOO();
                    oooOOO0.getClass();
                    break;
                }
            }
        }
        return (C8878eyd3OXAZgV) oooOOO0;
    }

    public Wja3o2vx62(C8827OooOOOo oooOOOo) {
        this.seq = oooOOOo;
    }
}
