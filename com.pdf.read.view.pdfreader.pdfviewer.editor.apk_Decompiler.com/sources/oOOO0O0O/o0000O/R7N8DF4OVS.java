package oOOO0O0O.o0000O;

import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o00000OO.eyd3OXAZgV;

public final class R7N8DF4OVS {
    /* access modifiers changed from: private */
    public static final R7N8DF4OVS None = new R7N8DF4OVS(eyd3OXAZgV.Zero, 0, eyd3OXAZgV.Zero, 1.0f);
    private final float confidence;
    private final long durationMillis;
    private final long offset;
    private final long pixelsPerSecond;

    public R7N8DF4OVS(long j, long j2, long j3, float f) {
        this.pixelsPerSecond = j;
        this.confidence = f;
        this.durationMillis = j2;
        this.offset = j3;
    }

    public final long Wja3o2vx62() {
        return this.pixelsPerSecond;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof R7N8DF4OVS)) {
            return false;
        }
        R7N8DF4OVS r7n8df4ovs = (R7N8DF4OVS) obj;
        return eyd3OXAZgV.DxDJysLV5r(this.pixelsPerSecond, r7n8df4ovs.pixelsPerSecond) && Float.valueOf(this.confidence).equals(Float.valueOf(r7n8df4ovs.confidence)) && this.durationMillis == r7n8df4ovs.durationMillis && eyd3OXAZgV.DxDJysLV5r(this.offset, r7n8df4ovs.offset);
    }

    public final int hashCode() {
        long j = this.pixelsPerSecond;
        int i = eyd3OXAZgV.HISPj7KHQ7;
        return Long.hashCode(this.offset) + C0810OooO0o.DxDJysLV5r(C0810OooO0o.HISPj7KHQ7(this.confidence, Long.hashCode(j) * 31, 31), 31, this.durationMillis);
    }

    public final String toString() {
        return "VelocityEstimate(pixelsPerSecond=" + eyd3OXAZgV.OooO0O0(this.pixelsPerSecond) + ", confidence=" + this.confidence + ", durationMillis=" + this.durationMillis + ", offset=" + eyd3OXAZgV.OooO0O0(this.offset) + ')';
    }
}
