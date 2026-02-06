package oOOO0O0O.oO0ooO;

/* renamed from: oOOO0O0O.oO0ooO.DxDJysLV5r  reason: case insensitive filesystem */
public final class C8615DxDJysLV5r extends BsUTWEAMAI {
    private final double x = 0.5d;
    private final double y;

    public C8615DxDJysLV5r(double d) {
        this.y = d;
    }

    public final double HISPj7KHQ7() {
        return this.x;
    }

    public final double Wja3o2vx62() {
        return this.y;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8615DxDJysLV5r)) {
            return false;
        }
        C8615DxDJysLV5r dxDJysLV5r = (C8615DxDJysLV5r) obj;
        return Double.compare(this.x, dxDJysLV5r.x) == 0 && Double.compare(this.y, dxDJysLV5r.y) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.y) + (Double.hashCode(this.x) * 31);
    }

    public final String toString() {
        return "Relative(x=" + this.x + ", y=" + this.y + ')';
    }
}
