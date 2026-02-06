package oOOO0O0O.Oooo0o0;

import oOOO0O0O.o000Oooo.C1550OoooOo0;
import oOOO0O0O.o000Oooo.C1552OoooOoo;

/* renamed from: oOOO0O0O.Oooo0o0.OooO0oo  reason: case insensitive filesystem */
public final class C0622OooO0oo implements Runnable {
    public final /* synthetic */ OooOo o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ C0622OooO0oo(OooOo oooOo, int i) {
        this.o0000OO0 = i;
        this.o0000OO = oooOo;
    }

    public final void run() {
        switch (this.o0000OO0) {
            case 0:
                OooOo oooOo = this.o0000OO;
                if ((oooOo.o000Ooo & 1) != 0) {
                    oooOo.OooOooo(0);
                }
                if ((oooOo.o000Ooo & 4096) != 0) {
                    oooOo.OooOooo(108);
                }
                oooOo.o000O0o = false;
                oooOo.o000Ooo = 0;
                return;
            default:
                OooOo oooOo2 = this.o0000OO;
                oooOo2.o0000o0o.showAtLocation(oooOo2.o0000o0O, 55, 0, 0);
                C1552OoooOoo ooooOoo = oooOo2.o0000oO0;
                if (ooooOoo != null) {
                    ooooOoo.Wja3o2vx62();
                }
                if (oooOo2.OoooO0O()) {
                    oooOo2.o0000o0O.setAlpha(0.0f);
                    C1552OoooOoo Wja3o2vx62 = C1550OoooOo0.Wja3o2vx62(oooOo2.o0000o0O);
                    Wja3o2vx62.HISPj7KHQ7(1.0f);
                    oooOo2.o0000oO0 = Wja3o2vx62;
                    Wja3o2vx62.OyIbF7L6XB(new OooOO0(this, 0));
                    return;
                }
                oooOo2.o0000o0O.setAlpha(1.0f);
                oooOo2.o0000o0O.setVisibility(0);
                return;
        }
    }
}
