package oOOO0O0O.OooooOo;

import androidx.compose.ui.unit.LayoutDirection;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o000Ooo.C1482DxDJysLV5r;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.OooooOo.OooOoOO  reason: case insensitive filesystem */
public final class C0973OooOoOO implements C0971OooOoO {
    private final float bottom;
    private final float end;
    private final float start;
    private final float top;

    public C0973OooOoOO(float f, float f2, float f3, float f4) {
        this.start = f;
        this.top = f2;
        this.end = f3;
        this.bottom = f4;
    }

    public final float DxDJysLV5r() {
        return this.top;
    }

    public final float HISPj7KHQ7() {
        return this.bottom;
    }

    public final float Wja3o2vx62(LayoutDirection layoutDirection) {
        C8255OooO0o0.OooOOO0(layoutDirection, "layoutDirection");
        return layoutDirection == LayoutDirection.Ltr ? this.start : this.end;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C0973OooOoOO)) {
            return false;
        }
        C0973OooOoOO oooOoOO = (C0973OooOoOO) obj;
        return C1482DxDJysLV5r.eyd3OXAZgV(this.start, oooOoOO.start) && C1482DxDJysLV5r.eyd3OXAZgV(this.top, oooOoOO.top) && C1482DxDJysLV5r.eyd3OXAZgV(this.end, oooOoOO.end) && C1482DxDJysLV5r.eyd3OXAZgV(this.bottom, oooOoOO.bottom);
    }

    public final float eyd3OXAZgV(LayoutDirection layoutDirection) {
        C8255OooO0o0.OooOOO0(layoutDirection, "layoutDirection");
        return layoutDirection == LayoutDirection.Ltr ? this.end : this.start;
    }

    public final int hashCode() {
        return Float.hashCode(this.bottom) + C0810OooO0o.HISPj7KHQ7(this.end, C0810OooO0o.HISPj7KHQ7(this.top, Float.hashCode(this.start) * 31, 31), 31);
    }

    public final String toString() {
        return "PaddingValues(start=" + C1482DxDJysLV5r.DxDJysLV5r(this.start) + ", top=" + C1482DxDJysLV5r.DxDJysLV5r(this.top) + ", end=" + C1482DxDJysLV5r.DxDJysLV5r(this.end) + ", bottom=" + C1482DxDJysLV5r.DxDJysLV5r(this.bottom) + ')';
    }
}
