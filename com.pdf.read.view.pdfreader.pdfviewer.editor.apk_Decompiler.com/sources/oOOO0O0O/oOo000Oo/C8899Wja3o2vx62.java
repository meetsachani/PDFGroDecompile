package oOOO0O0O.oOO000oo;

import java.math.BigInteger;
import java.util.Enumeration;
import oOOO0O0O.oO0oooOo.C8816OooO0Oo;
import oOOO0O0O.oO0oooOo.C8817OooO0o;
import oOOO0O0O.oO0oooOo.C8825OooOOO0;
import oOOO0O0O.oO0oooOo.C8827OooOOOo;
import oOOO0O0O.oO0oooOo.C8862OoooOoO;
import oOOO0O0O.oO0oooOo.C8875SJowARcXwM;

/* renamed from: oOOO0O0O.oOO000oo.Wja3o2vx62  reason: case insensitive filesystem */
public final class C8899Wja3o2vx62 extends C8817OooO0o {
    public C8816OooO0Oo o0000OO;
    public C8816OooO0Oo o0000OO0;
    public C8816OooO0Oo o0000OOO;

    public C8899Wja3o2vx62(BigInteger bigInteger, BigInteger bigInteger2, int i) {
        this.o0000OO0 = new C8816OooO0Oo(bigInteger);
        this.o0000OO = new C8816OooO0Oo(bigInteger2);
        this.o0000OOO = i != 0 ? new C8816OooO0Oo((long) i) : null;
    }

    /* JADX WARNING: type inference failed for: r1v0, types: [oOOO0O0O.oOO000oo.Wja3o2vx62, java.lang.Object] */
    public static C8899Wja3o2vx62 OooO00o(C8827OooOOOo oooOOOo) {
        if (oooOOOo == null) {
            return null;
        }
        C8827OooOOOo OooOOO0 = C8827OooOOOo.OooOOO0(oooOOOo);
        ? obj = new Object();
        Enumeration OooOOOo = OooOOO0.OooOOOo();
        obj.o0000OO0 = C8816OooO0Oo.OooOO0O(OooOOOo.nextElement());
        obj.o0000OO = C8816OooO0Oo.OooOO0O(OooOOOo.nextElement());
        if (OooOOOo.hasMoreElements()) {
            obj.o0000OOO = (C8816OooO0Oo) OooOOOo.nextElement();
        } else {
            obj.o0000OOO = null;
        }
        return obj;
    }

    public final C8825OooOOO0 BsUTWEAMAI() {
        C8875SJowARcXwM sJowARcXwM = new C8875SJowARcXwM(3);
        sJowARcXwM.HISPj7KHQ7(this.o0000OO0);
        sJowARcXwM.HISPj7KHQ7(this.o0000OO);
        if (OooO0O0() != null) {
            sJowARcXwM.HISPj7KHQ7(this.o0000OOO);
        }
        return new C8862OoooOoO(sJowARcXwM);
    }

    public final BigInteger OooO0O0() {
        C8816OooO0Oo oooO0Oo = this.o0000OOO;
        if (oooO0Oo == null) {
            return null;
        }
        return oooO0Oo.OooOO0o();
    }
}
