package oOOO0O0O.o00OO0O0;

import android.util.Pair;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import oOOO0O0O.o00O00O.C1919OooOo0o;
import oOOO0O0O.o00O0OoO.C2205Oooo0o0;
import oOOO0O0O.o00O0OoO.Oooo0;

public final class eyd3OXAZgV implements R7N8DF4OVS {
    private final long durationUs;
    private final long[] referencePositions;
    private final long[] referenceTimesMs;

    public eyd3OXAZgV(long[] jArr, long[] jArr2, long j) {
        this.referencePositions = jArr;
        this.referenceTimesMs = jArr2;
        this.durationUs = j == C.TIME_UNSET ? C1919OooOo0o.OooOo0O(jArr2[jArr2.length - 1]) : j;
    }

    public static Pair Wja3o2vx62(long j, long[] jArr, long[] jArr2) {
        int BsUTWEAMAI = C1919OooOo0o.BsUTWEAMAI(jArr, j, true);
        long j2 = jArr[BsUTWEAMAI];
        long j3 = jArr2[BsUTWEAMAI];
        int i = BsUTWEAMAI + 1;
        if (i == jArr.length) {
            return Pair.create(Long.valueOf(j2), Long.valueOf(j3));
        }
        long j4 = jArr[i];
        return Pair.create(Long.valueOf(j), Long.valueOf(((long) ((j4 == j2 ? 0.0d : (((double) j) - ((double) j2)) / ((double) (j4 - j2))) * ((double) (jArr2[i] - j3)))) + j3));
    }

    public final long HISPj7KHQ7() {
        return -1;
    }

    public final int cWbN6pumKk() {
        return -2147483647;
    }

    public final long getDurationUs() {
        return this.durationUs;
    }

    public final Oooo0 getSeekPoints(long j) {
        Pair Wja3o2vx62 = Wja3o2vx62(C1919OooOo0o.Oooo000(C1919OooOo0o.OyIbF7L6XB(j, 0, this.durationUs)), this.referenceTimesMs, this.referencePositions);
        C2205Oooo0o0 oooo0o0 = new C2205Oooo0o0(C1919OooOo0o.OooOo0O(((Long) Wja3o2vx62.first).longValue()), ((Long) Wja3o2vx62.second).longValue());
        return new Oooo0(oooo0o0, oooo0o0);
    }

    public final long getTimeUs(long j) {
        return C1919OooOo0o.OooOo0O(((Long) Wja3o2vx62(j, this.referencePositions, this.referenceTimesMs).second).longValue());
    }

    public final boolean isSeekable() {
        return true;
    }
}
