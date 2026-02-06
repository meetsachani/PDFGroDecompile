package androidx.compose.foundation.layout;

import androidx.compose.ui.layout.BsUTWEAMAI;
import kotlin.collections.HISPj7KHQ7;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o0000OO.C1178OooOO0o;
import oOOO0O0O.o0000OO.C1179OooOOOo;
import oOOO0O0O.o0000OO.C1186OooOoO;
import oOOO0O0O.o0000OO.OooOOO;
import oOOO0O0O.o0000Oo0.C1239Oooo;
import oOOO0O0O.o000Ooo.C1482DxDJysLV5r;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class OooO0OO extends C1239Oooo implements BsUTWEAMAI {
    private final boolean rtlAware = true;
    private final float x;
    private final float y;

    public OooO0OO(float f, float f2, Function1 function1) {
        super(function1);
        this.x = f;
        this.y = f2;
    }

    public final OooOOO HISPj7KHQ7(C1179OooOOOo oooOOOo, C1178OooOO0o oooOO0o, long j) {
        C8255OooO0o0.OooOOO0(oooOOOo, "$this$measure");
        C8255OooO0o0.OooOOO0(oooOO0o, "measurable");
        C1186OooOoO cWbN6pumKk = oooOO0o.cWbN6pumKk(j);
        return oooOOOo.OooOooo(cWbN6pumKk.OooOoOO(), cWbN6pumKk.OooO0oO(), HISPj7KHQ7.BsUTWEAMAI(), new OffsetModifier$measure$1(this, cWbN6pumKk, oooOOOo));
    }

    public final float OooO0O0() {
        return this.y;
    }

    public final boolean R7N8DF4OVS() {
        return this.rtlAware;
    }

    public final float SJowARcXwM() {
        return this.x;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        OooO0OO oooO0OO = obj instanceof OooO0OO ? (OooO0OO) obj : null;
        if (oooO0OO == null) {
            return false;
        }
        return C1482DxDJysLV5r.eyd3OXAZgV(this.x, oooO0OO.x) && C1482DxDJysLV5r.eyd3OXAZgV(this.y, oooO0OO.y) && this.rtlAware == oooO0OO.rtlAware;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.rtlAware) + C0810OooO0o.HISPj7KHQ7(this.y, Float.hashCode(this.x) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("OffsetModifier(x=");
        sb.append(C1482DxDJysLV5r.DxDJysLV5r(this.x));
        sb.append(", y=");
        sb.append(C1482DxDJysLV5r.DxDJysLV5r(this.y));
        sb.append(", rtlAware=");
        return C2371HISPj7KHQ7.OooO0oo(sb, this.rtlAware, ')');
    }
}
