package oOOO0O0O.OooooOo;

import androidx.compose.ui.unit.LayoutDirection;
import oOOO0O0O.o000Ooo.C1491Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.OooooOo.OooOOOo  reason: case insensitive filesystem */
public final class C0962OooOOOo implements C0988Oooo0oo {
    private final C0988Oooo0oo excluded;
    private final C0988Oooo0oo included;

    public C0962OooOOOo(C0988Oooo0oo oooo0oo, C0988Oooo0oo oooo0oo2) {
        C8255OooO0o0.OooOOO0(oooo0oo, "included");
        this.included = oooo0oo;
        this.excluded = oooo0oo2;
    }

    public final int DxDJysLV5r(C1491Wja3o2vx62 wja3o2vx62) {
        C8255OooO0o0.OooOOO0(wja3o2vx62, "density");
        int DxDJysLV5r = this.included.DxDJysLV5r(wja3o2vx62) - this.excluded.DxDJysLV5r(wja3o2vx62);
        if (DxDJysLV5r < 0) {
            return 0;
        }
        return DxDJysLV5r;
    }

    public final int HISPj7KHQ7(C1491Wja3o2vx62 wja3o2vx62, LayoutDirection layoutDirection) {
        C8255OooO0o0.OooOOO0(wja3o2vx62, "density");
        C8255OooO0o0.OooOOO0(layoutDirection, "layoutDirection");
        int HISPj7KHQ7 = this.included.HISPj7KHQ7(wja3o2vx62, layoutDirection) - this.excluded.HISPj7KHQ7(wja3o2vx62, layoutDirection);
        if (HISPj7KHQ7 < 0) {
            return 0;
        }
        return HISPj7KHQ7;
    }

    public final int Wja3o2vx62(C1491Wja3o2vx62 wja3o2vx62, LayoutDirection layoutDirection) {
        C8255OooO0o0.OooOOO0(wja3o2vx62, "density");
        C8255OooO0o0.OooOOO0(layoutDirection, "layoutDirection");
        int Wja3o2vx62 = this.included.Wja3o2vx62(wja3o2vx62, layoutDirection) - this.excluded.Wja3o2vx62(wja3o2vx62, layoutDirection);
        if (Wja3o2vx62 < 0) {
            return 0;
        }
        return Wja3o2vx62;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0962OooOOOo)) {
            return false;
        }
        C0962OooOOOo oooOOOo = (C0962OooOOOo) obj;
        return C8255OooO0o0.OooO0o(oooOOOo.included, this.included) && C8255OooO0o0.OooO0o(oooOOOo.excluded, this.excluded);
    }

    public final int eyd3OXAZgV(C1491Wja3o2vx62 wja3o2vx62) {
        C8255OooO0o0.OooOOO0(wja3o2vx62, "density");
        int eyd3OXAZgV = this.included.eyd3OXAZgV(wja3o2vx62) - this.excluded.eyd3OXAZgV(wja3o2vx62);
        if (eyd3OXAZgV < 0) {
            return 0;
        }
        return eyd3OXAZgV;
    }

    public final int hashCode() {
        return this.excluded.hashCode() + (this.included.hashCode() * 31);
    }

    public final String toString() {
        return "(" + this.included + " - " + this.excluded + ')';
    }
}
