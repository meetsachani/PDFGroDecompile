package androidx.compose.foundation.layout;

import androidx.compose.ui.layout.BsUTWEAMAI;
import kotlin.collections.HISPj7KHQ7;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.o0000OO.C1178OooOO0o;
import oOOO0O0O.o0000OO.C1179OooOOOo;
import oOOO0O0O.o0000OO.C1186OooOoO;
import oOOO0O0O.o0000OO.OooO0O0;
import oOOO0O0O.o0000OO.OooOOO;
import oOOO0O0O.o0000Oo0.C1239Oooo;
import oOOO0O0O.o000Ooo.C1482DxDJysLV5r;
import oOOO0O0O.o000Ooo.C1483HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7;

public final class OooOO0O extends C1239Oooo implements BsUTWEAMAI {
    private final float minHeight;
    private final float minWidth;

    public OooOO0O(float f, float f2, Function1 function1) {
        super(function1);
        this.minWidth = f;
        this.minHeight = f2;
    }

    public final int BsUTWEAMAI(C1179OooOOOo oooOOOo, OooO0O0 oooO0O0, int i) {
        C8255OooO0o0.OooOOO0(oooOOOo, "<this>");
        C8255OooO0o0.OooOOO0(oooO0O0, "measurable");
        int DxDJysLV5r = oooO0O0.DxDJysLV5r(i);
        int OooOo00 = !C1482DxDJysLV5r.eyd3OXAZgV(this.minWidth, C1482DxDJysLV5r.Unspecified) ? oooOOOo.OooOo00(this.minWidth) : 0;
        return DxDJysLV5r < OooOo00 ? OooOo00 : DxDJysLV5r;
    }

    public final OooOOO HISPj7KHQ7(C1179OooOOOo oooOOOo, C1178OooOO0o oooOO0o, long j) {
        int i;
        C8255OooO0o0.OooOOO0(oooOOOo, "$this$measure");
        C8255OooO0o0.OooOOO0(oooOO0o, "measurable");
        int i2 = 0;
        if (C1482DxDJysLV5r.eyd3OXAZgV(this.minWidth, C1482DxDJysLV5r.Unspecified) || C1483HISPj7KHQ7.OooO0O0(j) != 0) {
            i = C1483HISPj7KHQ7.OooO0O0(j);
        } else {
            i = oooOOOo.OooOo00(this.minWidth);
            int OyIbF7L6XB = C1483HISPj7KHQ7.OyIbF7L6XB(j);
            if (i > OyIbF7L6XB) {
                i = OyIbF7L6XB;
            }
            if (i < 0) {
                i = 0;
            }
        }
        int OyIbF7L6XB2 = C1483HISPj7KHQ7.OyIbF7L6XB(j);
        if (C1482DxDJysLV5r.eyd3OXAZgV(this.minHeight, C1482DxDJysLV5r.Unspecified) || C1483HISPj7KHQ7.OooO00o(j) != 0) {
            i2 = C1483HISPj7KHQ7.OooO00o(j);
        } else {
            int OooOo00 = oooOOOo.OooOo00(this.minHeight);
            int SJowARcXwM = C1483HISPj7KHQ7.SJowARcXwM(j);
            if (OooOo00 > SJowARcXwM) {
                OooOo00 = SJowARcXwM;
            }
            if (OooOo00 >= 0) {
                i2 = OooOo00;
            }
        }
        C1186OooOoO cWbN6pumKk = oooOO0o.cWbN6pumKk(C8275HISPj7KHQ7.HISPj7KHQ7(i, OyIbF7L6XB2, i2, C1483HISPj7KHQ7.SJowARcXwM(j)));
        return oooOOOo.OooOooo(cWbN6pumKk.OooOoOO(), cWbN6pumKk.OooO0oO(), HISPj7KHQ7.BsUTWEAMAI(), new UnspecifiedConstraintsModifier$measure$1(cWbN6pumKk));
    }

    public final int OyIbF7L6XB(C1179OooOOOo oooOOOo, OooO0O0 oooO0O0, int i) {
        C8255OooO0o0.OooOOO0(oooOOOo, "<this>");
        C8255OooO0o0.OooOOO0(oooO0O0, "measurable");
        int BsUTWEAMAI = oooO0O0.BsUTWEAMAI(i);
        int OooOo00 = !C1482DxDJysLV5r.eyd3OXAZgV(this.minWidth, C1482DxDJysLV5r.Unspecified) ? oooOOOo.OooOo00(this.minWidth) : 0;
        return BsUTWEAMAI < OooOo00 ? OooOo00 : BsUTWEAMAI;
    }

    public final int cWbN6pumKk(C1179OooOOOo oooOOOo, OooO0O0 oooO0O0, int i) {
        C8255OooO0o0.OooOOO0(oooOOOo, "<this>");
        C8255OooO0o0.OooOOO0(oooO0O0, "measurable");
        int eyd3OXAZgV = oooO0O0.eyd3OXAZgV(i);
        int OooOo00 = !C1482DxDJysLV5r.eyd3OXAZgV(this.minHeight, C1482DxDJysLV5r.Unspecified) ? oooOOOo.OooOo00(this.minHeight) : 0;
        return eyd3OXAZgV < OooOo00 ? OooOo00 : eyd3OXAZgV;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof OooOO0O)) {
            return false;
        }
        OooOO0O oooOO0O = (OooOO0O) obj;
        return C1482DxDJysLV5r.eyd3OXAZgV(this.minWidth, oooOO0O.minWidth) && C1482DxDJysLV5r.eyd3OXAZgV(this.minHeight, oooOO0O.minHeight);
    }

    public final int eyd3OXAZgV(C1179OooOOOo oooOOOo, OooO0O0 oooO0O0, int i) {
        C8255OooO0o0.OooOOO0(oooOOOo, "<this>");
        C8255OooO0o0.OooOOO0(oooO0O0, "measurable");
        int HISPj7KHQ7 = oooO0O0.HISPj7KHQ7(i);
        int OooOo00 = !C1482DxDJysLV5r.eyd3OXAZgV(this.minHeight, C1482DxDJysLV5r.Unspecified) ? oooOOOo.OooOo00(this.minHeight) : 0;
        return HISPj7KHQ7 < OooOo00 ? OooOo00 : HISPj7KHQ7;
    }

    public final int hashCode() {
        return Float.hashCode(this.minHeight) + (Float.hashCode(this.minWidth) * 31);
    }
}
