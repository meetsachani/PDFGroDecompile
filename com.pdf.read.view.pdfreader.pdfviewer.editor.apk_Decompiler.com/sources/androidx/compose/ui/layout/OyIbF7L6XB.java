package androidx.compose.ui.layout;

import java.util.ArrayList;
import java.util.List;
import kotlin.collections.HISPj7KHQ7;
import oOOO0O0O.o0000OO.C1178OooOO0o;
import oOOO0O0O.o0000OO.C1179OooOOOo;
import oOOO0O0O.o0000OO.C1186OooOoO;
import oOOO0O0O.o0000OO.OooOOO;
import oOOO0O0O.o0000OOo.OooO0OO;
import oOOO0O0O.o000Ooo.C1483HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7;

public final class OyIbF7L6XB extends OooO0OO {
    public static final OyIbF7L6XB HISPj7KHQ7 = new OooO0OO("Undefined intrinsics block and it is required");

    public final OooOOO BsUTWEAMAI(C1179OooOOOo oooOOOo, List list, long j) {
        C8255OooO0o0.OooOOO0(oooOOOo, "$this$measure");
        if (list.isEmpty()) {
            return oooOOOo.OooOooo(C1483HISPj7KHQ7.OooO0O0(j), C1483HISPj7KHQ7.OooO00o(j), HISPj7KHQ7.BsUTWEAMAI(), RootMeasurePolicy$measure$1.INSTANCE);
        }
        if (list.size() == 1) {
            C1186OooOoO cWbN6pumKk = ((C1178OooOO0o) list.get(0)).cWbN6pumKk(j);
            return oooOOOo.OooOooo(C8275HISPj7KHQ7.OooOOo(cWbN6pumKk.OooOoOO(), j), C8275HISPj7KHQ7.OooOOo0(cWbN6pumKk.OooO0oO(), j), HISPj7KHQ7.BsUTWEAMAI(), new RootMeasurePolicy$measure$2(cWbN6pumKk));
        }
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i = 0; i < size; i++) {
            arrayList.add(((C1178OooOO0o) list.get(i)).cWbN6pumKk(j));
        }
        int size2 = arrayList.size();
        int i2 = 0;
        int i3 = 0;
        for (int i4 = 0; i4 < size2; i4++) {
            C1186OooOoO oooOoO = (C1186OooOoO) arrayList.get(i4);
            i2 = Math.max(oooOoO.OooOoOO(), i2);
            i3 = Math.max(oooOoO.OooO0oO(), i3);
        }
        return oooOOOo.OooOooo(C8275HISPj7KHQ7.OooOOo(i2, j), C8275HISPj7KHQ7.OooOOo0(i3, j), HISPj7KHQ7.BsUTWEAMAI(), new RootMeasurePolicy$measure$4(arrayList));
    }
}
