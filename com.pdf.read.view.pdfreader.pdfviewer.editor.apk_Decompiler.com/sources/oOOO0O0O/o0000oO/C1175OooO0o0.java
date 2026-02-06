package oOOO0O0O.o0000OO;

import kotlin.jvm.functions.Function1;
import oOOO0O0O.o0000Oo0.C1239Oooo;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o0000OO.OooO0o0  reason: case insensitive filesystem */
public final class C1175OooO0o0 extends C1239Oooo implements C1185OooOo0o {
    private final Object layoutId;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C1175OooO0o0(String str, Function1 function1) {
        super(function1);
        C8255OooO0o0.OooOOO0(function1, "inspectorInfo");
        this.layoutId = str;
    }

    public final Object OooO0oO(C1179OooOOOo oooOOOo, Object obj) {
        C8255OooO0o0.OooOOO0(oooOOOo, "<this>");
        return this;
    }

    public final Object R7N8DF4OVS() {
        return this.layoutId;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        C1175OooO0o0 oooO0o0 = obj instanceof C1175OooO0o0 ? (C1175OooO0o0) obj : null;
        if (oooO0o0 == null) {
            return false;
        }
        return C8255OooO0o0.OooO0o(this.layoutId, oooO0o0.layoutId);
    }

    public final int hashCode() {
        return this.layoutId.hashCode();
    }

    public final String toString() {
        return "LayoutId(id=" + this.layoutId + ')';
    }
}
