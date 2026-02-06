package oOOO0O0O.oOO00OOO;

import oOOO0O0O.oO0oooOo.C8812OooO;
import oOOO0O0O.oO0oooOo.C8817OooO0o;
import oOOO0O0O.oO0oooOo.C8825OooOOO0;
import oOOO0O0O.oO0oooOo.C8827OooOOOo;
import oOOO0O0O.oO0oooOo.C8833OooOo00;
import oOOO0O0O.oO0oooOo.C8850Oooo0o;
import oOOO0O0O.oO0oooOo.C8862OoooOoO;
import oOOO0O0O.oO0oooOo.C8873OyIbF7L6XB;
import oOOO0O0O.oO0oooOo.C8875SJowARcXwM;
import oOOO0O0O.oO0oooOo.C8877cWbN6pumKk;
import oOOO0O0O.oOO000oo.C8900eyd3OXAZgV;

public final class OooOO0O extends C8817OooO0o {
    public C8812OooO o0000OO;
    public C8873OyIbF7L6XB o0000OO0;
    public HISPj7KHQ7 o0000OOO;
    public C8850Oooo0o o0000OOo;

    /* JADX WARNING: type inference failed for: r0v2, types: [java.lang.Object, oOOO0O0O.oOO00OOO.OooOO0O] */
    public static OooOO0O OooO00o(C8833OooOo00 oooOo00) {
        C8873OyIbF7L6XB oyIbF7L6XB;
        int i = 0;
        C8827OooOOOo oooOOOo = (C8827OooOOOo) C8827OooOOOo.o0000OO.OooO0oo(oooOo00, false);
        if (oooOOOo == null) {
            return null;
        }
        C8827OooOOOo OooOOO0 = C8827OooOOOo.OooOOO0(oooOOOo);
        ? obj = new Object();
        if (OooOOO0.size() > 4 || OooOOO0.size() < 3) {
            throw new IllegalArgumentException(C8900eyd3OXAZgV.DxDJysLV5r(OooOOO0, new StringBuilder("Bad sequence size: ")));
        }
        C8877cWbN6pumKk OooOOOO = OooOOO0.OooOOOO(0);
        if (OooOOOO == null || (OooOOOO instanceof C8873OyIbF7L6XB)) {
            oyIbF7L6XB = (C8873OyIbF7L6XB) OooOOOO;
        } else if (OooOOOO instanceof byte[]) {
            try {
                C8825OooOOO0 OooO0oo = C8825OooOOO0.OooO0oo((byte[]) OooOOOO);
                if (C8873OyIbF7L6XB.class.isInstance(OooO0oo)) {
                    oyIbF7L6XB = (C8873OyIbF7L6XB) OooO0oo;
                } else {
                    throw new IllegalStateException("unexpected object: ".concat(OooO0oo.getClass().getName()));
                }
            } catch (Exception e) {
                throw new IllegalArgumentException("encoding error in getInstance: " + e.toString());
            }
        } else {
            throw new IllegalArgumentException("illegal object in getInstance: ".concat(OooOOOO.getClass().getName()));
        }
        obj.o0000OO0 = oyIbF7L6XB;
        if (OooOOO0.size() == 4) {
            i = 1;
            obj.o0000OO = C8812OooO.OooOOOO(OooOOO0.OooOOOO(1));
        }
        obj.o0000OOO = HISPj7KHQ7.OooO0O0(OooOOO0.OooOOOO(i + 1));
        obj.o0000OOo = C8850Oooo0o.OooOOOO(OooOOO0.OooOOOO(i + 2));
        return obj;
    }

    public final C8825OooOOO0 BsUTWEAMAI() {
        C8875SJowARcXwM sJowARcXwM = new C8875SJowARcXwM(4);
        sJowARcXwM.HISPj7KHQ7(this.o0000OO0);
        C8812OooO oooO = this.o0000OO;
        if (oooO != null) {
            sJowARcXwM.HISPj7KHQ7(oooO);
        }
        sJowARcXwM.HISPj7KHQ7(this.o0000OOO);
        sJowARcXwM.HISPj7KHQ7(this.o0000OOo);
        return new C8862OoooOoO(sJowARcXwM);
    }
}
