package androidx.compose.material;

import androidx.compose.ui.layout.HISPj7KHQ7;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import oOOO0O0O.o0000OO.C1178OooOO0o;
import oOOO0O0O.o0000OO.C1179OooOOOo;
import oOOO0O0O.o0000OO.C1186OooOoO;
import oOOO0O0O.o0000OO.OooOOO;
import oOOO0O0O.o0000OO.OooOOO0;
import oOOO0O0O.o000Ooo.C1482DxDJysLV5r;
import oOOO0O0O.o000Ooo.C1483HISPj7KHQ7;
import oOOO0O0O.oO0oO0.C8181OooOO0o;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: androidx.compose.material.OooOo0  reason: case insensitive filesystem */
public final class C0312OooOo0 implements OooOOO0 {
    public final /* synthetic */ List HISPj7KHQ7;

    public C0312OooOo0(List list) {
        this.HISPj7KHQ7 = list;
    }

    public final OooOOO BsUTWEAMAI(C1179OooOOOo oooOOOo, List list, long j) {
        int i;
        C8255OooO0o0.OooOOO0(oooOOOo, "$this$Layout");
        long Wja3o2vx62 = C1483HISPj7KHQ7.Wja3o2vx62(j, 0, 0, 0, Integer.MAX_VALUE, 3);
        Iterable<C1178OooOO0o> iterable = list;
        ArrayList arrayList = new ArrayList(C8181OooOO0o.o0ooOO0(iterable, 10));
        for (C1178OooOO0o cWbN6pumKk : iterable) {
            arrayList.add(cWbN6pumKk.cWbN6pumKk(Wja3o2vx62));
        }
        Iterator it2 = arrayList.iterator();
        int i2 = 0;
        while (it2.hasNext()) {
            i2 = Math.max(i2, ((C1186OooOoO) it2.next()).OooOoOO());
        }
        int size = arrayList.size();
        Integer[] numArr = new Integer[size];
        for (int i3 = 0; i3 < size; i3++) {
            numArr[i3] = 0;
        }
        int size2 = arrayList.size();
        int i4 = 0;
        for (int i5 = 0; i5 < size2; i5++) {
            C1186OooOoO oooOoO = (C1186OooOoO) arrayList.get(i5);
            if (i5 > 0) {
                int i6 = i5 - 1;
                i = ((C1186OooOoO) arrayList.get(i6)).OooO0oO() - ((C1186OooOoO) arrayList.get(i6)).OooO00o(HISPj7KHQ7.Wja3o2vx62());
            } else {
                i = 0;
            }
            int max = Math.max(0, (oooOOOo.OooOo00(((C1482DxDJysLV5r) this.HISPj7KHQ7.get(i5)).BsUTWEAMAI()) - oooOoO.OooO00o(HISPj7KHQ7.HISPj7KHQ7())) - i);
            numArr[i5] = Integer.valueOf(max + i4);
            i4 += oooOoO.OooO0oO() + max;
        }
        return oooOOOo.OooOooo(i2, i4, kotlin.collections.HISPj7KHQ7.BsUTWEAMAI(), new ListItemKt$BaselinesOffsetColumn$1$measure$2(arrayList, numArr));
    }
}
