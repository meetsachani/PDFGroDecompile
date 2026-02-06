package oOOO0O0O.OoooOoo;

import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

/* renamed from: oOOO0O0O.OoooOoo.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C0804HISPj7KHQ7 {
    private final float distanceCoefficient;
    private final float velocityCoefficient;

    public C0804HISPj7KHQ7(float f, float f2) {
        this.distanceCoefficient = f;
        this.velocityCoefficient = f2;
    }

    public final float HISPj7KHQ7() {
        return this.distanceCoefficient;
    }

    public final float Wja3o2vx62() {
        return this.velocityCoefficient;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0804HISPj7KHQ7)) {
            return false;
        }
        C0804HISPj7KHQ7 hISPj7KHQ7 = (C0804HISPj7KHQ7) obj;
        return Float.valueOf(this.distanceCoefficient).equals(Float.valueOf(hISPj7KHQ7.distanceCoefficient)) && Float.valueOf(this.velocityCoefficient).equals(Float.valueOf(hISPj7KHQ7.velocityCoefficient));
    }

    public final int hashCode() {
        return Float.hashCode(this.velocityCoefficient) + (Float.hashCode(this.distanceCoefficient) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FlingResult(distanceCoefficient=");
        sb.append(this.distanceCoefficient);
        sb.append(", velocityCoefficient=");
        return C2371HISPj7KHQ7.OooO0OO(sb, this.velocityCoefficient, ')');
    }
}
