package oOOO0O0O.o00OO0O0;

import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.math.RoundingMode;
import oOOO0O0O.o00O00O.C1919OooOo0o;
import oOOO0O0O.o00O00O.OooOO0;
import oOOO0O0O.o00O0OoO.C2205Oooo0o0;
import oOOO0O0O.o00O0OoO.Oooo0;

public final class Wja3o2vx62 implements R7N8DF4OVS {
    private final int averageBitrate;
    private final long dataEndPosition;
    private long durationUs;
    private final OooOO0 positions;
    private final OooOO0 timesUs;

    public Wja3o2vx62(long j, long j2, long j3) {
        long j4 = j;
        long j5 = j2;
        long j6 = j3;
        this.durationUs = j4;
        this.dataEndPosition = j6;
        OooOO0 oooOO0 = new OooOO0();
        this.timesUs = oooOO0;
        OooOO0 oooOO02 = new OooOO0();
        this.positions = oooOO02;
        oooOO0.HISPj7KHQ7(0);
        oooOO02.HISPj7KHQ7(j2);
        int i = -2147483647;
        if (j4 != C.TIME_UNSET) {
            long OooOoo0 = C1919OooOo0o.OooOoo0(j5 - j6, 8, j, RoundingMode.HALF_UP);
            if (OooOoo0 > 0 && OooOoo0 <= 2147483647L) {
                i = (int) OooOoo0;
            }
            this.averageBitrate = i;
            return;
        }
        this.averageBitrate = -2147483647;
    }

    public final void DxDJysLV5r(long j) {
        this.durationUs = j;
    }

    public final long HISPj7KHQ7() {
        return this.dataEndPosition;
    }

    public final boolean Wja3o2vx62(long j) {
        OooOO0 oooOO0 = this.timesUs;
        return j - oooOO0.Wja3o2vx62(oooOO0.eyd3OXAZgV() - 1) < 100000;
    }

    public final int cWbN6pumKk() {
        return this.averageBitrate;
    }

    public final void eyd3OXAZgV(long j, long j2) {
        if (!Wja3o2vx62(j)) {
            this.timesUs.HISPj7KHQ7(j);
            this.positions.HISPj7KHQ7(j2);
        }
    }

    public final long getDurationUs() {
        return this.durationUs;
    }

    public final Oooo0 getSeekPoints(long j) {
        int eyd3OXAZgV = C1919OooOo0o.eyd3OXAZgV(this.timesUs, j);
        long Wja3o2vx62 = this.timesUs.Wja3o2vx62(eyd3OXAZgV);
        C2205Oooo0o0 oooo0o0 = new C2205Oooo0o0(Wja3o2vx62, this.positions.Wja3o2vx62(eyd3OXAZgV));
        if (Wja3o2vx62 == j || eyd3OXAZgV == this.timesUs.eyd3OXAZgV() - 1) {
            return new Oooo0(oooo0o0, oooo0o0);
        }
        int i = eyd3OXAZgV + 1;
        return new Oooo0(oooo0o0, new C2205Oooo0o0(this.timesUs.Wja3o2vx62(i), this.positions.Wja3o2vx62(i)));
    }

    public final long getTimeUs(long j) {
        return this.timesUs.Wja3o2vx62(C1919OooOo0o.eyd3OXAZgV(this.positions, j));
    }

    public final boolean isSeekable() {
        return true;
    }
}
