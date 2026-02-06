package oOOO0O0O.o00000oo;

import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

/* renamed from: oOOO0O0O.o00000oo.OooOOO  reason: case insensitive filesystem */
public final class C1152OooOOO extends C1157OooOOo0 {
    private final float dx;
    private final float dy;

    public C1152OooOOO(float f, float f2) {
        super(1, false, true);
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
        if (!(obj instanceof C1152OooOOO)) {
            return false;
        }
        C1152OooOOO oooOOO = (C1152OooOOO) obj;
        return Float.valueOf(this.dx).equals(Float.valueOf(oooOOO.dx)) && Float.valueOf(this.dy).equals(Float.valueOf(oooOOO.dy));
    }

    public final float eyd3OXAZgV() {
        return this.dx;
    }

    public final int hashCode() {
        return Float.hashCode(this.dy) + (Float.hashCode(this.dx) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RelativeReflectiveQuadTo(dx=");
        sb.append(this.dx);
        sb.append(", dy=");
        return C2371HISPj7KHQ7.OooO0OO(sb, this.dy, ')');
    }
}
