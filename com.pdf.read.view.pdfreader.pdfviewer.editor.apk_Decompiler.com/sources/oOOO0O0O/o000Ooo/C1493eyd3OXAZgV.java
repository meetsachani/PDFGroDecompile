package oOOO0O0O.o000Ooo;

import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

/* renamed from: oOOO0O0O.o000Ooo.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C1493eyd3OXAZgV implements C1491Wja3o2vx62 {
    private final float density;
    private final float fontScale;

    public C1493eyd3OXAZgV(float f, float f2) {
        this.density = f;
        this.fontScale = f2;
    }

    public final float Oooo0oo() {
        return this.fontScale;
    }

    public final float R7N8DF4OVS() {
        return this.density;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1493eyd3OXAZgV)) {
            return false;
        }
        C1493eyd3OXAZgV eyd3oxazgv = (C1493eyd3OXAZgV) obj;
        return Float.valueOf(this.density).equals(Float.valueOf(eyd3oxazgv.density)) && Float.valueOf(this.fontScale).equals(Float.valueOf(eyd3oxazgv.fontScale));
    }

    public final int hashCode() {
        return Float.hashCode(this.fontScale) + (Float.hashCode(this.density) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DensityImpl(density=");
        sb.append(this.density);
        sb.append(", fontScale=");
        return C2371HISPj7KHQ7.OooO0OO(sb, this.fontScale, ')');
    }
}
