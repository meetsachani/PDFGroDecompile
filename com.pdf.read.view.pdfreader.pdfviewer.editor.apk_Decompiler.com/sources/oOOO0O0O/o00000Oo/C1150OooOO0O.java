package oOOO0O0O.o00000oo;

import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

/* renamed from: oOOO0O0O.o00000oo.OooOO0O  reason: case insensitive filesystem */
public final class C1150OooOO0O extends C1157OooOOo0 {
    private final float dx;
    private final float dy;

    public C1150OooOO0O(float f, float f2) {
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
        if (!(obj instanceof C1150OooOO0O)) {
            return false;
        }
        C1150OooOO0O oooOO0O = (C1150OooOO0O) obj;
        return Float.valueOf(this.dx).equals(Float.valueOf(oooOO0O.dx)) && Float.valueOf(this.dy).equals(Float.valueOf(oooOO0O.dy));
    }

    public final float eyd3OXAZgV() {
        return this.dx;
    }

    public final int hashCode() {
        return Float.hashCode(this.dy) + (Float.hashCode(this.dx) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RelativeMoveTo(dx=");
        sb.append(this.dx);
        sb.append(", dy=");
        return C2371HISPj7KHQ7.OooO0OO(sb, this.dy, ')');
    }
}
