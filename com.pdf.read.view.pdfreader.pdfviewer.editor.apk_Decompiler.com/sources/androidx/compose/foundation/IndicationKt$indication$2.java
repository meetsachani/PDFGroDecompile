package androidx.compose.foundation;

import androidx.compose.runtime.DxDJysLV5r;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.Ooooo0o.C0891OooO0oO;
import oOOO0O0O.Ooooo0o.C0892OooO0oo;
import oOOO0O0O.Ooooo0o.OooO;
import oOOO0O0O.Ooooo0o.OooO00o;
import oOOO0O0O.OooooOO.C0932OooO0O0;
import oOOO0O0O.o000000o.OooO0O0;
import oOOO0O0O.o00oO0o.C3058R7N8DF4OVS;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class IndicationKt$indication$2 extends Lambda implements Function3<OooO0O0, C3061cWbN6pumKk, Integer, OooO0O0> {
    final /* synthetic */ C0891OooO0oO $indication;
    final /* synthetic */ C0932OooO0O0 $interactionSource;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public IndicationKt$indication$2(C0891OooO0oO oooO0oO, C0932OooO0O0 oooO0O0) {
        super(3);
        this.$indication = oooO0oO;
        this.$interactionSource = oooO0O0;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return invoke((OooO0O0) obj, (C3061cWbN6pumKk) obj2, ((Number) obj3).intValue());
    }

    public final OooO0O0 invoke(OooO0O0 oooO0O0, C3061cWbN6pumKk cwbn6pumkk, int i) {
        C8255OooO0o0.OooOOO0(oooO0O0, "$this$composed");
        DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) cwbn6pumkk;
        dxDJysLV5r.o0ooOO0(-353972293);
        C0891OooO0oO oooO0oO = this.$indication;
        if (oooO0oO == null) {
            oooO0oO = OooO00o.eyd3OXAZgV;
        }
        C0892OooO0oo HISPj7KHQ7 = oooO0oO.HISPj7KHQ7(this.$interactionSource, dxDJysLV5r);
        dxDJysLV5r.o0ooOO0(1157296644);
        boolean OooO0oO = dxDJysLV5r.OooO0oO(HISPj7KHQ7);
        Object OooooOo = dxDJysLV5r.OooooOo();
        if (OooO0oO || OooooOo == C3058R7N8DF4OVS.HISPj7KHQ7()) {
            OooooOo = new OooO(HISPj7KHQ7);
            dxDJysLV5r.o000000(OooooOo);
        }
        dxDJysLV5r.OooOo(false);
        OooO oooO = (OooO) OooooOo;
        dxDJysLV5r.OooOo(false);
        return oooO;
    }
}
