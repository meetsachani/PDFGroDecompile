package androidx.compose.foundation.layout;

import androidx.compose.runtime.DxDJysLV5r;
import oOOO0O0O.OooooOo.C0959OooOOO;
import oOOO0O0O.OooooOo.C0960OooOOO0;
import oOOO0O0O.OooooOo.C0992R7N8DF4OVS;
import oOOO0O0O.o000000o.C1079HISPj7KHQ7;
import oOOO0O0O.o000000o.eyd3OXAZgV;
import oOOO0O0O.o0000OO.OooOOO0;
import oOOO0O0O.o00oO0o.C3058R7N8DF4OVS;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOOO0OO0.Wja3o2vx62;

/* renamed from: androidx.compose.foundation.layout.OooO0oo  reason: case insensitive filesystem */
public abstract class C0297OooO0oo {
    private static final OooOOO0 DefaultRowMeasurePolicy;

    static {
        LayoutOrientation layoutOrientation = LayoutOrientation.Horizontal;
        float HISPj7KHQ7 = Wja3o2vx62.BsUTWEAMAI().HISPj7KHQ7();
        int i = C0959OooOOO.HISPj7KHQ7;
        eyd3OXAZgV OooO0OO = C1079HISPj7KHQ7.OooO0OO();
        C8255OooO0o0.OooOOO0(OooO0OO, "vertical");
        DefaultRowMeasurePolicy = Wja3o2vx62.OoooO0(HISPj7KHQ7, layoutOrientation, SizeMode.Wrap, RowKt$DefaultRowMeasurePolicy$1.INSTANCE, new C0960OooOOO0(OooO0OO));
    }

    public static final OooOOO0 HISPj7KHQ7(C0992R7N8DF4OVS r7n8df4ovs, eyd3OXAZgV eyd3oxazgv, C3061cWbN6pumKk cwbn6pumkk) {
        Object OoooO0;
        C8255OooO0o0.OooOOO0(r7n8df4ovs, "horizontalArrangement");
        C8255OooO0o0.OooOOO0(eyd3oxazgv, "verticalAlignment");
        DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) cwbn6pumkk;
        dxDJysLV5r.o0ooOO0(-837807694);
        dxDJysLV5r.o0ooOO0(511388516);
        boolean OooO0oO = dxDJysLV5r.OooO0oO(r7n8df4ovs) | dxDJysLV5r.OooO0oO(eyd3oxazgv);
        Object OooooOo = dxDJysLV5r.OooooOo();
        if (OooO0oO || OooooOo == C3058R7N8DF4OVS.HISPj7KHQ7()) {
            if (!r7n8df4ovs.equals(Wja3o2vx62.BsUTWEAMAI()) || !eyd3oxazgv.equals(C1079HISPj7KHQ7.OooO0OO())) {
                LayoutOrientation layoutOrientation = LayoutOrientation.Horizontal;
                float HISPj7KHQ7 = r7n8df4ovs.HISPj7KHQ7();
                int i = C0959OooOOO.HISPj7KHQ7;
                OoooO0 = Wja3o2vx62.OoooO0(HISPj7KHQ7, layoutOrientation, SizeMode.Wrap, new RowKt$rowMeasurePolicy$1$1(r7n8df4ovs), new C0960OooOOO0(eyd3oxazgv));
            } else {
                OoooO0 = DefaultRowMeasurePolicy;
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
