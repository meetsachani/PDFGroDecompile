package oOOO0O0O.OooooOo;

import kotlin.jvm.functions.Function1;
import oOOO0O0O.o000000o.eyd3OXAZgV;
import oOOO0O0O.o0000OO.C1179OooOOOo;
import oOOO0O0O.o0000OO.C1185OooOo0o;
import oOOO0O0O.o0000Oo0.C1239Oooo;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.OooooOo.Oooo0oO  reason: case insensitive filesystem */
public final class C0987Oooo0oO extends C1239Oooo implements C1185OooOo0o {
    private final eyd3OXAZgV vertical;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C0987Oooo0oO(eyd3OXAZgV eyd3oxazgv, Function1 function1) {
        super(function1);
        C8255OooO0o0.OooOOO0(eyd3oxazgv, "vertical");
        C8255OooO0o0.OooOOO0(function1, "inspectorInfo");
        this.vertical = eyd3oxazgv;
    }

    public final Object OooO0oO(C1179OooOOOo oooOOOo, Object obj) {
        C8255OooO0o0.OooOOO0(oooOOOo, "<this>");
        C0975OooOoo0 oooOoo0 = obj instanceof C0975OooOoo0 ? (C0975OooOoo0) obj : null;
        if (oooOoo0 == null) {
            oooOoo0 = new C0975OooOoo0();
        }
        int i = C0959OooOOO.HISPj7KHQ7;
        eyd3OXAZgV eyd3oxazgv = this.vertical;
        C8255OooO0o0.OooOOO0(eyd3oxazgv, "vertical");
        oooOoo0.DxDJysLV5r(new C0960OooOOO0(eyd3oxazgv));
        return oooOoo0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        C0987Oooo0oO oooo0oO = obj instanceof C0987Oooo0oO ? (C0987Oooo0oO) obj : null;
        if (oooo0oO == null) {
            return false;
        }
        return C8255OooO0o0.OooO0o(this.vertical, oooo0oO.vertical);
    }

    public final int hashCode() {
        return this.vertical.hashCode();
    }

    public final String toString() {
        return "VerticalAlignModifier(vertical=" + this.vertical + ')';
    }
}
