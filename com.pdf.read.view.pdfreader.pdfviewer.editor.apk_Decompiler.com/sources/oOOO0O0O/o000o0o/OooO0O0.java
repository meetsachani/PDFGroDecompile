package oOOO0O0O.o000O0o;

import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

public final class OooO0O0 {
    /* access modifiers changed from: private */
    public static final OooO0O0 None = new OooO0O0(1.0f, 0.0f);
    private final float scaleX;
    private final float skewX;

    public OooO0O0(float f, float f2) {
        this.scaleX = f;
        this.skewX = f2;
    }

    public final float Wja3o2vx62() {
        return this.scaleX;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OooO0O0)) {
            return false;
        }
        OooO0O0 oooO0O0 = (OooO0O0) obj;
        return this.scaleX == oooO0O0.scaleX && this.skewX == oooO0O0.skewX;
    }

    public final float eyd3OXAZgV() {
        return this.skewX;
    }

    public final int hashCode() {
        return Float.hashCode(this.skewX) + (Float.hashCode(this.scaleX) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TextGeometricTransform(scaleX=");
        sb.append(this.scaleX);
        sb.append(", skewX=");
        return C2371HISPj7KHQ7.OooO0OO(sb, this.skewX, ')');
    }
}
