package oOOO0O0O.o00OO0O0;

import oOOO0O0O.o00O00O.C1919OooOo0o;
import oOOO0O0O.o00O0OoO.C2205Oooo0o0;
import oOOO0O0O.o00O0OoO.Oooo0;

public final class cWbN6pumKk implements R7N8DF4OVS {
    private static final String TAG = "VbriSeeker";
    private final int bitrate;
    private final long dataEndPosition;
    private final long durationUs;
    private final long[] positions;
    private final long[] timesUs;

    public cWbN6pumKk(int i, long j, long j2, long[] jArr, long[] jArr2) {
        this.timesUs = jArr;
        this.positions = jArr2;
        this.durationUs = j;
        this.dataEndPosition = j2;
        this.bitrate = i;
    }

    public final long HISPj7KHQ7() {
        return this.dataEndPosition;
    }

    public final int cWbN6pumKk() {
        return this.bitrate;
    }

    public final long getDurationUs() {
        return this.durationUs;
    }

    public final Oooo0 getSeekPoints(long j) {
        int BsUTWEAMAI = C1919OooOo0o.BsUTWEAMAI(this.timesUs, j, true);
        long[] jArr = this.timesUs;
        long j2 = jArr[BsUTWEAMAI];
        long[] jArr2 = this.positions;
        C2205Oooo0o0 oooo0o0 = new C2205Oooo0o0(j2, jArr2[BsUTWEAMAI]);
        if (j2 >= j || BsUTWEAMAI == jArr.length - 1) {
            return new Oooo0(oooo0o0, oooo0o0);
        }
        int i = BsUTWEAMAI + 1;
        return new Oooo0(oooo0o0, new C2205Oooo0o0(jArr[i], jArr2[i]));
    }

    public final long getTimeUs(long j) {
        return this.timesUs[C1919OooOo0o.BsUTWEAMAI(this.positions, j, true)];
    }

    public final boolean isSeekable() {
        return true;
    }
}
