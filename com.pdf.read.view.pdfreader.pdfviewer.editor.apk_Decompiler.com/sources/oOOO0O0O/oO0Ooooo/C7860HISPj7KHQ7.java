package oOOO0O0O.oO0OOOoo;

import oOOO0O0O.oO00o000.Wja3o2vx62;
import oOOO0O0O.oOOoOOO0.C9556DxDJysLV5r;
import oOOO0O0O.oOOoOOO0.C9559OooO00o;
import oOOO0O0O.oOOoOOO0.C9574Wja3o2vx62;

/* renamed from: oOOO0O0O.oO0OOOoo.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C7860HISPj7KHQ7 extends Wja3o2vx62 {
    public final /* synthetic */ int o0000OO;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C7860HISPj7KHQ7(C9556DxDJysLV5r dxDJysLV5r, int i) {
        super(dxDJysLV5r);
        this.o0000OO = i;
        switch (i) {
            case 1:
                super(dxDJysLV5r);
                C9574Wja3o2vx62 o0Oo0oo = dxDJysLV5r.o0Oo0oo(C9559OooO00o.o00OO0);
                C9559OooO00o oooO00o = C9559OooO00o.o00O00Oo;
                if (!o0Oo0oo.equals(oooO00o)) {
                    throw new IllegalArgumentException("Provided dictionary is not of type '" + oooO00o + "'");
                }
                return;
            default:
                C9574Wja3o2vx62 o0Oo0oo2 = dxDJysLV5r.o0Oo0oo(C9559OooO00o.o00OO0);
                C9559OooO00o oooO00o2 = C9559OooO00o.o00O00OO;
                if (!o0Oo0oo2.equals(oooO00o2)) {
                    throw new IllegalArgumentException("Provided dictionary is not of type '" + oooO00o2 + "'");
                }
                return;
        }
    }

    public String toString() {
        switch (this.o0000OO) {
            case 0:
                return super.toString() + " (" + this.o0000OO0.o00000o0(C9559OooO00o.o00O000) + ")";
            default:
                return super.toString();
        }
    }
}
