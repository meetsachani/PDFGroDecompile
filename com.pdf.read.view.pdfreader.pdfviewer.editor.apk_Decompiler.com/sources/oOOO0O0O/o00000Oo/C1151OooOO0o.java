package oOOO0O0O.o00000oo;

import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

/* renamed from: oOOO0O0O.o00000oo.OooOO0o  reason: case insensitive filesystem */
public final class C1151OooOO0o extends C1157OooOOo0 {
    private final float dx1;
    private final float dx2;
    private final float dy1;
    private final float dy2;

    public C1151OooOO0o(float f, float f2, float f3, float f4) {
        super(1, false, true);
        this.dx1 = f;
        this.dy1 = f2;
        this.dx2 = f3;
        this.dy2 = f4;
    }

    public final float BsUTWEAMAI() {
        return this.dy1;
    }

    public final float DxDJysLV5r() {
        return this.dx2;
    }

    public final float R7N8DF4OVS() {
        return this.dy2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1151OooOO0o)) {
            return false;
        }
        C1151OooOO0o oooOO0o = (C1151OooOO0o) obj;
        return Float.valueOf(this.dx1).equals(Float.valueOf(oooOO0o.dx1)) && Float.valueOf(this.dy1).equals(Float.valueOf(oooOO0o.dy1)) && Float.valueOf(this.dx2).equals(Float.valueOf(oooOO0o.dx2)) && Float.valueOf(this.dy2).equals(Float.valueOf(oooOO0o.dy2));
    }

    public final float eyd3OXAZgV() {
        return this.dx1;
    }

    public final int hashCode() {
        return Float.hashCode(this.dy2) + C0810OooO0o.HISPj7KHQ7(this.dx2, C0810OooO0o.HISPj7KHQ7(this.dy1, Float.hashCode(this.dx1) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RelativeQuadTo(dx1=");
        sb.append(this.dx1);
        sb.append(", dy1=");
        sb.append(this.dy1);
        sb.append(", dx2=");
        sb.append(this.dx2);
        sb.append(", dy2=");
        return C2371HISPj7KHQ7.OooO0OO(sb, this.dy2, ')');
    }
}
