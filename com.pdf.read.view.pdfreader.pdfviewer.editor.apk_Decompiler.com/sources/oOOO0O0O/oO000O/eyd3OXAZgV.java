package oOOO0O0O.oo000o;

import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

public final class eyd3OXAZgV {
    private final float draggedAlpha;
    private final float focusedAlpha;
    private final float hoveredAlpha;
    private final float pressedAlpha;

    public eyd3OXAZgV(float f, float f2, float f3, float f4) {
        this.draggedAlpha = f;
        this.focusedAlpha = f2;
        this.hoveredAlpha = f3;
        this.pressedAlpha = f4;
    }

    public final float DxDJysLV5r() {
        return this.pressedAlpha;
    }

    public final float HISPj7KHQ7() {
        return this.draggedAlpha;
    }

    public final float Wja3o2vx62() {
        return this.focusedAlpha;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof eyd3OXAZgV)) {
            return false;
        }
        eyd3OXAZgV eyd3oxazgv = (eyd3OXAZgV) obj;
        return this.draggedAlpha == eyd3oxazgv.draggedAlpha && this.focusedAlpha == eyd3oxazgv.focusedAlpha && this.hoveredAlpha == eyd3oxazgv.hoveredAlpha && this.pressedAlpha == eyd3oxazgv.pressedAlpha;
    }

    public final float eyd3OXAZgV() {
        return this.hoveredAlpha;
    }

    public final int hashCode() {
        return Float.hashCode(this.pressedAlpha) + C0810OooO0o.HISPj7KHQ7(this.hoveredAlpha, C0810OooO0o.HISPj7KHQ7(this.focusedAlpha, Float.hashCode(this.draggedAlpha) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RippleAlpha(draggedAlpha=");
        sb.append(this.draggedAlpha);
        sb.append(", focusedAlpha=");
        sb.append(this.focusedAlpha);
        sb.append(", hoveredAlpha=");
        sb.append(this.hoveredAlpha);
        sb.append(", pressedAlpha=");
        return C2371HISPj7KHQ7.OooO0OO(sb, this.pressedAlpha, ')');
    }
}
