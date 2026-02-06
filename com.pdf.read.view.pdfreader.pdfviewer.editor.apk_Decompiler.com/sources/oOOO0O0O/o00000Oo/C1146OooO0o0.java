package oOOO0O0O.o00000oo;

import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

/* renamed from: oOOO0O0O.o00000oo.OooO0o0  reason: case insensitive filesystem */
public final class C1146OooO0o0 extends C1157OooOOo0 {
    private final float x1;
    private final float x2;
    private final float y1;
    private final float y2;

    public C1146OooO0o0(float f, float f2, float f3, float f4) {
        super(2, true, false);
        this.x1 = f;
        this.y1 = f2;
        this.x2 = f3;
        this.y2 = f4;
    }

    public final float BsUTWEAMAI() {
        return this.y1;
    }

    public final float DxDJysLV5r() {
        return this.x2;
    }

    public final float R7N8DF4OVS() {
        return this.y2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1146OooO0o0)) {
            return false;
        }
        C1146OooO0o0 oooO0o0 = (C1146OooO0o0) obj;
        return Float.valueOf(this.x1).equals(Float.valueOf(oooO0o0.x1)) && Float.valueOf(this.y1).equals(Float.valueOf(oooO0o0.y1)) && Float.valueOf(this.x2).equals(Float.valueOf(oooO0o0.x2)) && Float.valueOf(this.y2).equals(Float.valueOf(oooO0o0.y2));
    }

    public final float eyd3OXAZgV() {
        return this.x1;
    }

    public final int hashCode() {
        return Float.hashCode(this.y2) + C0810OooO0o.HISPj7KHQ7(this.x2, C0810OooO0o.HISPj7KHQ7(this.y1, Float.hashCode(this.x1) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ReflectiveCurveTo(x1=");
        sb.append(this.x1);
        sb.append(", y1=");
        sb.append(this.y1);
        sb.append(", x2=");
        sb.append(this.x2);
        sb.append(", y2=");
        return C2371HISPj7KHQ7.OooO0OO(sb, this.y2, ')');
    }
}
