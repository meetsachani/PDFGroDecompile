package oOOO0O0O.oOO00Oo0;

import oOOO0O0O.oO0oooOo.C8827OooOOOo;
import oOOO0O0O.oOO00OOO.C8902OooO0Oo;
import oOOO0O0O.oOO00OOO.OooO0OO;
import oOOO0O0O.oOO00OOO.OooO0o;
import oOOO0O0O.oOO00OOO.OooOOOO;

/* renamed from: oOOO0O0O.oOO00Oo0.DxDJysLV5r  reason: case insensitive filesystem */
public final class C8932DxDJysLV5r {
    private OooO0o ca;
    private OooOOOO entry;

    public C8932DxDJysLV5r(OooOOOO oooOOOO, boolean z, OooO0o oooO0o) {
        this.entry = oooOOOO;
        this.ca = oooO0o;
        if (z && oooOOOO.o0000OO0.size() == 3) {
            if (oooOOOO.o0000OO == null) {
                C8827OooOOOo oooOOOo = oooOOOO.o0000OO0;
                if (oooOOOo.size() == 3) {
                    oooOOOO.o0000OO = C8902OooO0Oo.OooO0Oo(oooOOOo.OooOOOO(2));
                }
            }
            OooO0OO OooO00o = oooOOOO.o0000OO.OooO00o(OooO0OO.o0000o0O);
            if (OooO00o != null) {
                this.ca = OooO0o.OooO00o(OooO00o.OooO0Oo());
            }
        }
    }

    public final OooO0o HISPj7KHQ7() {
        return this.ca;
    }
}
