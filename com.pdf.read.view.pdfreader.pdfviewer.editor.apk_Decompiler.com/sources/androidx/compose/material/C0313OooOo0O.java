package androidx.compose.material;

import androidx.compose.ui.layout.HISPj7KHQ7;
import java.util.List;
import oOOO0O0O.o000000o.C1079HISPj7KHQ7;
import oOOO0O0O.o000000o.cWbN6pumKk;
import oOOO0O0O.o0000OO.C1178OooOO0o;
import oOOO0O0O.o0000OO.C1179OooOOOo;
import oOOO0O0O.o0000OO.C1186OooOoO;
import oOOO0O0O.o0000OO.OooOOO;
import oOOO0O0O.o0000OO.OooOOO0;
import oOOO0O0O.o000Ooo.C1483HISPj7KHQ7;
import oOOO0O0O.o000Ooo.C1488OyIbF7L6XB;
import oOOO0O0O.o000Ooo.C1492cWbN6pumKk;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOOoOoOO.C9591OooOO0o;

/* renamed from: androidx.compose.material.OooOo0O  reason: case insensitive filesystem */
public final class C0313OooOo0O implements OooOOO0 {
    public final /* synthetic */ float HISPj7KHQ7;

    public C0313OooOo0O(float f) {
        this.HISPj7KHQ7 = f;
    }

    public final OooOOO BsUTWEAMAI(C1179OooOOOo oooOOOo, List list, long j) {
        int i;
        int i2;
        C8255OooO0o0.OooOOO0(oooOOOo, "$this$Layout");
        C1186OooOoO cWbN6pumKk = ((C1178OooOO0o) list.get(0)).cWbN6pumKk(C1483HISPj7KHQ7.Wja3o2vx62(j, 0, 0, 0, 0, 11));
        int OooO00o = cWbN6pumKk.OooO00o(HISPj7KHQ7.HISPj7KHQ7());
        if (OooO00o != Integer.MIN_VALUE) {
            i2 = oooOOOo.OooOo00(this.HISPj7KHQ7) - OooO00o;
            i = Math.max(C1483HISPj7KHQ7.OooO00o(j), cWbN6pumKk.OooO0oO() + i2);
        } else {
            i = Math.max(C1483HISPj7KHQ7.OooO00o(j), cWbN6pumKk.OooO0oO());
            long HISPj7KHQ72 = ((cWbN6pumKk) C1079HISPj7KHQ7.BsUTWEAMAI()).HISPj7KHQ7(C1488OyIbF7L6XB.Zero, C9591OooOO0o.eyd3OXAZgV(0, i - cWbN6pumKk.OooO0oO()), oooOOOo.getLayoutDirection());
            int i3 = C1492cWbN6pumKk.HISPj7KHQ7;
            i2 = (int) (HISPj7KHQ72 & 4294967295L);
        }
        return oooOOOo.OooOooo(cWbN6pumKk.OooOoOO(), i, kotlin.collections.HISPj7KHQ7.BsUTWEAMAI(), new ListItemKt$OffsetToBaselineOrCenter$1$measure$1(cWbN6pumKk, i2));
    }
}
