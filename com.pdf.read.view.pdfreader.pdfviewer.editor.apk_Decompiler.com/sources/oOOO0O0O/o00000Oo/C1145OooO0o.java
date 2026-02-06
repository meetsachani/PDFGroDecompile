package oOOO0O0O.o00000oo;

import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

/* renamed from: oOOO0O0O.o00000oo.OooO0o  reason: case insensitive filesystem */
public final class C1145OooO0o extends C1157OooOOo0 {
    private final float x;
    private final float y;

    public C1145OooO0o(float f, float f2) {
        super(1, false, true);
        this.x = f;
        this.y = f2;
    }

    public final float DxDJysLV5r() {
        return this.y;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1145OooO0o)) {
            return false;
        }
        C1145OooO0o oooO0o = (C1145OooO0o) obj;
        return Float.valueOf(this.x).equals(Float.valueOf(oooO0o.x)) && Float.valueOf(this.y).equals(Float.valueOf(oooO0o.y));
    }

    public final float eyd3OXAZgV() {
        return this.x;
    }

    public final int hashCode() {
        return Float.hashCode(this.y) + (Float.hashCode(this.x) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ReflectiveQuadTo(x=");
        sb.append(this.x);
        sb.append(", y=");
        return C2371HISPj7KHQ7.OooO0OO(sb, this.y, ')');
    }
}
