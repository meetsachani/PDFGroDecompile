package androidx.compose.foundation.layout;

import androidx.compose.ui.layout.BsUTWEAMAI;
import kotlin.collections.HISPj7KHQ7;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.o0000OO.C1178OooOO0o;
import oOOO0O0O.o0000OO.C1179OooOOOo;
import oOOO0O0O.o0000OO.C1186OooOoO;
import oOOO0O0O.o0000OO.OooOOO;
import oOOO0O0O.o0000Oo0.C1239Oooo;
import oOOO0O0O.o000Ooo.C1491Wja3o2vx62;
import oOOO0O0O.o000Ooo.C1492cWbN6pumKk;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: androidx.compose.foundation.layout.OooO0Oo  reason: case insensitive filesystem */
public final class C0294OooO0Oo extends C1239Oooo implements BsUTWEAMAI {
    private final Function1<C1491Wja3o2vx62, C1492cWbN6pumKk> offset;
    private final boolean rtlAware = true;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C0294OooO0Oo(Function1 function1, Function1 function12) {
        super(function12);
        C8255OooO0o0.OooOOO0(function1, "offset");
        C8255OooO0o0.OooOOO0(function12, "inspectorInfo");
        this.offset = function1;
    }

    public final OooOOO HISPj7KHQ7(C1179OooOOOo oooOOOo, C1178OooOO0o oooOO0o, long j) {
        C8255OooO0o0.OooOOO0(oooOOOo, "$this$measure");
        C8255OooO0o0.OooOOO0(oooOO0o, "measurable");
        C1186OooOoO cWbN6pumKk = oooOO0o.cWbN6pumKk(j);
        return oooOOOo.OooOooo(cWbN6pumKk.OooOoOO(), cWbN6pumKk.OooO0oO(), HISPj7KHQ7.BsUTWEAMAI(), new OffsetPxModifier$measure$1(this, oooOOOo, cWbN6pumKk));
    }

    public final Function1 R7N8DF4OVS() {
        return this.offset;
    }

    public final boolean SJowARcXwM() {
        return this.rtlAware;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        C0294OooO0Oo oooO0Oo = obj instanceof C0294OooO0Oo ? (C0294OooO0Oo) obj : null;
        if (oooO0Oo == null) {
            return false;
        }
        return C8255OooO0o0.OooO0o(this.offset, oooO0Oo.offset) && this.rtlAware == oooO0Oo.rtlAware;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.rtlAware) + (this.offset.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("OffsetPxModifier(offset=");
        sb.append(this.offset);
        sb.append(", rtlAware=");
        return C2371HISPj7KHQ7.OooO0oo(sb, this.rtlAware, ')');
    }
}
