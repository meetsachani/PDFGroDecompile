package androidx.compose.animation;

import java.util.ArrayList;
import java.util.List;
import kotlin.collections.HISPj7KHQ7;
import oOOO0O0O.OoooOoo.C0826R7N8DF4OVS;
import oOOO0O0O.o0000OO.C1178OooOO0o;
import oOOO0O0O.o0000OO.C1179OooOOOo;
import oOOO0O0O.o0000OO.C1186OooOoO;
import oOOO0O0O.o0000OO.OooOOO;
import oOOO0O0O.o0000OO.OooOOO0;
import oOOO0O0O.o000Ooo.C1488OyIbF7L6XB;
import oOOO0O0O.oO0oO0.C8181OooOO0o;
import oOOO0O0O.oO0oO0.OooOO0;
import oOOO0O0O.oO0oO0.OooOO0O;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOOoo.C8313OooO0Oo;
import oOOO0O0O.oOOoOoOO.C9591OooOO0o;

public final class DxDJysLV5r implements OooOOO0 {
    private final C0826R7N8DF4OVS scope;

    public DxDJysLV5r(C0826R7N8DF4OVS r7n8df4ovs) {
        C8255OooO0o0.OooOOO0(r7n8df4ovs, "scope");
        this.scope = r7n8df4ovs;
    }

    public final OooOOO BsUTWEAMAI(C1179OooOOOo oooOOOo, List list, long j) {
        Object obj;
        C8255OooO0o0.OooOOO0(oooOOOo, "$this$measure");
        Iterable<C1178OooOO0o> iterable = list;
        ArrayList arrayList = new ArrayList(C8181OooOO0o.o0ooOO0(iterable, 10));
        for (C1178OooOO0o cWbN6pumKk : iterable) {
            arrayList.add(cWbN6pumKk.cWbN6pumKk(j));
        }
        int i = 1;
        Object obj2 = null;
        int i2 = 0;
        if (arrayList.isEmpty()) {
            obj = null;
        } else {
            obj = arrayList.get(0);
            int OooOoOO = ((C1186OooOoO) obj).OooOoOO();
            int o00Oo0 = OooOO0O.o00Oo0(arrayList);
            if (1 <= o00Oo0) {
                int i3 = 1;
                while (true) {
                    Object obj3 = arrayList.get(i3);
                    int OooOoOO2 = ((C1186OooOoO) obj3).OooOoOO();
                    if (OooOoOO < OooOoOO2) {
                        obj = obj3;
                        OooOoOO = OooOoOO2;
                    }
                    if (i3 == o00Oo0) {
                        break;
                    }
                    i3++;
                }
            }
        }
        C1186OooOoO oooOoO = (C1186OooOoO) obj;
        int OooOoOO3 = oooOoO != null ? oooOoO.OooOoOO() : 0;
        if (!arrayList.isEmpty()) {
            obj2 = arrayList.get(0);
            int OooO0oO = ((C1186OooOoO) obj2).OooO0oO();
            int o00Oo02 = OooOO0O.o00Oo0(arrayList);
            if (1 <= o00Oo02) {
                while (true) {
                    Object obj4 = arrayList.get(i);
                    int OooO0oO2 = ((C1186OooOoO) obj4).OooO0oO();
                    if (OooO0oO < OooO0oO2) {
                        obj2 = obj4;
                        OooO0oO = OooO0oO2;
                    }
                    if (i == o00Oo02) {
                        break;
                    }
                    i++;
                }
            }
        }
        C1186OooOoO oooOoO2 = (C1186OooOoO) obj2;
        if (oooOoO2 != null) {
            i2 = oooOoO2.OooO0oO();
        }
        this.scope.HISPj7KHQ7().setValue(new C1488OyIbF7L6XB(C9591OooOO0o.eyd3OXAZgV(OooOoOO3, i2)));
        return oooOOOo.OooOooo(OooOoOO3, i2, HISPj7KHQ7.BsUTWEAMAI(), new AnimatedEnterExitMeasurePolicy$measure$1(arrayList));
    }

    public final int DxDJysLV5r(C1179OooOOOo oooOOOo, List list, int i) {
        C8255OooO0o0.OooOOO0(oooOOOo, "<this>");
        Integer num = (Integer) C8313OooO0Oo.OyIbF7L6XB(C8313OooO0Oo.cWbN6pumKk(OooOO0.o000000(list), new AnimatedEnterExitMeasurePolicy$maxIntrinsicWidth$1(i)));
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    public final int HISPj7KHQ7(C1179OooOOOo oooOOOo, List list, int i) {
        C8255OooO0o0.OooOOO0(oooOOOo, "<this>");
        Integer num = (Integer) C8313OooO0Oo.OyIbF7L6XB(C8313OooO0Oo.cWbN6pumKk(OooOO0.o000000(list), new AnimatedEnterExitMeasurePolicy$minIntrinsicWidth$1(i)));
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    public final int Wja3o2vx62(C1179OooOOOo oooOOOo, List list, int i) {
        C8255OooO0o0.OooOOO0(oooOOOo, "<this>");
        Integer num = (Integer) C8313OooO0Oo.OyIbF7L6XB(C8313OooO0Oo.cWbN6pumKk(OooOO0.o000000(list), new AnimatedEnterExitMeasurePolicy$minIntrinsicHeight$1(i)));
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    public final int eyd3OXAZgV(C1179OooOOOo oooOOOo, List list, int i) {
        C8255OooO0o0.OooOOO0(oooOOOo, "<this>");
        Integer num = (Integer) C8313OooO0Oo.OyIbF7L6XB(C8313OooO0Oo.cWbN6pumKk(OooOO0.o000000(list), new AnimatedEnterExitMeasurePolicy$maxIntrinsicHeight$1(i)));
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }
}
