package oOOO0O0O.oOO00OOO;

import oOOO0O0O.oO0oooOo.C8816OooO0Oo;
import oOOO0O0O.oO0oooOo.C8817OooO0o;
import oOOO0O0O.oO0oooOo.C8825OooOOO0;
import oOOO0O0O.oO0oooOo.C8827OooOOOo;
import oOOO0O0O.oO0oooOo.C8833OooOo00;
import oOOO0O0O.oO0oooOo.C8850Oooo0o;
import oOOO0O0O.oO0oooOo.C8862OoooOoO;
import oOOO0O0O.oO0oooOo.C8875SJowARcXwM;
import oOOO0O0O.oOO000oo.C8900eyd3OXAZgV;

/* renamed from: oOOO0O0O.oOO00OOO.OooO0oo  reason: case insensitive filesystem */
public final class C8905OooO0oo extends C8817OooO0o {
    public C8816OooO0Oo o0000OO;
    public OooO0o o0000OO0;
    public C8850Oooo0o o0000OOO;

    /* JADX WARNING: type inference failed for: r4v2, types: [oOOO0O0O.oOO00OOO.OooO0oo, java.lang.Object] */
    public static C8905OooO0oo OooO00o(C8833OooOo00 oooOo00, boolean z) {
        C8827OooOOOo oooOOOo = (C8827OooOOOo) C8827OooOOOo.o0000OO.OooO0oo(oooOo00, z);
        if (oooOOOo == null) {
            return null;
        }
        C8827OooOOOo OooOOO0 = C8827OooOOOo.OooOOO0(oooOOOo);
        ? obj = new Object();
        if (OooOOO0.size() == 2 || OooOOO0.size() == 3) {
            obj.o0000OO0 = OooO0o.OooO00o(OooOOO0.OooOOOO(0));
            obj.o0000OO = C8816OooO0Oo.OooOO0O(OooOOO0.OooOOOO(1));
            if (OooOOO0.size() != 3) {
                return obj;
            }
            obj.o0000OOO = C8850Oooo0o.OooOOOO(OooOOO0.OooOOOO(2));
            return obj;
        }
        throw new IllegalArgumentException(C8900eyd3OXAZgV.DxDJysLV5r(OooOOO0, new StringBuilder("Bad sequence size: ")));
    }

    public final C8825OooOOO0 BsUTWEAMAI() {
        C8875SJowARcXwM sJowARcXwM = new C8875SJowARcXwM(3);
        sJowARcXwM.HISPj7KHQ7(this.o0000OO0);
        sJowARcXwM.HISPj7KHQ7(this.o0000OO);
        C8850Oooo0o oooo0o = this.o0000OOO;
        if (oooo0o != null) {
            sJowARcXwM.HISPj7KHQ7(oooo0o);
        }
        return new C8862OoooOoO(sJowARcXwM);
    }
}
