package oOOO0O0O.o0Oo0;

import oOOO0O0O.o0OOo0O.C4166OooOooo;
import oOOO0O0O.o0OOo0O.C4168Oooo00O;
import oOOO0O0O.o0OOo0O.Oooo000;
import oOOO0O0O.o0OOo0o0.C4306cWbN6pumKk;

public final class eyd3OXAZgV implements C4541OoooOo0 {
    public final /* synthetic */ DxDJysLV5r o0000OO;
    public final C4541OoooOo0 o0000OO0;
    private boolean sentEos;

    public eyd3OXAZgV(DxDJysLV5r dxDJysLV5r, C4541OoooOo0 ooooOo0) {
        this.o0000OO = dxDJysLV5r;
        this.o0000OO0 = ooooOo0;
    }

    public final int BsUTWEAMAI(C4168Oooo00O oooo00O, C4306cWbN6pumKk cwbn6pumkk, int i) {
        DxDJysLV5r dxDJysLV5r = this.o0000OO;
        if (dxDJysLV5r.BsUTWEAMAI()) {
            return -3;
        }
        if (this.sentEos) {
            cwbn6pumkk.BsUTWEAMAI(4);
            return -4;
        }
        int BsUTWEAMAI = this.o0000OO0.BsUTWEAMAI(oooo00O, cwbn6pumkk, i);
        if (BsUTWEAMAI == -5) {
            Oooo000 oooo000 = oooo00O.Wja3o2vx62;
            oooo000.getClass();
            int i2 = oooo000.o000O0O0;
            int i3 = oooo000.o000OO0O;
            if (!(i3 == 0 && i2 == 0)) {
                if (dxDJysLV5r.o0000OO != 0) {
                    i3 = 0;
                }
                if (dxDJysLV5r.o0000OOO != Long.MIN_VALUE) {
                    i2 = 0;
                }
                C4166OooOooo oooOooo = new C4166OooOooo(oooo000);
                oooOooo.OooOooO(i3);
                oooOooo.OooOooo(i2);
                oooo00O.Wja3o2vx62 = new Oooo000(oooOooo);
            }
            return -5;
        }
        long j = dxDJysLV5r.o0000OOO;
        if (j == Long.MIN_VALUE || ((BsUTWEAMAI != -4 || cwbn6pumkk.o0000OOo < j) && (BsUTWEAMAI != -3 || dxDJysLV5r.getBufferedPositionUs() != Long.MIN_VALUE || cwbn6pumkk.o0000OOO))) {
            return BsUTWEAMAI;
        }
        cwbn6pumkk.Wja3o2vx62();
        cwbn6pumkk.BsUTWEAMAI(4);
        this.sentEos = true;
        return -4;
    }

    public final void HISPj7KHQ7() {
        this.sentEos = false;
    }

    public final boolean isReady() {
        return !this.o0000OO.BsUTWEAMAI() && this.o0000OO0.isReady();
    }

    public final void maybeThrowError() {
        this.o0000OO0.maybeThrowError();
    }

    public final int skipData(long j) {
        if (this.o0000OO.BsUTWEAMAI()) {
            return -3;
        }
        return this.o0000OO0.skipData(j);
    }
}
