package oOOO0O0O.o0OOoOo;

import com.mbridge.msdk.playercommon.exoplayer2.C;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.o0OOo0O.C4166OooOooo;
import oOOO0O0O.o0OOo0O.Oooo000;
import oOOO0O0O.o0OOo0oO.C4319OooO0oo;
import oOOO0O0O.o0OOo0oO.C4330OooOo;
import oOOO0O0O.o0OOo0oO.C4336OooOoO0;
import oOOO0O0O.o0Oo0Oo.C4643OooOoo0;
import oOOO0O0O.o0Oo0Oo.C4649Oooo0OO;
import oOOO0O0O.o0Oo0Oo.C4650Oooo0o0;

/* renamed from: oOOO0O0O.o0OOoOo.OooOOOo  reason: case insensitive filesystem */
public final class C4425OooOOOo implements C4429OooOo {
    private Oooo000 format;
    private C4336OooOoO0 output;
    private C4649Oooo0OO timestampAdjuster;

    public C4425OooOOOo(String str) {
        C4166OooOooo oooOooo = new C4166OooOooo();
        oooOooo.OoooOO0(str);
        this.format = new Oooo000(oooOooo);
    }

    public final void HISPj7KHQ7(C4643OooOoo0 oooOoo0) {
        C3607eyd3OXAZgV.OooO0o0(this.timestampAdjuster);
        int i = C4650Oooo0o0.HISPj7KHQ7;
        long DxDJysLV5r = this.timestampAdjuster.DxDJysLV5r();
        long BsUTWEAMAI = this.timestampAdjuster.BsUTWEAMAI();
        if (DxDJysLV5r != C.TIME_UNSET && BsUTWEAMAI != C.TIME_UNSET) {
            Oooo000 oooo000 = this.format;
            if (BsUTWEAMAI != oooo000.o0000ooO) {
                C4166OooOooo oooOooo = new C4166OooOooo(oooo000);
                oooOooo.OoooOo0(BsUTWEAMAI);
                Oooo000 oooo0002 = new Oooo000(oooOooo);
                this.format = oooo0002;
                this.output.Wja3o2vx62(oooo0002);
            }
            int HISPj7KHQ7 = oooOoo0.HISPj7KHQ7();
            this.output.DxDJysLV5r(HISPj7KHQ7, oooOoo0);
            this.output.HISPj7KHQ7(DxDJysLV5r, 1, HISPj7KHQ7, 0, (C4330OooOo) null);
        }
    }

    public final void Wja3o2vx62(C4649Oooo0OO oooo0OO, C4319OooO0oo oooO0oo, Oooo0 oooo0) {
        this.timestampAdjuster = oooo0OO;
        oooo0.HISPj7KHQ7();
        C4336OooOoO0 track = oooO0oo.track(oooo0.eyd3OXAZgV(), 5);
        this.output = track;
        track.Wja3o2vx62(this.format);
    }
}
