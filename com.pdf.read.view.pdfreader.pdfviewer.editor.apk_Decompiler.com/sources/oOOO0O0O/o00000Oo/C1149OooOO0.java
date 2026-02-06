package oOOO0O0O.o00000oo;

import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

/* renamed from: oOOO0O0O.o00000oo.OooOO0  reason: case insensitive filesystem */
public final class C1149OooOO0 extends C1157OooOOo0 {
    private final float dx;
    private final float dy;

    public C1149OooOO0(float f, float f2) {
        super(3, false, false);
        this.dx = f;
        this.dy = f2;
    }

    public final float DxDJysLV5r() {
        return this.dy;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1149OooOO0)) {
            return false;
        }
        C1149OooOO0 oooOO0 = (C1149OooOO0) obj;
        return Float.valueOf(this.dx).equals(Float.valueOf(oooOO0.dx)) && Float.valueOf(this.dy).equals(Float.valueOf(oooOO0.dy));
    }

    public final float eyd3OXAZgV() {
        return this.dx;
    }

    public final int hashCode() {
        return Float.hashCode(this.dy) + (Float.hashCode(this.dx) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RelativeLineTo(dx=");
        sb.append(this.dx);
        sb.append(", dy=");
        return C2371HISPj7KHQ7.OooO0OO(sb, this.dy, ')');
    }
}
