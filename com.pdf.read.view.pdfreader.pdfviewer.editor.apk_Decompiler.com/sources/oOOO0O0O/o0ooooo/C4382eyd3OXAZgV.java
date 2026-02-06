package oOOO0O0O.o0OOoOO;

import android.util.Pair;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import oOOO0O0O.o0OOo0oO.C4332OooOo00;
import oOOO0O0O.o0OOo0oO.C4334OooOo0o;
import oOOO0O0O.o0Oo0Oo.C4650Oooo0o0;

/* renamed from: oOOO0O0O.o0OOoOO.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C4382eyd3OXAZgV implements C4378R7N8DF4OVS {
    private final long durationUs;
    private final long[] referencePositions;
    private final long[] referenceTimesMs;

    public C4382eyd3OXAZgV(long[] jArr, long[] jArr2, long j) {
        this.referencePositions = jArr;
        this.referenceTimesMs = jArr2;
        this.durationUs = j == C.TIME_UNSET ? C4650Oooo0o0.OooOo00(jArr2[jArr2.length - 1]) : j;
    }

    public static Pair Wja3o2vx62(long j, long[] jArr, long[] jArr2) {
        int R7N8DF4OVS = C4650Oooo0o0.R7N8DF4OVS(jArr, j, true);
        long j2 = jArr[R7N8DF4OVS];
        long j3 = jArr2[R7N8DF4OVS];
        int i = R7N8DF4OVS + 1;
        if (i == jArr.length) {
            return Pair.create(Long.valueOf(j2), Long.valueOf(j3));
        }
        long j4 = jArr[i];
        return Pair.create(Long.valueOf(j), Long.valueOf(((long) ((j4 == j2 ? 0.0d : (((double) j) - ((double) j2)) / ((double) (j4 - j2))) * ((double) (jArr2[i] - j3)))) + j3));
    }

    public final long HISPj7KHQ7() {
        return -1;
    }

    public final long getDurationUs() {
        return this.durationUs;
    }

    public final C4332OooOo00 getSeekPoints(long j) {
        Pair Wja3o2vx62 = Wja3o2vx62(C4650Oooo0o0.OooOoOO(C4650Oooo0o0.OooO00o(j, 0, this.durationUs)), this.referenceTimesMs, this.referencePositions);
        C4334OooOo0o oooOo0o = new C4334OooOo0o(C4650Oooo0o0.OooOo00(((Long) Wja3o2vx62.first).longValue()), ((Long) Wja3o2vx62.second).longValue());
        return new C4332OooOo00(oooOo0o, oooOo0o);
    }

    public final long getTimeUs(long j) {
        return C4650Oooo0o0.OooOo00(((Long) Wja3o2vx62(j, this.referencePositions, this.referenceTimesMs).second).longValue());
    }

    public final boolean isSeekable() {
        return true;
    }
}
