package oOOO0O0O.OooooOo;

import kotlin.jvm.functions.Function1;
import oOOO0O0O.o0000OO.C1179OooOOOo;
import oOOO0O0O.o0000OO.C1185OooOo0o;
import oOOO0O0O.o0000Oo0.C1239Oooo;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.OooooOo.OooOo0O  reason: case insensitive filesystem */
public final class C0969OooOo0O extends C1239Oooo implements C1185OooOo0o {
    private final boolean fill;
    private final float weight = 1.0f;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C0969OooOo0O(boolean z, Function1 function1) {
        super(function1);
        C8255OooO0o0.OooOOO0(function1, "inspectorInfo");
        this.fill = z;
    }

    public final Object OooO0oO(C1179OooOOOo oooOOOo, Object obj) {
        C8255OooO0o0.OooOOO0(oooOOOo, "<this>");
        C0975OooOoo0 oooOoo0 = obj instanceof C0975OooOoo0 ? (C0975OooOoo0) obj : null;
        if (oooOoo0 == null) {
            oooOoo0 = new C0975OooOoo0();
        }
        oooOoo0.R7N8DF4OVS(this.weight);
        oooOoo0.BsUTWEAMAI(this.fill);
        return oooOoo0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        C0969OooOo0O oooOo0O = obj instanceof C0969OooOo0O ? (C0969OooOo0O) obj : null;
        if (oooOo0O == null) {
            return false;
        }
        return this.weight == oooOo0O.weight && this.fill == oooOo0O.fill;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.fill) + (Float.hashCode(this.weight) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LayoutWeightImpl(weight=");
        sb.append(this.weight);
        sb.append(", fill=");
        return C2371HISPj7KHQ7.OooO0oo(sb, this.fill, ')');
    }
}
