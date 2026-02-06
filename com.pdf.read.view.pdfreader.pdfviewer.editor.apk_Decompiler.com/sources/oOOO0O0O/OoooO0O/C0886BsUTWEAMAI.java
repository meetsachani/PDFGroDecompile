package oOOO0O0O.Ooooo0o;

import oOOO0O0O.o00000Oo.C1089OooO0Oo;
import oOOO0O0O.o00000Oo.C1115Oooo0oO;
import oOOO0O0O.o000Ooo.C1482DxDJysLV5r;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.Ooooo0o.BsUTWEAMAI  reason: case insensitive filesystem */
public final class C0886BsUTWEAMAI {
    private final C1089OooO0Oo brush;
    private final float width;

    public C0886BsUTWEAMAI(float f, C1115Oooo0oO oooo0oO) {
        this.width = f;
        this.brush = oooo0oO;
    }

    public final C1089OooO0Oo HISPj7KHQ7() {
        return this.brush;
    }

    public final float Wja3o2vx62() {
        return this.width;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0886BsUTWEAMAI)) {
            return false;
        }
        C0886BsUTWEAMAI bsUTWEAMAI = (C0886BsUTWEAMAI) obj;
        return C1482DxDJysLV5r.eyd3OXAZgV(this.width, bsUTWEAMAI.width) && C8255OooO0o0.OooO0o(this.brush, bsUTWEAMAI.brush);
    }

    public final int hashCode() {
        return this.brush.hashCode() + (Float.hashCode(this.width) * 31);
    }

    public final String toString() {
        return "BorderStroke(width=" + C1482DxDJysLV5r.DxDJysLV5r(this.width) + ", brush=" + this.brush + ')';
    }
}
