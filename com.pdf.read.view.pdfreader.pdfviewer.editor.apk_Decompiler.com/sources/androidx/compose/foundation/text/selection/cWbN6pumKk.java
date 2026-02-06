package androidx.compose.foundation.text.selection;

import java.util.ArrayList;
import java.util.List;
import kotlin.collections.HISPj7KHQ7;
import oOOO0O0O.o0000OO.C1178OooOO0o;
import oOOO0O0O.o0000OO.C1179OooOOOo;
import oOOO0O0O.o0000OO.C1186OooOoO;
import oOOO0O0O.o0000OO.OooOOO;
import oOOO0O0O.o0000OO.OooOOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class cWbN6pumKk implements OooOOO0 {
    public static final cWbN6pumKk HISPj7KHQ7 = new Object();

    public final OooOOO BsUTWEAMAI(C1179OooOOOo oooOOOo, List list, long j) {
        C8255OooO0o0.OooOOO0(oooOOOo, "$this$Layout");
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        Integer num = 0;
        for (int i = 0; i < size; i++) {
            arrayList.add(((C1178OooOO0o) list.get(i)).cWbN6pumKk(j));
        }
        int size2 = arrayList.size();
        Integer num2 = num;
        for (int i2 = 0; i2 < size2; i2++) {
            num2 = Integer.valueOf(Math.max(num2.intValue(), ((C1186OooOoO) arrayList.get(i2)).OooOoOO()));
        }
        int intValue = num2.intValue();
        int size3 = arrayList.size();
        for (int i3 = 0; i3 < size3; i3++) {
            num = Integer.valueOf(Math.max(num.intValue(), ((C1186OooOoO) arrayList.get(i3)).OooO0oO()));
        }
        return oooOOOo.OooOooo(intValue, num.intValue(), HISPj7KHQ7.BsUTWEAMAI(), new SimpleLayoutKt$SimpleLayout$1$measure$1(arrayList));
    }
}
