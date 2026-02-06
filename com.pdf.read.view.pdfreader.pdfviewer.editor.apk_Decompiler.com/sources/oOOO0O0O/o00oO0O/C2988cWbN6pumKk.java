package oOOO0O0O.o00oO0O;

import java.util.List;
import oOOO0O0O.o00oO0o.C2996DxDJysLV5r;
import oOOO0O0O.o00oO0o.C3003OooO0o;
import oOOO0O0O.o00oO0o.C3066o00o0O;
import oOOO0O0O.o0O0O00.eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOOoOoOO.C9591OooOO0o;

/* renamed from: oOOO0O0O.o00oO0O.cWbN6pumKk  reason: case insensitive filesystem */
public final class C2988cWbN6pumKk extends C2982OooOo0o {
    public static final C2988cWbN6pumKk HISPj7KHQ7 = new C2982OooOo0o(0, 2, 1);

    public final void HISPj7KHQ7(OooOo oooOo, C2996DxDJysLV5r dxDJysLV5r, C3066o00o0O o00o0o, C3003OooO0o oooO0o) {
        int HISPj7KHQ72 = ((eyd3OXAZgV) oooOo.Wja3o2vx62(0)).HISPj7KHQ7();
        List list = (List) oooOo.Wja3o2vx62(1);
        int size = list.size();
        for (int i = 0; i < size; i++) {
            Object obj = list.get(i);
            C8255OooO0o0.OooOO0O(dxDJysLV5r, "null cannot be cast to non-null type androidx.compose.runtime.Applier<kotlin.Any?>");
            int i2 = HISPj7KHQ72 + i;
            dxDJysLV5r.R7N8DF4OVS(i2, obj);
            dxDJysLV5r.DxDJysLV5r(i2, obj);
        }
    }

    public final String R7N8DF4OVS(int i) {
        return C9591OooOO0o.OooO(i, 0) ? "effectiveNodeIndex" : C9591OooOO0o.OooO(i, 1) ? "nodes" : super.R7N8DF4OVS(i);
    }
}
