package androidx.compose.material;

import androidx.compose.ui.layout.BsUTWEAMAI;
import kotlin.collections.HISPj7KHQ7;
import oOOO0O0O.o0000OO.C1178OooOO0o;
import oOOO0O0O.o0000OO.C1179OooOOOo;
import oOOO0O0O.o0000OO.C1186OooOoO;
import oOOO0O0O.o0000OO.OooOOO;
import oOOO0O0O.o000Ooo.C1489R7N8DF4OVS;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class OooOo implements BsUTWEAMAI {
    private final long size;

    public OooOo(long j) {
        this.size = j;
    }

    public final OooOOO HISPj7KHQ7(C1179OooOOOo oooOOOo, C1178OooOO0o oooOO0o, long j) {
        C8255OooO0o0.OooOOO0(oooOOOo, "$this$measure");
        C8255OooO0o0.OooOOO0(oooOO0o, "measurable");
        C1186OooOoO cWbN6pumKk = oooOO0o.cWbN6pumKk(j);
        int max = Math.max(cWbN6pumKk.OooOoOO(), oooOOOo.OooOo00(C1489R7N8DF4OVS.DxDJysLV5r(this.size)));
        int max2 = Math.max(cWbN6pumKk.OooO0oO(), oooOOOo.OooOo00(C1489R7N8DF4OVS.eyd3OXAZgV(this.size)));
        return oooOOOo.OooOooo(max, max2, HISPj7KHQ7.BsUTWEAMAI(), new MinimumTouchTargetModifier$measure$1(max, cWbN6pumKk, max2));
    }

    public final boolean equals(Object obj) {
        OooOo oooOo = obj instanceof OooOo ? (OooOo) obj : null;
        if (oooOo == null) {
            return false;
        }
        long j = this.size;
        long j2 = oooOo.size;
        int i = C1489R7N8DF4OVS.HISPj7KHQ7;
        return j == j2;
    }

    public final int hashCode() {
        long j = this.size;
        int i = C1489R7N8DF4OVS.HISPj7KHQ7;
        return Long.hashCode(j);
    }
}
