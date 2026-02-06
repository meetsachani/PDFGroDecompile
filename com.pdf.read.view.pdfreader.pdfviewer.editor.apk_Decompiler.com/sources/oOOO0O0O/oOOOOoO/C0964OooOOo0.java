package oOOO0O0O.OooooOo;

import androidx.compose.ui.unit.LayoutDirection;
import oOOO0O0O.o000Ooo.C1491Wja3o2vx62;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.OooooOo.OooOOo0  reason: case insensitive filesystem */
public final class C0964OooOOo0 implements C0988Oooo0oo {
    private final int bottomVal = 0;
    private final int leftVal = 0;
    private final int rightVal = 0;
    private final int topVal = 0;

    public final int DxDJysLV5r(C1491Wja3o2vx62 wja3o2vx62) {
        C8255OooO0o0.OooOOO0(wja3o2vx62, "density");
        return this.topVal;
    }

    public final int HISPj7KHQ7(C1491Wja3o2vx62 wja3o2vx62, LayoutDirection layoutDirection) {
        C8255OooO0o0.OooOOO0(wja3o2vx62, "density");
        C8255OooO0o0.OooOOO0(layoutDirection, "layoutDirection");
        return this.rightVal;
    }

    public final int Wja3o2vx62(C1491Wja3o2vx62 wja3o2vx62, LayoutDirection layoutDirection) {
        C8255OooO0o0.OooOOO0(wja3o2vx62, "density");
        C8255OooO0o0.OooOOO0(layoutDirection, "layoutDirection");
        return this.leftVal;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0964OooOOo0)) {
            return false;
        }
        C0964OooOOo0 oooOOo0 = (C0964OooOOo0) obj;
        return this.leftVal == oooOOo0.leftVal && this.topVal == oooOOo0.topVal && this.rightVal == oooOOo0.rightVal && this.bottomVal == oooOOo0.bottomVal;
    }

    public final int eyd3OXAZgV(C1491Wja3o2vx62 wja3o2vx62) {
        C8255OooO0o0.OooOOO0(wja3o2vx62, "density");
        return this.bottomVal;
    }

    public final int hashCode() {
        return (((((this.leftVal * 31) + this.topVal) * 31) + this.rightVal) * 31) + this.bottomVal;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Insets(left=");
        sb.append(this.leftVal);
        sb.append(", top=");
        sb.append(this.topVal);
        sb.append(", right=");
        sb.append(this.rightVal);
        sb.append(", bottom=");
        return C2371HISPj7KHQ7.OooO0Oo(sb, this.bottomVal, ')');
    }
}
