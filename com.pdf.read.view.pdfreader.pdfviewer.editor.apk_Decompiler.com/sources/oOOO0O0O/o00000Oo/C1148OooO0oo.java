package oOOO0O0O.o00000oo;

import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

/* renamed from: oOOO0O0O.o00000oo.OooO0oo  reason: case insensitive filesystem */
public final class C1148OooO0oo extends C1157OooOOo0 {
    private final float dx1;
    private final float dx2;
    private final float dx3;
    private final float dy1;
    private final float dy2;
    private final float dy3;

    public C1148OooO0oo(float f, float f2, float f3, float f4, float f5, float f6) {
        super(2, true, false);
        this.dx1 = f;
        this.dy1 = f2;
        this.dx2 = f3;
        this.dy2 = f4;
        this.dx3 = f5;
        this.dy3 = f6;
    }

    public final float BsUTWEAMAI() {
        return this.dx3;
    }

    public final float DxDJysLV5r() {
        return this.dx2;
    }

    public final float R7N8DF4OVS() {
        return this.dy1;
    }

    public final float SJowARcXwM() {
        return this.dy3;
    }

    public final float cWbN6pumKk() {
        return this.dy2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1148OooO0oo)) {
            return false;
        }
        C1148OooO0oo oooO0oo = (C1148OooO0oo) obj;
        return Float.valueOf(this.dx1).equals(Float.valueOf(oooO0oo.dx1)) && Float.valueOf(this.dy1).equals(Float.valueOf(oooO0oo.dy1)) && Float.valueOf(this.dx2).equals(Float.valueOf(oooO0oo.dx2)) && Float.valueOf(this.dy2).equals(Float.valueOf(oooO0oo.dy2)) && Float.valueOf(this.dx3).equals(Float.valueOf(oooO0oo.dx3)) && Float.valueOf(this.dy3).equals(Float.valueOf(oooO0oo.dy3));
    }

    public final float eyd3OXAZgV() {
        return this.dx1;
    }

    public final int hashCode() {
        return Float.hashCode(this.dy3) + C0810OooO0o.HISPj7KHQ7(this.dx3, C0810OooO0o.HISPj7KHQ7(this.dy2, C0810OooO0o.HISPj7KHQ7(this.dx2, C0810OooO0o.HISPj7KHQ7(this.dy1, Float.hashCode(this.dx1) * 31, 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RelativeCurveTo(dx1=");
        sb.append(this.dx1);
        sb.append(", dy1=");
        sb.append(this.dy1);
        sb.append(", dx2=");
        sb.append(this.dx2);
        sb.append(", dy2=");
        sb.append(this.dy2);
        sb.append(", dx3=");
        sb.append(this.dx3);
        sb.append(", dy3=");
        return C2371HISPj7KHQ7.OooO0OO(sb, this.dy3, ')');
    }
}
