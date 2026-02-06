package oOOO0O0O.o00OO0O0;

import oOOO0O0O.o00O00O.C1919OooOo0o;
import oOOO0O0O.o00O0OoO.C2205Oooo0o0;
import oOOO0O0O.o00O0OoO.Oooo0;
import oOOO0O0O.oO0oOO0O.C8253OooO0Oo;

public final class SJowARcXwM implements R7N8DF4OVS {
    private static final String TAG = "XingSeeker";
    private final int bitrate;
    private final long dataEndPosition;
    private final long dataSize;
    private final long dataStartPosition;
    private final long durationUs;
    private final long[] tableOfContents;
    private final int xingFrameSize;

    public SJowARcXwM(long j, int i, long j2, int i2, long j3, long[] jArr) {
        this.dataStartPosition = j;
        this.xingFrameSize = i;
        this.durationUs = j2;
        this.bitrate = i2;
        this.dataSize = j3;
        this.tableOfContents = jArr;
        this.dataEndPosition = j3 != -1 ? j + j3 : -1;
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
        if (!isSeekable()) {
            C2205Oooo0o0 oooo0o0 = new C2205Oooo0o0(0, this.dataStartPosition + ((long) this.xingFrameSize));
            return new Oooo0(oooo0o0, oooo0o0);
        }
        long OyIbF7L6XB = C1919OooOo0o.OyIbF7L6XB(j, 0, this.durationUs);
        double d = (((double) OyIbF7L6XB) * 100.0d) / ((double) this.durationUs);
        double d2 = 0.0d;
        if (d > 0.0d) {
            if (d >= 100.0d) {
                d2 = 256.0d;
            } else {
                int i = (int) d;
                long[] jArr = this.tableOfContents;
                C8253OooO0Oo.OooOOOO(jArr);
                double d3 = (double) jArr[i];
                d2 = d3 + (((i == 99 ? 256.0d : (double) jArr[i + 1]) - d3) * (d - ((double) i)));
            }
        }
        C2205Oooo0o0 oooo0o02 = new C2205Oooo0o0(OyIbF7L6XB, this.dataStartPosition + C1919OooOo0o.OyIbF7L6XB(Math.round((d2 / 256.0d) * ((double) this.dataSize)), (long) this.xingFrameSize, this.dataSize - 1));
        return new Oooo0(oooo0o02, oooo0o02);
    }

    public final long getTimeUs(long j) {
        long j2 = j - this.dataStartPosition;
        if (!isSeekable() || j2 <= ((long) this.xingFrameSize)) {
            return 0;
        }
        long[] jArr = this.tableOfContents;
        C8253OooO0Oo.OooOOOO(jArr);
        double d = (((double) j2) * 256.0d) / ((double) this.dataSize);
        int BsUTWEAMAI = C1919OooOo0o.BsUTWEAMAI(jArr, (long) d, true);
        long j3 = this.durationUs;
        long j4 = (((long) BsUTWEAMAI) * j3) / 100;
        long j5 = jArr[BsUTWEAMAI];
        int i = BsUTWEAMAI + 1;
        long j6 = (j3 * ((long) i)) / 100;
        long j7 = BsUTWEAMAI == 99 ? 256 : jArr[i];
        return Math.round((j5 == j7 ? 0.0d : (d - ((double) j5)) / ((double) (j7 - j5))) * ((double) (j6 - j4))) + j4;
    }

    public final boolean isSeekable() {
        return this.tableOfContents != null;
    }
}
