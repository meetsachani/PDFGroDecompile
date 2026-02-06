package oOOO0O0O.Ooooo00;

import androidx.compose.animation.core.RepeatMode;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.Ooooo00.OoooO0O  reason: case insensitive filesystem */
public final class C0876OoooO0O implements C0868Oooo0OO {
    private final C0872Oooo0oo animation;
    private final long durationNanos;
    private final long initialOffsetNanos;
    private final RepeatMode repeatMode;

    public C0876OoooO0O(C0872Oooo0oo oooo0oo, RepeatMode repeatMode2, long j) {
        this.animation = oooo0oo;
        this.repeatMode = repeatMode2;
        this.durationNanos = ((long) (oooo0oo.R7N8DF4OVS() + oooo0oo.BsUTWEAMAI())) * 1000000;
        this.initialOffsetNanos = j * 1000000;
    }

    public final C0880OyIbF7L6XB DxDJysLV5r(long j, C0880OyIbF7L6XB oyIbF7L6XB, C0880OyIbF7L6XB oyIbF7L6XB2, C0880OyIbF7L6XB oyIbF7L6XB3) {
        C0880OyIbF7L6XB oyIbF7L6XB4;
        C8255OooO0o0.OooOOO0(oyIbF7L6XB, "initialValue");
        C8255OooO0o0.OooOOO0(oyIbF7L6XB2, "targetValue");
        C0880OyIbF7L6XB oyIbF7L6XB5 = oyIbF7L6XB3;
        C8255OooO0o0.OooOOO0(oyIbF7L6XB5, "initialVelocity");
        C0872Oooo0oo oooo0oo = this.animation;
        long SJowARcXwM = SJowARcXwM(j);
        long j2 = this.initialOffsetNanos;
        long j3 = this.durationNanos;
        if (j + j2 > j3) {
            oyIbF7L6XB4 = DxDJysLV5r(j3 - j2, oyIbF7L6XB, oyIbF7L6XB3, oyIbF7L6XB2);
        } else {
            oyIbF7L6XB4 = oyIbF7L6XB5;
        }
        return oooo0oo.DxDJysLV5r(SJowARcXwM, oyIbF7L6XB, oyIbF7L6XB2, oyIbF7L6XB4);
    }

    public final boolean HISPj7KHQ7() {
        return true;
    }

    public final long SJowARcXwM(long j) {
        long j2 = this.initialOffsetNanos;
        if (j + j2 <= 0) {
            return 0;
        }
        long j3 = j + j2;
        long j4 = this.durationNanos;
        long j5 = j3 / j4;
        return (this.repeatMode == RepeatMode.Restart || j5 % ((long) 2) == 0) ? j3 - (j5 * j4) : ((j5 + 1) * j4) - j3;
    }

    public final long Wja3o2vx62(C0880OyIbF7L6XB oyIbF7L6XB, C0880OyIbF7L6XB oyIbF7L6XB2, C0880OyIbF7L6XB oyIbF7L6XB3) {
        C8255OooO0o0.OooOOO0(oyIbF7L6XB, "initialValue");
        C8255OooO0o0.OooOOO0(oyIbF7L6XB2, "targetValue");
        C8255OooO0o0.OooOOO0(oyIbF7L6XB3, "initialVelocity");
        return Long.MAX_VALUE;
    }

    public final C0880OyIbF7L6XB cWbN6pumKk(long j, C0880OyIbF7L6XB oyIbF7L6XB, C0880OyIbF7L6XB oyIbF7L6XB2, C0880OyIbF7L6XB oyIbF7L6XB3) {
        C0880OyIbF7L6XB oyIbF7L6XB4;
        C8255OooO0o0.OooOOO0(oyIbF7L6XB, "initialValue");
        C8255OooO0o0.OooOOO0(oyIbF7L6XB2, "targetValue");
        C0880OyIbF7L6XB oyIbF7L6XB5 = oyIbF7L6XB3;
        C8255OooO0o0.OooOOO0(oyIbF7L6XB5, "initialVelocity");
        C0872Oooo0oo oooo0oo = this.animation;
        long SJowARcXwM = SJowARcXwM(j);
        long j2 = this.initialOffsetNanos;
        long j3 = this.durationNanos;
        if (j + j2 > j3) {
            oyIbF7L6XB4 = DxDJysLV5r(j3 - j2, oyIbF7L6XB, oyIbF7L6XB3, oyIbF7L6XB2);
        } else {
            oyIbF7L6XB4 = oyIbF7L6XB5;
        }
        return oooo0oo.cWbN6pumKk(SJowARcXwM, oyIbF7L6XB, oyIbF7L6XB2, oyIbF7L6XB4);
    }
}
