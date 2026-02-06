package androidx.compose.foundation.layout;

import androidx.compose.ui.layout.BsUTWEAMAI;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o0000OO.C1178OooOO0o;
import oOOO0O0O.o0000OO.C1179OooOOOo;
import oOOO0O0O.o0000OO.C1186OooOoO;
import oOOO0O0O.o0000OO.OooO00o;
import oOOO0O0O.o0000OO.OooOOO;
import oOOO0O0O.o0000Oo0.C1239Oooo;
import oOOO0O0O.o000Ooo.C1482DxDJysLV5r;
import oOOO0O0O.o000Ooo.C1483HISPj7KHQ7;
import oOOO0O0O.o0ooO00o.C6676OooO0o;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class HISPj7KHQ7 extends C1239Oooo implements BsUTWEAMAI {
    private final float after;
    private final oOOO0O0O.o0000OO.HISPj7KHQ7 alignmentLine;
    private final float before;

    public HISPj7KHQ7(OooO00o oooO00o, float f, float f2, Function1 function1) {
        super(function1);
        this.alignmentLine = oooO00o;
        this.before = f;
        this.after = f2;
        if ((f < 0.0f && !C1482DxDJysLV5r.eyd3OXAZgV(f, C1482DxDJysLV5r.Unspecified)) || (f2 < 0.0f && !C1482DxDJysLV5r.eyd3OXAZgV(f2, C1482DxDJysLV5r.Unspecified))) {
            throw new IllegalArgumentException("Padding from alignment line must be a non-negative number".toString());
        }
    }

    public final OooOOO HISPj7KHQ7(C1179OooOOOo oooOOOo, C1178OooOO0o oooOO0o, long j) {
        C1179OooOOOo oooOOOo2 = oooOOOo;
        C1178OooOO0o oooOO0o2 = oooOO0o;
        C8255OooO0o0.OooOOO0(oooOOOo2, "$this$measure");
        C8255OooO0o0.OooOOO0(oooOO0o2, "measurable");
        oOOO0O0O.o0000OO.HISPj7KHQ7 hISPj7KHQ7 = this.alignmentLine;
        float f = this.before;
        float f2 = this.after;
        boolean z = hISPj7KHQ7 instanceof OooO00o;
        C1186OooOoO cWbN6pumKk = oooOO0o2.cWbN6pumKk(z ? C1483HISPj7KHQ7.Wja3o2vx62(j, 0, 0, 0, 0, 11) : C1483HISPj7KHQ7.Wja3o2vx62(j, 0, 0, 0, 0, 14));
        int OooO00o = cWbN6pumKk.OooO00o(hISPj7KHQ7);
        if (OooO00o == Integer.MIN_VALUE) {
            OooO00o = 0;
        }
        int OooO0oO = z ? cWbN6pumKk.OooO0oO() : cWbN6pumKk.OooOoOO();
        int SJowARcXwM = (z ? C1483HISPj7KHQ7.SJowARcXwM(j) : C1483HISPj7KHQ7.OyIbF7L6XB(j)) - OooO0oO;
        int OoooO00 = C6676OooO0o.OoooO00((!C1482DxDJysLV5r.eyd3OXAZgV(f, C1482DxDJysLV5r.Unspecified) ? oooOOOo2.OooOo00(f) : 0) - OooO00o, 0, SJowARcXwM);
        int OoooO002 = C6676OooO0o.OoooO00(((!C1482DxDJysLV5r.eyd3OXAZgV(f2, C1482DxDJysLV5r.Unspecified) ? oooOOOo2.OooOo00(f2) : 0) - OooO0oO) + OooO00o, 0, SJowARcXwM - OoooO00);
        int OooOoOO = z ? cWbN6pumKk.OooOoOO() : Math.max(cWbN6pumKk.OooOoOO() + OoooO00 + OoooO002, C1483HISPj7KHQ7.OooO0O0(j));
        int max = z ? Math.max(cWbN6pumKk.OooO0oO() + OoooO00 + OoooO002, C1483HISPj7KHQ7.OooO00o(j)) : cWbN6pumKk.OooO0oO();
        return oooOOOo2.OooOooo(OooOoOO, max, kotlin.collections.HISPj7KHQ7.BsUTWEAMAI(), new AlignmentLineKt$alignmentLineOffsetMeasure$1(hISPj7KHQ7, f, OoooO00, OooOoOO, OoooO002, cWbN6pumKk, max));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        HISPj7KHQ7 hISPj7KHQ7 = obj instanceof HISPj7KHQ7 ? (HISPj7KHQ7) obj : null;
        if (hISPj7KHQ7 == null) {
            return false;
        }
        return C8255OooO0o0.OooO0o(this.alignmentLine, hISPj7KHQ7.alignmentLine) && C1482DxDJysLV5r.eyd3OXAZgV(this.before, hISPj7KHQ7.before) && C1482DxDJysLV5r.eyd3OXAZgV(this.after, hISPj7KHQ7.after);
    }

    public final int hashCode() {
        return Float.hashCode(this.after) + C0810OooO0o.HISPj7KHQ7(this.before, this.alignmentLine.hashCode() * 31, 31);
    }

    public final String toString() {
        return "AlignmentLineOffset(alignmentLine=" + this.alignmentLine + ", before=" + C1482DxDJysLV5r.DxDJysLV5r(this.before) + ", after=" + C1482DxDJysLV5r.DxDJysLV5r(this.after) + ')';
    }
}
