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
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7;

/* renamed from: androidx.compose.foundation.layout.OooO0o0  reason: case insensitive filesystem */
public final class C0295OooO0o0 extends C1239Oooo implements BsUTWEAMAI {
    private final float bottom;
    private final float end;
    private final boolean rtlAware = true;
    private final float start;
    private final float top;

    public C0295OooO0o0(float f, float f2, float f3, float f4, Function1 function1) {
        super(function1);
        this.start = f;
        this.top = f2;
        this.end = f3;
        this.bottom = f4;
        if ((f < 0.0f && !C1482DxDJysLV5r.eyd3OXAZgV(f, C1482DxDJysLV5r.Unspecified)) || ((f2 < 0.0f && !C1482DxDJysLV5r.eyd3OXAZgV(f2, C1482DxDJysLV5r.Unspecified)) || ((f3 < 0.0f && !C1482DxDJysLV5r.eyd3OXAZgV(f3, C1482DxDJysLV5r.Unspecified)) || (f4 < 0.0f && !C1482DxDJysLV5r.eyd3OXAZgV(f4, C1482DxDJysLV5r.Unspecified))))) {
            throw new IllegalArgumentException("Padding must be non-negative".toString());
        }
    }

    public final OooOOO HISPj7KHQ7(C1179OooOOOo oooOOOo, C1178OooOO0o oooOO0o, long j) {
        C8255OooO0o0.OooOOO0(oooOOOo, "$this$measure");
        C8255OooO0o0.OooOOO0(oooOO0o, "measurable");
        int OooOo00 = oooOOOo.OooOo00(this.end) + oooOOOo.OooOo00(this.start);
        int OooOo002 = oooOOOo.OooOo00(this.bottom) + oooOOOo.OooOo00(this.top);
        C1186OooOoO cWbN6pumKk = oooOO0o.cWbN6pumKk(C8275HISPj7KHQ7.Oooo(-OooOo00, -OooOo002, j));
        return oooOOOo.OooOooo(C8275HISPj7KHQ7.OooOOo(cWbN6pumKk.OooOoOO() + OooOo00, j), C8275HISPj7KHQ7.OooOOo0(cWbN6pumKk.OooO0oO() + OooOo002, j), HISPj7KHQ7.BsUTWEAMAI(), new PaddingModifier$measure$1(this, cWbN6pumKk, oooOOOo));
    }

    public final float OooO0O0() {
        return this.top;
    }

    public final boolean R7N8DF4OVS() {
        return this.rtlAware;
    }

    public final float SJowARcXwM() {
        return this.start;
    }

    public final boolean equals(Object obj) {
        C0295OooO0o0 oooO0o0 = obj instanceof C0295OooO0o0 ? (C0295OooO0o0) obj : null;
        return oooO0o0 != null && C1482DxDJysLV5r.eyd3OXAZgV(this.start, oooO0o0.start) && C1482DxDJysLV5r.eyd3OXAZgV(this.top, oooO0o0.top) && C1482DxDJysLV5r.eyd3OXAZgV(this.end, oooO0o0.end) && C1482DxDJysLV5r.eyd3OXAZgV(this.bottom, oooO0o0.bottom) && this.rtlAware == oooO0o0.rtlAware;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.rtlAware) + C0810OooO0o.HISPj7KHQ7(this.bottom, C0810OooO0o.HISPj7KHQ7(this.end, C0810OooO0o.HISPj7KHQ7(this.top, Float.hashCode(this.start) * 31, 31), 31), 31);
    }
}
