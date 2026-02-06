package androidx.compose.material;

import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.collections.HISPj7KHQ7;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.o0000OO.C1178OooOO0o;
import oOOO0O0O.o0000OO.C1179OooOOOo;
import oOOO0O0O.o0000OO.C1186OooOoO;
import oOOO0O0O.o0000OO.OooOOO;
import oOOO0O0O.o0000OO.OooOOO0;
import oOOO0O0O.o000Ooo.C1483HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOOoOoOO.C9591OooOO0o;

/* renamed from: androidx.compose.material.OoooO0O  reason: case insensitive filesystem */
public final class C0334OoooO0O implements OooOOO0 {
    public final /* synthetic */ Function2 HISPj7KHQ7;
    public final /* synthetic */ Function2 Wja3o2vx62;

    public C0334OoooO0O(Function2 function2, Function2 function22) {
        this.HISPj7KHQ7 = function2;
        this.Wja3o2vx62 = function22;
    }

    public final OooOOO BsUTWEAMAI(C1179OooOOOo oooOOOo, List list, long j) {
        C1186OooOoO oooOoO;
        C1186OooOoO oooOoO2;
        C1179OooOOOo oooOOOo2 = oooOOOo;
        C8255OooO0o0.OooOOO0(oooOOOo2, "$this$Layout");
        if (this.HISPj7KHQ7 != null) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                C1178OooOO0o oooOO0o = (C1178OooOO0o) it2.next();
                if (C8255OooO0o0.OooO0o(C9591OooOO0o.OooOOo0(oooOO0o), "text")) {
                    oooOoO = oooOO0o.cWbN6pumKk(C1483HISPj7KHQ7.Wja3o2vx62(j, 0, 0, 0, 0, 11));
                }
            }
            throw new NoSuchElementException("Collection contains no element matching the predicate.");
        }
        oooOoO = null;
        if (this.Wja3o2vx62 != null) {
            Iterator it3 = list.iterator();
            while (it3.hasNext()) {
                C1178OooOO0o oooOO0o2 = (C1178OooOO0o) it3.next();
                if (C8255OooO0o0.OooO0o(C9591OooOO0o.OooOOo0(oooOO0o2), "icon")) {
                    oooOoO2 = oooOO0o2.cWbN6pumKk(j);
                } else {
                    long j2 = j;
                }
            }
            throw new NoSuchElementException("Collection contains no element matching the predicate.");
        }
        oooOoO2 = null;
        int i = 0;
        int OooOoOO = oooOoO != null ? oooOoO.OooOoOO() : 0;
        if (oooOoO2 != null) {
            i = oooOoO2.OooOoOO();
        }
        int max = Math.max(OooOoOO, i);
        int OooOo00 = oooOOOo2.OooOo00((oooOoO == null || oooOoO2 == null) ? C0331OoooO.SmallTabHeight : C0331OoooO.LargeTabHeight);
        return oooOOOo2.OooOooo(max, OooOo00, HISPj7KHQ7.BsUTWEAMAI(), new TabKt$TabBaselineLayout$2$measure$1(oooOoO, oooOoO2, oooOOOo, max, OooOo00, oooOoO != null ? Integer.valueOf(oooOoO.OooO00o(androidx.compose.ui.layout.HISPj7KHQ7.HISPj7KHQ7())) : null, oooOoO != null ? Integer.valueOf(oooOoO.OooO00o(androidx.compose.ui.layout.HISPj7KHQ7.Wja3o2vx62())) : null));
    }
}
