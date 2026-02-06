package oOOO0O0O.o0000OO;

import androidx.compose.ui.layout.IntrinsicMinMax;
import androidx.compose.ui.layout.IntrinsicWidthHeight;
import java.util.ArrayList;
import java.util.List;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7;

public interface OooOOO0 {
    OooOOO BsUTWEAMAI(C1179OooOOOo oooOOOo, List list, long j);

    int DxDJysLV5r(C1179OooOOOo oooOOOo, List list, int i) {
        C8255OooO0o0.OooOOO0(oooOOOo, "<this>");
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            arrayList.add(new cWbN6pumKk((OooO0O0) list.get(i2), IntrinsicMinMax.Max, IntrinsicWidthHeight.Width));
        }
        return BsUTWEAMAI(new OooO0OO(oooOOOo, oooOOOo.getLayoutDirection()), arrayList, C8275HISPj7KHQ7.Wja3o2vx62(0, i, 7)).getWidth();
    }

    int HISPj7KHQ7(C1179OooOOOo oooOOOo, List list, int i) {
        C8255OooO0o0.OooOOO0(oooOOOo, "<this>");
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            arrayList.add(new cWbN6pumKk((OooO0O0) list.get(i2), IntrinsicMinMax.Min, IntrinsicWidthHeight.Width));
        }
        return BsUTWEAMAI(new OooO0OO(oooOOOo, oooOOOo.getLayoutDirection()), arrayList, C8275HISPj7KHQ7.Wja3o2vx62(0, i, 7)).getWidth();
    }

    int Wja3o2vx62(C1179OooOOOo oooOOOo, List list, int i) {
        C8255OooO0o0.OooOOO0(oooOOOo, "<this>");
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            arrayList.add(new cWbN6pumKk((OooO0O0) list.get(i2), IntrinsicMinMax.Min, IntrinsicWidthHeight.Height));
        }
        return BsUTWEAMAI(new OooO0OO(oooOOOo, oooOOOo.getLayoutDirection()), arrayList, C8275HISPj7KHQ7.Wja3o2vx62(i, 0, 13)).getHeight();
    }

    int eyd3OXAZgV(C1179OooOOOo oooOOOo, List list, int i) {
        C8255OooO0o0.OooOOO0(oooOOOo, "<this>");
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            arrayList.add(new cWbN6pumKk((OooO0O0) list.get(i2), IntrinsicMinMax.Max, IntrinsicWidthHeight.Height));
        }
        return BsUTWEAMAI(new OooO0OO(oooOOOo, oooOOOo.getLayoutDirection()), arrayList, C8275HISPj7KHQ7.Wja3o2vx62(i, 0, 13)).getHeight();
    }
}
