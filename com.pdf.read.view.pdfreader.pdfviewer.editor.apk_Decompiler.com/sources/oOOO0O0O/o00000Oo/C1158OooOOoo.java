package oOOO0O0O.o00000oo;

import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

/* renamed from: oOOO0O0O.o00000oo.OooOOoo  reason: case insensitive filesystem */
public final class C1158OooOOoo {
    private float x = 0.0f;
    private float y = 0.0f;

    public final void BsUTWEAMAI(float f) {
        this.y = f;
    }

    public final void DxDJysLV5r(float f) {
        this.x = f;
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
        if (!(obj instanceof C1158OooOOoo)) {
            return false;
        }
        C1158OooOOoo oooOOoo = (C1158OooOOoo) obj;
        return Float.valueOf(this.x).equals(Float.valueOf(oooOOoo.x)) && Float.valueOf(this.y).equals(Float.valueOf(oooOOoo.y));
    }

    public final void eyd3OXAZgV() {
        this.x = 0.0f;
        this.y = 0.0f;
    }

    public final int hashCode() {
        return Float.hashCode(this.y) + (Float.hashCode(this.x) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PathPoint(x=");
        sb.append(this.x);
        sb.append(", y=");
        return C2371HISPj7KHQ7.OooO0OO(sb, this.y, ')');
    }
}
