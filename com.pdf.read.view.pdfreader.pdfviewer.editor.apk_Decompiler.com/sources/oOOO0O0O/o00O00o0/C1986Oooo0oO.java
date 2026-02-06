package oOOO0O0O.o00O00o0;

import java.util.Arrays;

/* renamed from: oOOO0O0O.o00O00o0.Oooo0oO  reason: case insensitive filesystem */
public final class C1986Oooo0oO {
    public final long HISPj7KHQ7;
    public final float Wja3o2vx62;
    public final long eyd3OXAZgV;

    public C1986Oooo0oO(C1984Oooo0o oooo0o) {
        this.HISPj7KHQ7 = oooo0o.playbackPositionUs;
        this.Wja3o2vx62 = oooo0o.playbackSpeed;
        this.eyd3OXAZgV = oooo0o.lastRebufferRealtimeMs;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1986Oooo0oO)) {
            return false;
        }
        C1986Oooo0oO oooo0oO = (C1986Oooo0oO) obj;
        return this.HISPj7KHQ7 == oooo0oO.HISPj7KHQ7 && this.Wja3o2vx62 == oooo0oO.Wja3o2vx62 && this.eyd3OXAZgV == oooo0oO.eyd3OXAZgV;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.HISPj7KHQ7), Float.valueOf(this.Wja3o2vx62), Long.valueOf(this.eyd3OXAZgV)});
    }
}
