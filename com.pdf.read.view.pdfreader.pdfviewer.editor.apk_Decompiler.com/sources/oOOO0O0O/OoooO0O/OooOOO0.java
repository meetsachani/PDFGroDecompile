package oOOO0O0O.Ooooo0o;

import oOOO0O0O.OooooOo.C0971OooOoO;
import oOOO0O0O.OooooOo.C0973OooOoOO;
import oOOO0O0O.o00000Oo.OooOO0O;
import oOOO0O0O.o0ooO00o.C6676OooO0o;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class OooOOO0 {
    private final C0971OooOoO drawPadding;
    private final long glowColor;

    public OooOOO0() {
        long OooOoO = C6676OooO0o.OooOoO(4284900966L);
        float f = (float) 0;
        float f2 = (float) 0;
        C0973OooOoOO oooOoOO = new C0973OooOoOO(f, f2, f, f2);
        this.glowColor = OooOoO;
        this.drawPadding = oooOoOO;
    }

    public final C0971OooOoO HISPj7KHQ7() {
        return this.drawPadding;
    }

    public final long Wja3o2vx62() {
        return this.glowColor;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!OooOOO0.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        if (obj != null) {
            OooOOO0 oooOOO0 = (OooOOO0) obj;
            return OooOO0O.OooO00o(this.glowColor, oooOOO0.glowColor) && C8255OooO0o0.OooO0o(this.drawPadding, oooOOO0.drawPadding);
        }
        throw new NullPointerException("null cannot be cast to non-null type androidx.compose.foundation.OverscrollConfiguration");
    }

    public final int hashCode() {
        long j = this.glowColor;
        int i = OooOO0O.HISPj7KHQ7;
        return this.drawPadding.hashCode() + (Long.hashCode(j) * 31);
    }

    public final String toString() {
        return "OverscrollConfiguration(glowColor=" + OooOO0O.OooO0oO(this.glowColor) + ", drawPadding=" + this.drawPadding + ')';
    }
}
