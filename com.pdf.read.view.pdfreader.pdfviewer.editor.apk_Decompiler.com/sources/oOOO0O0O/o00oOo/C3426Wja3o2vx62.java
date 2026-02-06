package oOOO0O0O.o00ooo;

import androidx.compose.material.internal.ExposedDropdownMenuPopupKt$SimpleStack$1$measure$1;
import androidx.compose.material.internal.ExposedDropdownMenuPopupKt$SimpleStack$1$measure$2;
import androidx.compose.material.internal.ExposedDropdownMenuPopupKt$SimpleStack$1$measure$3;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.HISPj7KHQ7;
import oOOO0O0O.o0000OO.C1178OooOO0o;
import oOOO0O0O.o0000OO.C1179OooOOOo;
import oOOO0O0O.o0000OO.C1186OooOoO;
import oOOO0O0O.o0000OO.OooOOO;
import oOOO0O0O.o0000OO.OooOOO0;
import oOOO0O0O.oO0oO0.OooOO0O;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o00ooo.Wja3o2vx62  reason: case insensitive filesystem */
public final class C3426Wja3o2vx62 implements OooOOO0 {
    public static final C3426Wja3o2vx62 HISPj7KHQ7 = new Object();

    public final OooOOO BsUTWEAMAI(C1179OooOOOo oooOOOo, List list, long j) {
        int i;
        C8255OooO0o0.OooOOO0(oooOOOo, "$this$Layout");
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return oooOOOo.OooOooo(0, 0, HISPj7KHQ7.BsUTWEAMAI(), ExposedDropdownMenuPopupKt$SimpleStack$1$measure$1.INSTANCE);
        }
        if (size != 1) {
            ArrayList arrayList = new ArrayList(list.size());
            int size2 = list.size();
            for (int i3 = 0; i3 < size2; i3++) {
                arrayList.add(((C1178OooOO0o) list.get(i3)).cWbN6pumKk(j));
            }
            int o00Oo0 = OooOO0O.o00Oo0(arrayList);
            if (o00Oo0 >= 0) {
                int i4 = 0;
                i = 0;
                while (true) {
                    C1186OooOoO oooOoO = (C1186OooOoO) arrayList.get(i2);
                    i4 = Math.max(i4, oooOoO.OooOoOO());
                    i = Math.max(i, oooOoO.OooO0oO());
                    if (i2 == o00Oo0) {
                        break;
                    }
                    i2++;
                }
                i2 = i4;
            } else {
                i = 0;
            }
            return oooOOOo.OooOooo(i2, i, HISPj7KHQ7.BsUTWEAMAI(), new ExposedDropdownMenuPopupKt$SimpleStack$1$measure$3(arrayList));
        }
        C1186OooOoO cWbN6pumKk = ((C1178OooOO0o) list.get(0)).cWbN6pumKk(j);
        return oooOOOo.OooOooo(cWbN6pumKk.OooOoOO(), cWbN6pumKk.OooO0oO(), HISPj7KHQ7.BsUTWEAMAI(), new ExposedDropdownMenuPopupKt$SimpleStack$1$measure$2(cWbN6pumKk));
    }
}
