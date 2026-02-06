package oOOO0O0O.oO0Ooooo;

import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

/* renamed from: oOOO0O0O.oO0Ooooo.R7N8DF4OVS  reason: case insensitive filesystem */
public final class C8063R7N8DF4OVS {
    private final int cycles = 2;
    private final long duration = 200;
    private final boolean errorMessageAnimation = true;
    private final boolean hapticFeedback = true;
    private final float xOffset = 15.0f;

    public final float BsUTWEAMAI() {
        return this.xOffset;
    }

    public final boolean DxDJysLV5r() {
        return this.hapticFeedback;
    }

    public final int HISPj7KHQ7() {
        return this.cycles;
    }

    public final long Wja3o2vx62() {
        return this.duration;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8063R7N8DF4OVS)) {
            return false;
        }
        C8063R7N8DF4OVS r7n8df4ovs = (C8063R7N8DF4OVS) obj;
        return this.cycles == r7n8df4ovs.cycles && this.duration == r7n8df4ovs.duration && Float.compare(this.xOffset, r7n8df4ovs.xOffset) == 0 && this.hapticFeedback == r7n8df4ovs.hapticFeedback && this.errorMessageAnimation == r7n8df4ovs.errorMessageAnimation;
    }

    public final boolean eyd3OXAZgV() {
        return this.errorMessageAnimation;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.errorMessageAnimation) + C0810OooO0o.R7N8DF4OVS(C0810OooO0o.HISPj7KHQ7(this.xOffset, C0810OooO0o.DxDJysLV5r(Integer.hashCode(this.cycles) * 31, 31, this.duration), 31), 31, this.hapticFeedback);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ShakeAnimationParams(cycles=");
        sb.append(this.cycles);
        sb.append(", duration=");
        sb.append(this.duration);
        sb.append(", xOffset=");
        sb.append(this.xOffset);
        sb.append(", hapticFeedback=");
        sb.append(this.hapticFeedback);
        sb.append(", errorMessageAnimation=");
        return C2371HISPj7KHQ7.OooO0oo(sb, this.errorMessageAnimation, ')');
    }
}
