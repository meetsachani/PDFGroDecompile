package oOOO0O0O.OoooOoo;

/* renamed from: oOOO0O0O.OoooOoo.OooO0oO  reason: case insensitive filesystem */
public final class C0812OooO0oO {
    private final float distance;
    private final long duration;
    private final float initialVelocity;

    public C0812OooO0oO(float f, float f2, long j) {
        this.initialVelocity = f;
        this.distance = f2;
        this.duration = j;
    }

    public final float HISPj7KHQ7(long j) {
        long j2 = this.duration;
        return C0828Wja3o2vx62.HISPj7KHQ7(j2 > 0 ? ((float) j) / ((float) j2) : 1.0f).HISPj7KHQ7() * Math.signum(this.initialVelocity) * this.distance;
    }

    public final float Wja3o2vx62(long j) {
        long j2 = this.duration;
        return (((Math.signum(this.initialVelocity) * C0828Wja3o2vx62.HISPj7KHQ7(j2 > 0 ? ((float) j) / ((float) j2) : 1.0f).Wja3o2vx62()) * this.distance) / ((float) this.duration)) * 1000.0f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0812OooO0oO)) {
            return false;
        }
        C0812OooO0oO oooO0oO = (C0812OooO0oO) obj;
        return Float.valueOf(this.initialVelocity).equals(Float.valueOf(oooO0oO.initialVelocity)) && Float.valueOf(this.distance).equals(Float.valueOf(oooO0oO.distance)) && this.duration == oooO0oO.duration;
    }

    public final int hashCode() {
        return Long.hashCode(this.duration) + C0810OooO0o.HISPj7KHQ7(this.distance, Float.hashCode(this.initialVelocity) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FlingInfo(initialVelocity=");
        sb.append(this.initialVelocity);
        sb.append(", distance=");
        sb.append(this.distance);
        sb.append(", duration=");
        return C0810OooO0o.OooO(sb, this.duration, ')');
    }
}
