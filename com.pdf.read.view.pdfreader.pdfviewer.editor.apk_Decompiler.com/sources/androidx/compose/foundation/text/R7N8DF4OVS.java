package androidx.compose.foundation.text;

import androidx.compose.runtime.snapshots.eyd3OXAZgV;
import androidx.compose.ui.unit.LayoutDirection;
import java.util.List;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.collections.HISPj7KHQ7;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.o000000.SJowARcXwM;
import oOOO0O0O.o0000OO.C1179OooOOOo;
import oOOO0O0O.o0000OO.OooOOO;
import oOOO0O0O.o0000OO.OooOOO0;
import oOOO0O0O.o0000o0O.OooOO0O;
import oOOO0O0O.o00O0O.OooO;
import oOOO0O0O.o00O0O.OooO0O0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7;

public final class R7N8DF4OVS implements OooOOO0 {
    public final /* synthetic */ OooO0o HISPj7KHQ7;
    public final /* synthetic */ Function1 Wja3o2vx62;

    public R7N8DF4OVS(OooO0o oooO0o, Function1 function1) {
        this.HISPj7KHQ7 = oooO0o;
        this.Wja3o2vx62 = function1;
    }

    public final OooOOO BsUTWEAMAI(C1179OooOOOo oooOOOo, List list, long j) {
        SJowARcXwM OooO0OO;
        C8255OooO0o0.OooOOO0(oooOOOo, "$this$measure");
        OooO0o oooO0o = this.HISPj7KHQ7;
        OooOO0O oooOO0O = null;
        SJowARcXwM OooOO0 = eyd3OXAZgV.OooOO0((SJowARcXwM) eyd3OXAZgV.threadSnapshot.HISPj7KHQ7(), (Function1) null, false);
        try {
            OooO0OO = OooOO0.OooO0OO();
            OooO cWbN6pumKk = oooO0o.cWbN6pumKk();
            if (cWbN6pumKk != null) {
                oooOO0O = cWbN6pumKk.cWbN6pumKk();
            }
            SJowARcXwM.OooOO0(OooO0OO);
            OooOO0.DxDJysLV5r();
            OooO0O0 OooO0oo = oooO0o.OooO0oo();
            LayoutDirection layoutDirection = oooOOOo.getLayoutDirection();
            C8255OooO0o0.OooOOO0(OooO0oo, "textDelegate");
            C8255OooO0o0.OooOOO0(layoutDirection, "layoutDirection");
            OooOO0O OooO00o = OooO0oo.OooO00o(j, layoutDirection, oooOO0O);
            Triple triple = new Triple(Integer.valueOf((int) (OooO00o.OooOOOo() >> 32)), Integer.valueOf((int) (OooO00o.OooOOOo() & 4294967295L)), OooO00o);
            int intValue = ((Number) triple.component1()).intValue();
            int intValue2 = ((Number) triple.component2()).intValue();
            OooOO0O oooOO0O2 = (OooOO0O) triple.component3();
            if (!C8255OooO0o0.OooO0o(oooOO0O, oooOO0O2)) {
                oooO0o.OooOOO0(new OooO(oooOO0O2));
                this.Wja3o2vx62.invoke(oooOO0O2);
            }
            return oooOOOo.OooOooo(intValue, intValue2, HISPj7KHQ7.SJowARcXwM(new Pair(androidx.compose.ui.layout.HISPj7KHQ7.HISPj7KHQ7(), Integer.valueOf(C8275HISPj7KHQ7.OoooOO0(oooOO0O2.BsUTWEAMAI()))), new Pair(androidx.compose.ui.layout.HISPj7KHQ7.Wja3o2vx62(), Integer.valueOf(C8275HISPj7KHQ7.OoooOO0(oooOO0O2.SJowARcXwM())))), CoreTextFieldKt$CoreTextField$5$1$1$2$measure$1.INSTANCE);
        } catch (Throwable th) {
            OooOO0.DxDJysLV5r();
            throw th;
        }
    }

    public final int DxDJysLV5r(C1179OooOOOo oooOOOo, List list, int i) {
        C8255OooO0o0.OooOOO0(oooOOOo, "<this>");
        OooO0o oooO0o = this.HISPj7KHQ7;
        oooO0o.OooO0oo().OooO0O0(oooOOOo.getLayoutDirection());
        return (int) ((float) Math.ceil((double) oooO0o.OooO0oo().DxDJysLV5r().Wja3o2vx62()));
    }
}
