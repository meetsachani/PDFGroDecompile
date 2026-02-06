package oOOO0O0O.o0000o0O;

import androidx.compose.ui.unit.LayoutDirection;
import kotlin.NoWhenBranchMatchedException;
import oOOO0O0O.o000O0o.OyIbF7L6XB;
import oOOO0O0O.o000O0o.cWbN6pumKk;
import oOOO0O0O.o000Ooo.C1484OooO00o;
import oOOO0O0O.o000Ooo.C1485OooO0O0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public abstract class OooO0OO {
    private static final long DefaultLineHeight = C1484OooO00o.Unspecified;
    public static final /* synthetic */ int HISPj7KHQ7 = 0;

    static {
        int i = C1484OooO00o.HISPj7KHQ7;
    }

    public static final OooO0O0 HISPj7KHQ7(OooO0O0 oooO0O0, LayoutDirection layoutDirection) {
        int i;
        C8255OooO0o0.OooOOO0(oooO0O0, "style");
        C8255OooO0o0.OooOOO0(layoutDirection, "direction");
        cWbN6pumKk BsUTWEAMAI = oooO0O0.BsUTWEAMAI();
        cWbN6pumKk cwbn6pumkk = new cWbN6pumKk(BsUTWEAMAI != null ? BsUTWEAMAI.SJowARcXwM() : cWbN6pumKk.Start);
        OyIbF7L6XB R7N8DF4OVS = oooO0O0.R7N8DF4OVS();
        if (R7N8DF4OVS == null ? false : OyIbF7L6XB.R7N8DF4OVS(R7N8DF4OVS.cWbN6pumKk(), OyIbF7L6XB.Content)) {
            int i2 = OooOOOO.HISPj7KHQ7[layoutDirection.ordinal()];
            if (i2 == 1) {
                i = OyIbF7L6XB.ContentOrLtr;
            } else if (i2 == 2) {
                i = OyIbF7L6XB.ContentOrRtl;
            } else {
                throw new NoWhenBranchMatchedException();
            }
        } else if (R7N8DF4OVS == null) {
            int i3 = OooOOOO.HISPj7KHQ7[layoutDirection.ordinal()];
            if (i3 == 1) {
                i = OyIbF7L6XB.Ltr;
            } else if (i3 == 2) {
                i = OyIbF7L6XB.Rtl;
            } else {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            i = R7N8DF4OVS.cWbN6pumKk();
        }
        OyIbF7L6XB oyIbF7L6XB = new OyIbF7L6XB(i);
        long Wja3o2vx62 = C1485OooO0O0.DxDJysLV5r(oooO0O0.Wja3o2vx62()) ? DefaultLineHeight : oooO0O0.Wja3o2vx62();
        oOOO0O0O.o000O0o.OooO0OO cWbN6pumKk = oooO0O0.cWbN6pumKk();
        if (cWbN6pumKk == null) {
            cWbN6pumKk = oOOO0O0O.o000O0o.OooO0OO.None;
        }
        return new OooO0O0(cwbn6pumkk, oyIbF7L6XB, Wja3o2vx62, cWbN6pumKk, oooO0O0.DxDJysLV5r(), oooO0O0.eyd3OXAZgV());
    }
}
