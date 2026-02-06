package androidx.compose.foundation.text;

import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.HISPj7KHQ7;
import oOOO0O0O.o00000OO.DxDJysLV5r;
import oOOO0O0O.o0000OO.C1178OooOO0o;
import oOOO0O0O.o0000OO.C1179OooOOOo;
import oOOO0O0O.o0000OO.OooOOO;
import oOOO0O0O.o0000OO.OooOOO0;
import oOOO0O0O.o0000o0O.OooOO0O;
import oOOO0O0O.o000Ooo.C1492cWbN6pumKk;
import oOOO0O0O.o00Oo0.OooO;
import oOOO0O0O.o00Oo0.OooOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7;
import oOOO0O0O.oOOO0OO0.Wja3o2vx62;

public final class OooO0O0 implements OooOOO0 {
    public final /* synthetic */ OooO0OO HISPj7KHQ7;

    public OooO0O0(OooO0OO oooO0OO) {
        this.HISPj7KHQ7 = oooO0OO;
    }

    public final OooOOO BsUTWEAMAI(C1179OooOOOo oooOOOo, List list, long j) {
        OooO eyd3OXAZgV;
        C8255OooO0o0.OooOOO0(oooOOOo, "$this$measure");
        OooO0OO oooO0OO = this.HISPj7KHQ7;
        OooOO0O eyd3OXAZgV2 = oooO0OO.SJowARcXwM().eyd3OXAZgV();
        OooOO0O OooO00o = oooO0OO.SJowARcXwM().OyIbF7L6XB().OooO00o(j, oooOOOo.getLayoutDirection(), eyd3OXAZgV2);
        if (!C8255OooO0o0.OooO0o(eyd3OXAZgV2, OooO00o)) {
            oooO0OO.SJowARcXwM().DxDJysLV5r().invoke(OooO00o);
            if (!(eyd3OXAZgV2 == null || C8255OooO0o0.OooO0o(eyd3OXAZgV2.OyIbF7L6XB().OooO00o(), OooO00o.OyIbF7L6XB().OooO00o()) || (eyd3OXAZgV = oooO0OO.selectionRegistrar) == null)) {
                ((OooOO0) eyd3OXAZgV).BsUTWEAMAI(oooO0OO.SJowARcXwM().cWbN6pumKk());
            }
        }
        oooO0OO.SJowARcXwM().OooO0O0(OooO00o);
        if (list.size() >= OooO00o.OooOOOO().size()) {
            List OooOOOO = OooO00o.OooOOOO();
            ArrayList arrayList = new ArrayList(OooOOOO.size());
            int size = OooOOOO.size();
            for (int i = 0; i < size; i++) {
                DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) OooOOOO.get(i);
                Pair pair = dxDJysLV5r != null ? new Pair(((C1178OooOO0o) list.get(i)).cWbN6pumKk(C8275HISPj7KHQ7.Wja3o2vx62((int) ((float) Math.floor((double) dxDJysLV5r.OooO0o0())), (int) ((float) Math.floor((double) dxDJysLV5r.SJowARcXwM())), 5)), new C1492cWbN6pumKk(Wja3o2vx62.HISPj7KHQ7(C8275HISPj7KHQ7.OoooOO0(dxDJysLV5r.OyIbF7L6XB()), C8275HISPj7KHQ7.OoooOO0(dxDJysLV5r.OooO0O0())))) : null;
                if (pair != null) {
                    arrayList.add(pair);
                }
            }
            return oooOOOo.OooOooo((int) (OooO00o.OooOOOo() >> 32), (int) (OooO00o.OooOOOo() & 4294967295L), HISPj7KHQ7.SJowARcXwM(new Pair(androidx.compose.ui.layout.HISPj7KHQ7.HISPj7KHQ7(), Integer.valueOf(C8275HISPj7KHQ7.OoooOO0(OooO00o.BsUTWEAMAI()))), new Pair(androidx.compose.ui.layout.HISPj7KHQ7.Wja3o2vx62(), Integer.valueOf(C8275HISPj7KHQ7.OoooOO0(OooO00o.SJowARcXwM())))), new TextController$measurePolicy$1$measure$2(arrayList));
        }
        throw new IllegalStateException("Check failed.".toString());
    }

    public final int DxDJysLV5r(C1179OooOOOo oooOOOo, List list, int i) {
        C8255OooO0o0.OooOOO0(oooOOOo, "<this>");
        OooO0OO oooO0OO = this.HISPj7KHQ7;
        oooO0OO.SJowARcXwM().OyIbF7L6XB().OooO0O0(oooOOOo.getLayoutDirection());
        return (int) ((float) Math.ceil((double) oooO0OO.SJowARcXwM().OyIbF7L6XB().DxDJysLV5r().Wja3o2vx62()));
    }

    public final int HISPj7KHQ7(C1179OooOOOo oooOOOo, List list, int i) {
        C8255OooO0o0.OooOOO0(oooOOOo, "<this>");
        OooO0OO oooO0OO = this.HISPj7KHQ7;
        oooO0OO.SJowARcXwM().OyIbF7L6XB().OooO0O0(oooOOOo.getLayoutDirection());
        return (int) ((float) Math.ceil((double) oooO0OO.SJowARcXwM().OyIbF7L6XB().DxDJysLV5r().eyd3OXAZgV()));
    }

    public final int Wja3o2vx62(C1179OooOOOo oooOOOo, List list, int i) {
        C8255OooO0o0.OooOOO0(oooOOOo, "<this>");
        return (int) (this.HISPj7KHQ7.SJowARcXwM().OyIbF7L6XB().OooO00o(C8275HISPj7KHQ7.HISPj7KHQ7(0, i, 0, Integer.MAX_VALUE), oooOOOo.getLayoutDirection(), (OooOO0O) null).OooOOOo() & 4294967295L);
    }

    public final int eyd3OXAZgV(C1179OooOOOo oooOOOo, List list, int i) {
        C8255OooO0o0.OooOOO0(oooOOOo, "<this>");
        return (int) (this.HISPj7KHQ7.SJowARcXwM().OyIbF7L6XB().OooO00o(C8275HISPj7KHQ7.HISPj7KHQ7(0, i, 0, Integer.MAX_VALUE), oooOOOo.getLayoutDirection(), (OooOO0O) null).OooOOOo() & 4294967295L);
    }
}
