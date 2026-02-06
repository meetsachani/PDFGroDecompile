package oOOO0O0O.oO0ooO;

import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

/* renamed from: oOOO0O0O.oO0ooO.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C8618eyd3OXAZgV extends BsUTWEAMAI {
    private final float x;
    private final float y;

    public C8618eyd3OXAZgV(float f, float f2) {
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
        if (!(obj instanceof C8618eyd3OXAZgV)) {
            return false;
        }
        C8618eyd3OXAZgV eyd3oxazgv = (C8618eyd3OXAZgV) obj;
        return Float.compare(this.x, eyd3oxazgv.x) == 0 && Float.compare(this.y, eyd3oxazgv.y) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.y) + (Float.hashCode(this.x) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Absolute(x=");
        sb.append(this.x);
        sb.append(", y=");
        return C2371HISPj7KHQ7.OooO0OO(sb, this.y, ')');
    }
}
