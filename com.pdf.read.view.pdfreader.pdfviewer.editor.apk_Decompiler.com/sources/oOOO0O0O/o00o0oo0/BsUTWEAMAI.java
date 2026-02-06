package oOOO0O0O.o00O0OO0;

import androidx.media3.exoplayer.source.ClippingMediaSource$IllegalClippingException;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import oOOO0O0O.o00O000.C1894OoooO;
import oOOO0O0O.o00O000.C1897OoooO0O;
import oOOO0O0O.o00O000.C1898OoooOO0;
import oOOO0O0O.o00O000.Wja3o2vx62;
import oOOO0O0O.o00O00O.C1919OooOo0o;

public final class BsUTWEAMAI extends C2082OooOO0o {
    private final long durationUs;
    private final long endUs;
    private final boolean isDynamic;
    private final long startUs;

    public BsUTWEAMAI(C1898OoooOO0 ooooOO0, long j, long j2) {
        super(ooooOO0);
        boolean z = false;
        if (ooooOO0.OyIbF7L6XB() == 1) {
            C1894OoooO OooO0o0 = ooooOO0.OooO0o0(0, new C1894OoooO(), 0);
            long max = Math.max(0, j);
            if (OooO0o0.OooO0O0 || max == 0 || OooO0o0.SJowARcXwM) {
                long max2 = j2 == Long.MIN_VALUE ? OooO0o0.OooO0Oo : Math.max(0, j2);
                long j3 = OooO0o0.OooO0Oo;
                if (j3 != C.TIME_UNSET) {
                    max2 = max2 > j3 ? j3 : max2;
                    if (max > max2) {
                        throw new ClippingMediaSource$IllegalClippingException(2);
                    }
                }
                this.startUs = max;
                this.endUs = max2;
                int i = (max2 > C.TIME_UNSET ? 1 : (max2 == C.TIME_UNSET ? 0 : -1));
                this.durationUs = i == 0 ? -9223372036854775807L : max2 - max;
                if (OooO0o0.OyIbF7L6XB && (i == 0 || (j3 != C.TIME_UNSET && max2 == j3))) {
                    z = true;
                }
                this.isDynamic = z;
                return;
            }
            throw new ClippingMediaSource$IllegalClippingException(1);
        }
        throw new ClippingMediaSource$IllegalClippingException(0);
    }

    public final C1894OoooO OooO0o0(int i, C1894OoooO ooooO, long j) {
        this.Wja3o2vx62.OooO0o0(0, ooooO, 0);
        long j2 = ooooO.OooO0oO;
        long j3 = this.startUs;
        ooooO.OooO0oO = j2 + j3;
        ooooO.OooO0Oo = this.durationUs;
        ooooO.OyIbF7L6XB = this.isDynamic;
        long j4 = ooooO.OooO0OO;
        if (j4 != C.TIME_UNSET) {
            long max = Math.max(j4, j3);
            ooooO.OooO0OO = max;
            long j5 = this.endUs;
            if (j5 != C.TIME_UNSET) {
                max = Math.min(max, j5);
            }
            ooooO.OooO0OO = max - this.startUs;
        }
        long Oooo000 = C1919OooOo0o.Oooo000(this.startUs);
        long j6 = ooooO.BsUTWEAMAI;
        if (j6 != C.TIME_UNSET) {
            ooooO.BsUTWEAMAI = j6 + Oooo000;
        }
        long j7 = ooooO.R7N8DF4OVS;
        if (j7 != C.TIME_UNSET) {
            ooooO.R7N8DF4OVS = j7 + Oooo000;
        }
        return ooooO;
    }

    public final C1897OoooO0O cWbN6pumKk(int i, C1897OoooO0O ooooO0O, boolean z) {
        this.Wja3o2vx62.cWbN6pumKk(0, ooooO0O, z);
        long j = ooooO0O.BsUTWEAMAI - this.startUs;
        long j2 = this.durationUs;
        ooooO0O.OooO0oo(ooooO0O.HISPj7KHQ7, ooooO0O.Wja3o2vx62, 0, j2 == C.TIME_UNSET ? -9223372036854775807L : j2 - j, j, Wja3o2vx62.R7N8DF4OVS, false);
        return ooooO0O;
    }
}
