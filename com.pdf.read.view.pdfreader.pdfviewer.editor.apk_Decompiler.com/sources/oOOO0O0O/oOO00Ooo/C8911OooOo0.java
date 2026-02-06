package oOOO0O0O.oOO00OOO;

import oOOO0O0O.oO0oooOo.C8817OooO0o;
import oOOO0O0O.oO0oooOo.C8825OooOOO0;
import oOOO0O0O.oO0oooOo.C8827OooOOOo;
import oOOO0O0O.oO0oooOo.C8833OooOo00;
import oOOO0O0O.oO0oooOo.C8862OoooOoO;
import oOOO0O0O.oO0oooOo.C8875SJowARcXwM;
import oOOO0O0O.oOO000oo.C8900eyd3OXAZgV;

/* renamed from: oOOO0O0O.oOO00OOO.OooOo0  reason: case insensitive filesystem */
public final class C8911OooOo0 extends C8817OooO0o {
    public C8905OooO0oo o0000OO;
    public OooO0o o0000OO0;
    public OooOO0O o0000OOO;

    /* JADX WARNING: type inference failed for: r0v1, types: [java.lang.Object, oOOO0O0O.oOO00OOO.OooOo0] */
    public static C8911OooOo0 OooO00o(Object obj) {
        int i;
        if (obj instanceof C8911OooOo0) {
            return (C8911OooOo0) obj;
        }
        if (obj == null) {
            return null;
        }
        C8827OooOOOo OooOOO0 = C8827OooOOOo.OooOOO0(obj);
        ? obj2 = new Object();
        if (OooOOO0.size() <= 3) {
            if (!(OooOOO0.OooOOOO(0) instanceof C8833OooOo00)) {
                obj2.o0000OO0 = OooO0o.OooO00o(OooOOO0.OooOOOO(0));
                i = 1;
            } else {
                i = 0;
            }
            while (i != OooOOO0.size()) {
                C8833OooOo00 OooOOO02 = C8833OooOo00.OooOOO0(OooOOO0.OooOOOO(i));
                int i2 = OooOOO02.o0000OOO;
                if (i2 == 0) {
                    obj2.o0000OO = C8905OooO0oo.OooO00o(OooOOO02, false);
                } else if (i2 == 1) {
                    obj2.o0000OOO = OooOO0O.OooO00o(OooOOO02);
                } else {
                    throw new IllegalArgumentException("Bad tag number: " + OooOOO02.o0000OOO);
                }
                i++;
            }
            return obj2;
        }
        throw new IllegalArgumentException(C8900eyd3OXAZgV.DxDJysLV5r(OooOOO0, new StringBuilder("Bad sequence size: ")));
    }

    public final C8825OooOOO0 BsUTWEAMAI() {
        C8875SJowARcXwM sJowARcXwM = new C8875SJowARcXwM(3);
        OooO0o oooO0o = this.o0000OO0;
        if (oooO0o != null) {
            sJowARcXwM.HISPj7KHQ7(oooO0o);
        }
        C8905OooO0oo oooO0oo = this.o0000OO;
        if (oooO0oo != null) {
            sJowARcXwM.HISPj7KHQ7(new C8833OooOo00(false, 0, oooO0oo));
        }
        OooOO0O oooOO0O = this.o0000OOO;
        if (oooOO0O != null) {
            sJowARcXwM.HISPj7KHQ7(new C8833OooOo00(false, 1, oooOO0O));
        }
        return new C8862OoooOoO(sJowARcXwM);
    }
}
