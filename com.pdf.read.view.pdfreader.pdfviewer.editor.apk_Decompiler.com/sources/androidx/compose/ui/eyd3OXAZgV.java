package androidx.compose.ui;

import androidx.compose.ui.layout.BsUTWEAMAI;
import kotlin.collections.HISPj7KHQ7;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.o0000OO.C1178OooOO0o;
import oOOO0O0O.o0000OO.C1179OooOOOo;
import oOOO0O0O.o0000OO.C1186OooOoO;
import oOOO0O0O.o0000OO.OooOOO;
import oOOO0O0O.o0000Oo0.C1239Oooo;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class eyd3OXAZgV extends C1239Oooo implements BsUTWEAMAI {
    /* access modifiers changed from: private */
    public final float zIndex;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public eyd3OXAZgV(float f, Function1 function1) {
        super(function1);
        C8255OooO0o0.OooOOO0(function1, "inspectorInfo");
        this.zIndex = f;
    }

    public final OooOOO HISPj7KHQ7(C1179OooOOOo oooOOOo, C1178OooOO0o oooOO0o, long j) {
        C8255OooO0o0.OooOOO0(oooOOOo, "$this$measure");
        C8255OooO0o0.OooOOO0(oooOO0o, "measurable");
        C1186OooOoO cWbN6pumKk = oooOO0o.cWbN6pumKk(j);
        return oooOOOo.OooOooo(cWbN6pumKk.OooOoOO(), cWbN6pumKk.OooO0oO(), HISPj7KHQ7.BsUTWEAMAI(), new ZIndexModifier$measure$1(cWbN6pumKk, this));
    }

    public final boolean equals(Object obj) {
        eyd3OXAZgV eyd3oxazgv = obj instanceof eyd3OXAZgV ? (eyd3OXAZgV) obj : null;
        return eyd3oxazgv != null && this.zIndex == eyd3oxazgv.zIndex;
    }

    public final int hashCode() {
        return Float.hashCode(this.zIndex);
    }

    public final String toString() {
        return C2371HISPj7KHQ7.OooO0OO(new StringBuilder("ZIndexModifier(zIndex="), this.zIndex, ')');
    }
}
