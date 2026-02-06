package oOOO0O0O.oO0ooOO;

import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.oO0ooOO.BsUTWEAMAI  reason: case insensitive filesystem */
public final class C8753BsUTWEAMAI {
    private float x;
    private float y;

    public C8753BsUTWEAMAI(float f, float f2) {
        this.x = f;
        this.y = f2;
    }

    public final void BsUTWEAMAI(float f) {
        this.x *= f;
        this.y *= f;
    }

    public final float DxDJysLV5r() {
        return this.y;
    }

    public final void HISPj7KHQ7(C8753BsUTWEAMAI bsUTWEAMAI) {
        C8255OooO0o0.OooOOO0(bsUTWEAMAI, "v");
        this.x += bsUTWEAMAI.x;
        this.y += bsUTWEAMAI.y;
    }

    public final void Wja3o2vx62(C8753BsUTWEAMAI bsUTWEAMAI, float f) {
        C8255OooO0o0.OooOOO0(bsUTWEAMAI, "v");
        this.x = (bsUTWEAMAI.x * f) + this.x;
        this.y = (bsUTWEAMAI.y * f) + this.y;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8753BsUTWEAMAI)) {
            return false;
        }
        C8753BsUTWEAMAI bsUTWEAMAI = (C8753BsUTWEAMAI) obj;
        return Float.compare(this.x, bsUTWEAMAI.x) == 0 && Float.compare(this.y, bsUTWEAMAI.y) == 0;
    }

    public final float eyd3OXAZgV() {
        return this.x;
    }

    public final int hashCode() {
        return Float.hashCode(this.y) + (Float.hashCode(this.x) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Vector(x=");
        sb.append(this.x);
        sb.append(", y=");
        return C2371HISPj7KHQ7.OooO0OO(sb, this.y, ')');
    }
}
