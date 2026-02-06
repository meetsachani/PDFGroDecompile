package oOOO0O0O.o00000o0;

import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

/* renamed from: oOOO0O0O.o00000o0.OooO0Oo  reason: case insensitive filesystem */
public final class C1127OooO0Oo {
    private final float x;
    private final float y;

    public C1127OooO0Oo(float f, float f2) {
        this.x = f;
        this.y = f2;
    }

    public final float HISPj7KHQ7() {
        return this.x;
    }

    public final float Wja3o2vx62() {
        return this.y;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1127OooO0Oo)) {
            return false;
        }
        C1127OooO0Oo oooO0Oo = (C1127OooO0Oo) obj;
        return Float.valueOf(this.x).equals(Float.valueOf(oooO0Oo.x)) && Float.valueOf(this.y).equals(Float.valueOf(oooO0Oo.y));
    }

    public final float[] eyd3OXAZgV() {
        float f = this.x;
        float f2 = this.y;
        return new float[]{f / f2, 1.0f, ((1.0f - f) - f2) / f2};
    }

    public final int hashCode() {
        return Float.hashCode(this.y) + (Float.hashCode(this.x) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("WhitePoint(x=");
        sb.append(this.x);
        sb.append(", y=");
        return C2371HISPj7KHQ7.OooO0OO(sb, this.y, ')');
    }
}
