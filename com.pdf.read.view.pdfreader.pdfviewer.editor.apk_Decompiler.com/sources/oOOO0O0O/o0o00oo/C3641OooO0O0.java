package oOOO0O0O.o0O00Oo;

import oOOO0O0O.o0O00OO.C3627OooOoo;
import oOOO0O0O.o0O00OO.OooOOO;
import oOOO0O0O.o0O0OO0O.OooO0O0;
import oOOO0O0O.o0OoO00O.C4724BsUTWEAMAI;

/* renamed from: oOOO0O0O.o0O00Oo.OooO0O0  reason: case insensitive filesystem */
public final class C3641OooO0O0 extends OooO0O0 implements C3643OooO0Oo {
    private C3642OooO0OO listener;

    public final void DxDJysLV5r(Object obj, Object obj2) {
        C4724BsUTWEAMAI bsUTWEAMAI = (C4724BsUTWEAMAI) obj;
        C3627OooOoo oooOoo = (C3627OooOoo) obj2;
        C3642OooO0OO oooO0OO = this.listener;
        if (oooO0OO != null && oooOoo != null) {
            ((OooOOO) oooO0OO).cWbN6pumKk(oooOoo);
        }
    }

    public final void SJowARcXwM(C3642OooO0OO oooO0OO) {
        this.listener = oooO0OO;
    }

    public final int eyd3OXAZgV(Object obj) {
        C3627OooOoo oooOoo = (C3627OooOoo) obj;
        if (oooOoo == null) {
            return 1;
        }
        return oooOoo.getSize();
    }
}
