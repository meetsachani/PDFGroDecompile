package oOOO0O0O.o00000oo;

import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

/* renamed from: oOOO0O0O.o00000oo.cWbN6pumKk  reason: case insensitive filesystem */
public final class C1172cWbN6pumKk extends C1157OooOOo0 {
    private final float arcStartX;
    private final float arcStartY;
    private final float horizontalEllipseRadius;
    private final boolean isMoreThanHalf;
    private final boolean isPositiveArc;
    private final float theta;
    private final float verticalEllipseRadius;

    public C1172cWbN6pumKk(float f, float f2, float f3, boolean z, boolean z2, float f4, float f5) {
        super(3, false, false);
        this.horizontalEllipseRadius = f;
        this.verticalEllipseRadius = f2;
        this.theta = f3;
        this.isMoreThanHalf = z;
        this.isPositiveArc = z2;
        this.arcStartX = f4;
        this.arcStartY = f5;
    }

    public final float BsUTWEAMAI() {
        return this.horizontalEllipseRadius;
    }

    public final float DxDJysLV5r() {
        return this.arcStartY;
    }

    public final boolean OyIbF7L6XB() {
        return this.isPositiveArc;
    }

    public final float R7N8DF4OVS() {
        return this.theta;
    }

    public final boolean SJowARcXwM() {
        return this.isMoreThanHalf;
    }

    public final float cWbN6pumKk() {
        return this.verticalEllipseRadius;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1172cWbN6pumKk)) {
            return false;
        }
        C1172cWbN6pumKk cwbn6pumkk = (C1172cWbN6pumKk) obj;
        return Float.valueOf(this.horizontalEllipseRadius).equals(Float.valueOf(cwbn6pumkk.horizontalEllipseRadius)) && Float.valueOf(this.verticalEllipseRadius).equals(Float.valueOf(cwbn6pumkk.verticalEllipseRadius)) && Float.valueOf(this.theta).equals(Float.valueOf(cwbn6pumkk.theta)) && this.isMoreThanHalf == cwbn6pumkk.isMoreThanHalf && this.isPositiveArc == cwbn6pumkk.isPositiveArc && Float.valueOf(this.arcStartX).equals(Float.valueOf(cwbn6pumkk.arcStartX)) && Float.valueOf(this.arcStartY).equals(Float.valueOf(cwbn6pumkk.arcStartY));
    }

    public final float eyd3OXAZgV() {
        return this.arcStartX;
    }

    public final int hashCode() {
        int HISPj7KHQ7 = C0810OooO0o.HISPj7KHQ7(this.theta, C0810OooO0o.HISPj7KHQ7(this.verticalEllipseRadius, Float.hashCode(this.horizontalEllipseRadius) * 31, 31), 31);
        boolean z = this.isMoreThanHalf;
        boolean z2 = true;
        if (z) {
            z = true;
        }
        int i = (HISPj7KHQ7 + (z ? 1 : 0)) * 31;
        boolean z3 = this.isPositiveArc;
        if (!z3) {
            z2 = z3;
        }
        return Float.hashCode(this.arcStartY) + C0810OooO0o.HISPj7KHQ7(this.arcStartX, (i + (z2 ? 1 : 0)) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ArcTo(horizontalEllipseRadius=");
        sb.append(this.horizontalEllipseRadius);
        sb.append(", verticalEllipseRadius=");
        sb.append(this.verticalEllipseRadius);
        sb.append(", theta=");
        sb.append(this.theta);
        sb.append(", isMoreThanHalf=");
        sb.append(this.isMoreThanHalf);
        sb.append(", isPositiveArc=");
        sb.append(this.isPositiveArc);
        sb.append(", arcStartX=");
        sb.append(this.arcStartX);
        sb.append(", arcStartY=");
        return C2371HISPj7KHQ7.OooO0OO(sb, this.arcStartY, ')');
    }
}
