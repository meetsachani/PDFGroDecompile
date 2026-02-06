package androidx.compose.foundation.layout;

import androidx.compose.ui.layout.BsUTWEAMAI;
import kotlin.collections.HISPj7KHQ7;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.OooooOo.C0971OooOoO;
import oOOO0O0O.OooooOo.C0973OooOoOO;
import oOOO0O0O.o0000OO.C1178OooOO0o;
import oOOO0O0O.o0000OO.C1179OooOOOo;
import oOOO0O0O.o0000OO.C1186OooOoO;
import oOOO0O0O.o0000OO.OooOOO;
import oOOO0O0O.o0000Oo0.C1239Oooo;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7;

public final class OooO0o extends C1239Oooo implements BsUTWEAMAI {
    private final C0971OooOoO paddingValues;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public OooO0o(C0971OooOoO oooOoO, Function1 function1) {
        super(function1);
        C8255OooO0o0.OooOOO0(oooOoO, "paddingValues");
        C8255OooO0o0.OooOOO0(function1, "inspectorInfo");
        this.paddingValues = oooOoO;
    }

    public final OooOOO HISPj7KHQ7(C1179OooOOOo oooOOOo, C1178OooOO0o oooOO0o, long j) {
        C8255OooO0o0.OooOOO0(oooOOOo, "$this$measure");
        C8255OooO0o0.OooOOO0(oooOO0o, "measurable");
        float f = (float) 0;
        if (Float.compare(((C0973OooOoOO) this.paddingValues).Wja3o2vx62(oooOOOo.getLayoutDirection()), f) >= 0 && Float.compare(((C0973OooOoOO) this.paddingValues).DxDJysLV5r(), f) >= 0) {
            if (Float.compare(((C0973OooOoOO) this.paddingValues).eyd3OXAZgV(oooOOOo.getLayoutDirection()), f) >= 0 && Float.compare(((C0973OooOoOO) this.paddingValues).HISPj7KHQ7(), f) >= 0) {
                int OooOo00 = oooOOOo.OooOo00(((C0973OooOoOO) this.paddingValues).eyd3OXAZgV(oooOOOo.getLayoutDirection())) + oooOOOo.OooOo00(((C0973OooOoOO) this.paddingValues).Wja3o2vx62(oooOOOo.getLayoutDirection()));
                int OooOo002 = oooOOOo.OooOo00(((C0973OooOoOO) this.paddingValues).HISPj7KHQ7()) + oooOOOo.OooOo00(((C0973OooOoOO) this.paddingValues).DxDJysLV5r());
                C1186OooOoO cWbN6pumKk = oooOO0o.cWbN6pumKk(C8275HISPj7KHQ7.Oooo(-OooOo00, -OooOo002, j));
                return oooOOOo.OooOooo(C8275HISPj7KHQ7.OooOOo(cWbN6pumKk.OooOoOO() + OooOo00, j), C8275HISPj7KHQ7.OooOOo0(cWbN6pumKk.OooO0oO() + OooOo002, j), HISPj7KHQ7.BsUTWEAMAI(), new PaddingValuesModifier$measure$2(cWbN6pumKk, oooOOOo, this));
            }
        }
        throw new IllegalArgumentException("Padding must be non-negative".toString());
    }

    public final C0971OooOoO R7N8DF4OVS() {
        return this.paddingValues;
    }

    public final boolean equals(Object obj) {
        OooO0o oooO0o = obj instanceof OooO0o ? (OooO0o) obj : null;
        if (oooO0o == null) {
            return false;
        }
        return C8255OooO0o0.OooO0o(this.paddingValues, oooO0o.paddingValues);
    }

    public final int hashCode() {
        return this.paddingValues.hashCode();
    }
}
