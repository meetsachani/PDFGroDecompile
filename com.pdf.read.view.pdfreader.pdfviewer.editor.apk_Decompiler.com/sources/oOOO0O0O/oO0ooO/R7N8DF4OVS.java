package oOOO0O0O.oO0ooO;

import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

public final class R7N8DF4OVS {
    private final boolean enabled = true;
    private final float multiplier2D = 8.0f;
    private final float multiplier3D = 1.5f;
    private final float speed = 1.0f;
    private final float variance = 0.5f;

    public final float BsUTWEAMAI() {
        return this.variance;
    }

    public final float DxDJysLV5r() {
        return this.speed;
    }

    public final boolean HISPj7KHQ7() {
        return this.enabled;
    }

    public final float Wja3o2vx62() {
        return this.multiplier2D;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof R7N8DF4OVS)) {
            return false;
        }
        R7N8DF4OVS r7n8df4ovs = (R7N8DF4OVS) obj;
        return this.enabled == r7n8df4ovs.enabled && Float.compare(this.speed, r7n8df4ovs.speed) == 0 && Float.compare(this.variance, r7n8df4ovs.variance) == 0 && Float.compare(this.multiplier2D, r7n8df4ovs.multiplier2D) == 0 && Float.compare(this.multiplier3D, r7n8df4ovs.multiplier3D) == 0;
    }

    public final float eyd3OXAZgV() {
        return this.multiplier3D;
    }

    public final int hashCode() {
        boolean z = this.enabled;
        if (z) {
            z = true;
        }
        return Float.hashCode(this.multiplier3D) + C0810OooO0o.HISPj7KHQ7(this.multiplier2D, C0810OooO0o.HISPj7KHQ7(this.variance, C0810OooO0o.HISPj7KHQ7(this.speed, (z ? 1 : 0) * true, 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Rotation(enabled=");
        sb.append(this.enabled);
        sb.append(", speed=");
        sb.append(this.speed);
        sb.append(", variance=");
        sb.append(this.variance);
        sb.append(", multiplier2D=");
        sb.append(this.multiplier2D);
        sb.append(", multiplier3D=");
        return C2371HISPj7KHQ7.OooO0OO(sb, this.multiplier3D, ')');
    }
}
