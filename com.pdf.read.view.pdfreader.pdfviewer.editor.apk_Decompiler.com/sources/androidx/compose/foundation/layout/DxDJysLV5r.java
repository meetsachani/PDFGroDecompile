package androidx.compose.foundation.layout;

import java.util.List;
import kotlin.collections.HISPj7KHQ7;
import kotlin.jvm.internal.Ref$IntRef;
import oOOO0O0O.OooooOo.C0951OooO0Oo;
import oOOO0O0O.o0000OO.C1178OooOO0o;
import oOOO0O0O.o0000OO.C1179OooOOOo;
import oOOO0O0O.o0000OO.C1186OooOoO;
import oOOO0O0O.o0000OO.OooOOO;
import oOOO0O0O.o0000OO.OooOOO0;
import oOOO0O0O.o000Ooo.C1483HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8259OooOO0O;
import oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7;

public final class DxDJysLV5r implements OooOOO0 {
    public final /* synthetic */ boolean HISPj7KHQ7;
    public final /* synthetic */ oOOO0O0O.o000000o.DxDJysLV5r Wja3o2vx62;

    public DxDJysLV5r(oOOO0O0O.o000000o.DxDJysLV5r dxDJysLV5r, boolean z) {
        this.HISPj7KHQ7 = z;
        this.Wja3o2vx62 = dxDJysLV5r;
    }

    public final OooOOO BsUTWEAMAI(C1179OooOOOo oooOOOo, List list, long j) {
        int OooO0O0;
        int OooO00o;
        C1186OooOoO cWbN6pumKk;
        C1179OooOOOo oooOOOo2 = oooOOOo;
        List list2 = list;
        C8255OooO0o0.OooOOO0(oooOOOo2, "$this$MeasurePolicy");
        if (list.isEmpty()) {
            return oooOOOo2.OooOooo(C1483HISPj7KHQ7.OooO0O0(j), C1483HISPj7KHQ7.OooO00o(j), HISPj7KHQ7.BsUTWEAMAI(), BoxKt$boxMeasurePolicy$1$measure$1.INSTANCE);
        }
        long Wja3o2vx622 = this.HISPj7KHQ7 ? j : C1483HISPj7KHQ7.Wja3o2vx62(j, 0, 0, 0, 0, 10);
        boolean z = false;
        if (list.size() == 1) {
            C1178OooOO0o oooOO0o = (C1178OooOO0o) list2.get(0);
            Object Wja3o2vx623 = oooOO0o.Wja3o2vx62();
            C0951OooO0Oo oooO0Oo = Wja3o2vx623 instanceof C0951OooO0Oo ? (C0951OooO0Oo) Wja3o2vx623 : null;
            if (oooO0Oo != null) {
                z = oooO0Oo.SJowARcXwM();
            }
            if (!z) {
                cWbN6pumKk = oooOO0o.cWbN6pumKk(Wja3o2vx622);
                OooO0O0 = Math.max(C1483HISPj7KHQ7.OooO0O0(j), cWbN6pumKk.OooOoOO());
                OooO00o = Math.max(C1483HISPj7KHQ7.OooO00o(j), cWbN6pumKk.OooO0oO());
            } else {
                OooO0O0 = C1483HISPj7KHQ7.OooO0O0(j);
                OooO00o = C1483HISPj7KHQ7.OooO00o(j);
                cWbN6pumKk = oooOO0o.cWbN6pumKk(C8259OooOO0O.OooOo(C1483HISPj7KHQ7.OooO0O0(j), C1483HISPj7KHQ7.OooO00o(j)));
            }
            int i = OooO0O0;
            int i2 = OooO00o;
            return oooOOOo2.OooOooo(i, i2, HISPj7KHQ7.BsUTWEAMAI(), new BoxKt$boxMeasurePolicy$1$measure$2(cWbN6pumKk, oooOO0o, oooOOOo, i, i2, this.Wja3o2vx62));
        }
        C1186OooOoO[] oooOoOArr = new C1186OooOoO[list.size()];
        Ref$IntRef ref$IntRef = new Ref$IntRef();
        ref$IntRef.element = C1483HISPj7KHQ7.OooO0O0(j);
        Ref$IntRef ref$IntRef2 = new Ref$IntRef();
        ref$IntRef2.element = C1483HISPj7KHQ7.OooO00o(j);
        int size = list.size();
        boolean z2 = false;
        for (int i3 = 0; i3 < size; i3++) {
            C1178OooOO0o oooOO0o2 = (C1178OooOO0o) list2.get(i3);
            Object Wja3o2vx624 = oooOO0o2.Wja3o2vx62();
            C0951OooO0Oo oooO0Oo2 = Wja3o2vx624 instanceof C0951OooO0Oo ? (C0951OooO0Oo) Wja3o2vx624 : null;
            if (!(oooO0Oo2 != null ? oooO0Oo2.SJowARcXwM() : false)) {
                C1186OooOoO cWbN6pumKk2 = oooOO0o2.cWbN6pumKk(Wja3o2vx622);
                oooOoOArr[i3] = cWbN6pumKk2;
                ref$IntRef.element = Math.max(ref$IntRef.element, cWbN6pumKk2.OooOoOO());
                ref$IntRef2.element = Math.max(ref$IntRef2.element, cWbN6pumKk2.OooO0oO());
            } else {
                z2 = true;
            }
        }
        if (z2) {
            int i4 = ref$IntRef.element;
            int i5 = i4 != Integer.MAX_VALUE ? i4 : 0;
            int i6 = ref$IntRef2.element;
            long HISPj7KHQ72 = C8275HISPj7KHQ7.HISPj7KHQ7(i5, i4, i6 != Integer.MAX_VALUE ? i6 : 0, i6);
            int size2 = list.size();
            for (int i7 = 0; i7 < size2; i7++) {
                C1178OooOO0o oooOO0o3 = (C1178OooOO0o) list2.get(i7);
                Object Wja3o2vx625 = oooOO0o3.Wja3o2vx62();
                C0951OooO0Oo oooO0Oo3 = Wja3o2vx625 instanceof C0951OooO0Oo ? (C0951OooO0Oo) Wja3o2vx625 : null;
                if (oooO0Oo3 != null ? oooO0Oo3.SJowARcXwM() : false) {
                    oooOoOArr[i7] = oooOO0o3.cWbN6pumKk(HISPj7KHQ72);
                }
            }
        }
        return oooOOOo2.OooOooo(ref$IntRef.element, ref$IntRef2.element, HISPj7KHQ7.BsUTWEAMAI(), new BoxKt$boxMeasurePolicy$1$measure$5(oooOoOArr, list, oooOOOo, ref$IntRef, ref$IntRef2, this.Wja3o2vx62));
    }
}
