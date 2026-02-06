package androidx.compose.foundation.layout;

import androidx.compose.runtime.DxDJysLV5r;
import oOOO0O0O.OooooOo.C0950OooO0OO;
import oOOO0O0O.OooooOo.C0958OooOO0o;
import oOOO0O0O.OooooOo.C0959OooOOO;
import oOOO0O0O.o000000o.C1079HISPj7KHQ7;
import oOOO0O0O.o000000o.C1080Wja3o2vx62;
import oOOO0O0O.o0000OO.OooOOO0;
import oOOO0O0O.o00oO0o.C3058R7N8DF4OVS;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOOO0OO0.Wja3o2vx62;

public abstract class cWbN6pumKk {
    private static final OooOOO0 DefaultColumnMeasurePolicy;

    static {
        LayoutOrientation layoutOrientation = LayoutOrientation.Vertical;
        float HISPj7KHQ7 = Wja3o2vx62.R7N8DF4OVS().HISPj7KHQ7();
        int i = C0959OooOOO.HISPj7KHQ7;
        C1080Wja3o2vx62 OooO0O0 = C1079HISPj7KHQ7.OooO0O0();
        C8255OooO0o0.OooOOO0(OooO0O0, "horizontal");
        DefaultColumnMeasurePolicy = Wja3o2vx62.OoooO0(HISPj7KHQ7, layoutOrientation, SizeMode.Wrap, ColumnKt$DefaultColumnMeasurePolicy$1.INSTANCE, new C0958OooOO0o(OooO0O0));
    }

    public static final OooOOO0 HISPj7KHQ7(C0950OooO0OO oooO0OO, C1080Wja3o2vx62 wja3o2vx62, C3061cWbN6pumKk cwbn6pumkk) {
        Object OoooO0;
        C8255OooO0o0.OooOOO0(oooO0OO, "verticalArrangement");
        C8255OooO0o0.OooOOO0(wja3o2vx62, "horizontalAlignment");
        DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) cwbn6pumkk;
        dxDJysLV5r.o0ooOO0(1089876336);
        dxDJysLV5r.o0ooOO0(511388516);
        boolean OooO0oO = dxDJysLV5r.OooO0oO(oooO0OO) | dxDJysLV5r.OooO0oO(wja3o2vx62);
        Object OooooOo = dxDJysLV5r.OooooOo();
        if (OooO0oO || OooooOo == C3058R7N8DF4OVS.HISPj7KHQ7()) {
            if (!oooO0OO.equals(Wja3o2vx62.R7N8DF4OVS()) || !wja3o2vx62.equals(C1079HISPj7KHQ7.OooO0O0())) {
                LayoutOrientation layoutOrientation = LayoutOrientation.Vertical;
                float HISPj7KHQ7 = oooO0OO.HISPj7KHQ7();
                int i = C0959OooOOO.HISPj7KHQ7;
                OoooO0 = Wja3o2vx62.OoooO0(HISPj7KHQ7, layoutOrientation, SizeMode.Wrap, new ColumnKt$columnMeasurePolicy$1$1(oooO0OO), new C0958OooOO0o(wja3o2vx62));
            } else {
                OoooO0 = DefaultColumnMeasurePolicy;
            }
            OooooOo = OoooO0;
            dxDJysLV5r.o000000(OooooOo);
        }
        dxDJysLV5r.OooOo(false);
        OooOOO0 oooOOO0 = (OooOOO0) OooooOo;
        dxDJysLV5r.OooOo(false);
        return oooOOO0;
    }
}
