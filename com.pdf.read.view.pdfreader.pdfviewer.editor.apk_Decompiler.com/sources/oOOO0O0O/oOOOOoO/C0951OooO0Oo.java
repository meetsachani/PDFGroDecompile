package oOOO0O0O.OooooOo;

import kotlin.jvm.functions.Function1;
import oOOO0O0O.o000000o.DxDJysLV5r;
import oOOO0O0O.o0000OO.C1179OooOOOo;
import oOOO0O0O.o0000OO.C1185OooOo0o;
import oOOO0O0O.o0000Oo0.C1239Oooo;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.OooooOo.OooO0Oo  reason: case insensitive filesystem */
public final class C0951OooO0Oo extends C1239Oooo implements C1185OooOo0o {
    private DxDJysLV5r alignment;
    private boolean matchParentSize;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C0951OooO0Oo(DxDJysLV5r dxDJysLV5r, boolean z, Function1 function1) {
        super(function1);
        C8255OooO0o0.OooOOO0(dxDJysLV5r, "alignment");
        C8255OooO0o0.OooOOO0(function1, "inspectorInfo");
        this.alignment = dxDJysLV5r;
        this.matchParentSize = z;
    }

    public final Object OooO0oO(C1179OooOOOo oooOOOo, Object obj) {
        C8255OooO0o0.OooOOO0(oooOOOo, "<this>");
        return this;
    }

    public final DxDJysLV5r R7N8DF4OVS() {
        return this.alignment;
    }

    public final boolean SJowARcXwM() {
        return this.matchParentSize;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        C0951OooO0Oo oooO0Oo = obj instanceof C0951OooO0Oo ? (C0951OooO0Oo) obj : null;
        if (oooO0Oo == null) {
            return false;
        }
        return C8255OooO0o0.OooO0o(this.alignment, oooO0Oo.alignment) && this.matchParentSize == oooO0Oo.matchParentSize;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.matchParentSize) + (this.alignment.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BoxChildData(alignment=");
        sb.append(this.alignment);
        sb.append(", matchParentSize=");
        return C2371HISPj7KHQ7.OooO0oo(sb, this.matchParentSize, ')');
    }
}
