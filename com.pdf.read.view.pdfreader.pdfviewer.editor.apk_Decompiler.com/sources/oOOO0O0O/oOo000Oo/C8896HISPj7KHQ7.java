package oOOO0O0O.oOO000oO;

import java.math.BigInteger;
import java.util.Enumeration;
import oOOO0O0O.oO0oooOo.C8816OooO0Oo;
import oOOO0O0O.oO0oooOo.C8817OooO0o;
import oOOO0O0O.oO0oooOo.C8825OooOOO0;
import oOOO0O0O.oO0oooOo.C8827OooOOOo;
import oOOO0O0O.oO0oooOo.C8862OoooOoO;
import oOOO0O0O.oO0oooOo.C8875SJowARcXwM;
import oOOO0O0O.oO0oooOo.C8877cWbN6pumKk;

/* renamed from: oOOO0O0O.oOO000oO.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C8896HISPj7KHQ7 extends C8817OooO0o {
    public C8816OooO0Oo o0000OO;
    public C8816OooO0Oo o0000OO0;

    public C8896HISPj7KHQ7(BigInteger bigInteger, BigInteger bigInteger2) {
        this.o0000OO0 = new C8816OooO0Oo(bigInteger);
        this.o0000OO = new C8816OooO0Oo(bigInteger2);
    }

    /* JADX WARNING: type inference failed for: r0v1, types: [oOOO0O0O.oOO000oO.HISPj7KHQ7, java.lang.Object] */
    public static C8896HISPj7KHQ7 OooO00o(C8877cWbN6pumKk cwbn6pumkk) {
        if (cwbn6pumkk instanceof C8896HISPj7KHQ7) {
            return (C8896HISPj7KHQ7) cwbn6pumkk;
        }
        if (cwbn6pumkk == null) {
            return null;
        }
        C8827OooOOOo OooOOO0 = C8827OooOOOo.OooOOO0(cwbn6pumkk);
        ? obj = new Object();
        Enumeration OooOOOo = OooOOO0.OooOOOo();
        obj.o0000OO0 = (C8816OooO0Oo) OooOOOo.nextElement();
        obj.o0000OO = (C8816OooO0Oo) OooOOOo.nextElement();
        return obj;
    }

    public final C8825OooOOO0 BsUTWEAMAI() {
        C8875SJowARcXwM sJowARcXwM = new C8875SJowARcXwM(2);
        sJowARcXwM.HISPj7KHQ7(this.o0000OO0);
        sJowARcXwM.HISPj7KHQ7(this.o0000OO);
        return new C8862OoooOoO(sJowARcXwM);
    }
}
