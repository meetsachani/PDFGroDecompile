package oOOO0O0O.o0000o0O;

import java.util.ArrayList;
import java.util.List;

public abstract class BsUTWEAMAI {
    private static final DxDJysLV5r EmptyAnnotatedString = new DxDJysLV5r("", (List) null, 6);
    public static final /* synthetic */ int HISPj7KHQ7 = 0;

    public static final ArrayList HISPj7KHQ7(int i, int i2, List list) {
        if (i <= i2) {
            ArrayList arrayList = new ArrayList(list.size());
            int size = list.size();
            for (int i3 = 0; i3 < size; i3++) {
                Object obj = list.get(i3);
                eyd3OXAZgV eyd3oxazgv = (eyd3OXAZgV) obj;
                if (eyd3OXAZgV(i, i2, eyd3oxazgv.R7N8DF4OVS(), eyd3oxazgv.DxDJysLV5r())) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList(arrayList.size());
            int size2 = arrayList.size();
            for (int i4 = 0; i4 < size2; i4++) {
                eyd3OXAZgV eyd3oxazgv2 = (eyd3OXAZgV) arrayList.get(i4);
                arrayList2.add(new eyd3OXAZgV(eyd3oxazgv2.cWbN6pumKk(), Math.max(i, eyd3oxazgv2.R7N8DF4OVS()) - i, Math.min(i2, eyd3oxazgv2.DxDJysLV5r()) - i, eyd3oxazgv2.BsUTWEAMAI()));
            }
            return arrayList2;
        }
        throw new IllegalArgumentException(("start (" + i + ") should be less than or equal to end (" + i2 + ')').toString());
    }

    public static final DxDJysLV5r Wja3o2vx62() {
        return EmptyAnnotatedString;
    }

    public static final boolean eyd3OXAZgV(int i, int i2, int i3, int i4) {
        if (Math.max(i, i3) < Math.min(i2, i4)) {
            return true;
        }
        if (i <= i3 && i4 <= i2) {
            if (i2 != i4) {
                return true;
            }
            if ((i3 == i4) == (i == i2)) {
                return true;
            }
        }
        if (i3 <= i && i2 <= i4) {
            if (i4 != i2) {
                return true;
            }
            if ((i == i2) == (i3 == i4)) {
                return true;
            }
        }
        return false;
    }
}
