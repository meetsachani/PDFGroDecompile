package oOOO0O0O.oO0ooOO;

import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0ooOO.DxDJysLV5r  reason: case insensitive filesystem */
public final class C8754DxDJysLV5r {
    /* access modifiers changed from: private */
    @NotNull
    public static final C8754DxDJysLV5r LARGE = new C8754DxDJysLV5r(10, 6.0f, 4);
    /* access modifiers changed from: private */
    @NotNull
    public static final C8754DxDJysLV5r MEDIUM = new C8754DxDJysLV5r(8, 0.0f, 6);
    /* access modifiers changed from: private */
    @NotNull
    public static final C8754DxDJysLV5r SMALL = new C8754DxDJysLV5r(6, 4.0f, 4);
    private final float mass;
    private final float massVariance;
    private final int sizeInDp;

    public C8754DxDJysLV5r(int i, float f, int i2) {
        f = (i2 & 2) != 0 ? 5.0f : f;
        this.sizeInDp = i;
        this.mass = f;
        this.massVariance = 0.2f;
        if (!(!(f == 0.0f))) {
            throw new IllegalArgumentException(("mass=" + f + " must be != 0").toString());
        }
    }

    public final float BsUTWEAMAI() {
        return this.massVariance;
    }

    public final float DxDJysLV5r() {
        return this.mass;
    }

    public final int R7N8DF4OVS() {
        return this.sizeInDp;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8754DxDJysLV5r)) {
            return false;
        }
        C8754DxDJysLV5r dxDJysLV5r = (C8754DxDJysLV5r) obj;
        return this.sizeInDp == dxDJysLV5r.sizeInDp && Float.compare(this.mass, dxDJysLV5r.mass) == 0 && Float.compare(this.massVariance, dxDJysLV5r.massVariance) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.massVariance) + C0810OooO0o.HISPj7KHQ7(this.mass, Integer.hashCode(this.sizeInDp) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Size(sizeInDp=");
        sb.append(this.sizeInDp);
        sb.append(", mass=");
        sb.append(this.mass);
        sb.append(", massVariance=");
        return C2371HISPj7KHQ7.OooO0OO(sb, this.massVariance, ')');
    }
}
