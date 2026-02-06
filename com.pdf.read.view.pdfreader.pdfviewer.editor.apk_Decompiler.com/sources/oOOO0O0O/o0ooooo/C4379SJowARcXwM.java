package oOOO0O0O.o0OOoOO;

import androidx.annotation.Nullable;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.o0OOo0oO.C4332OooOo00;
import oOOO0O0O.o0OOo0oO.C4334OooOo0o;
import oOOO0O0O.o0Oo0Oo.C4650Oooo0o0;

/* renamed from: oOOO0O0O.o0OOoOO.SJowARcXwM  reason: case insensitive filesystem */
public final class C4379SJowARcXwM implements C4378R7N8DF4OVS {
    private static final String TAG = "XingSeeker";
    private final long dataEndPosition;
    private final long dataSize;
    private final long dataStartPosition;
    private final long durationUs;
    @Nullable
    private final long[] tableOfContents;
    private final int xingFrameSize;

    public C4379SJowARcXwM(long j, int i, long j2, long j3, long[] jArr) {
        this.dataStartPosition = j;
        this.xingFrameSize = i;
        this.durationUs = j2;
        this.tableOfContents = jArr;
        this.dataSize = j3;
        this.dataEndPosition = j3 != -1 ? j + j3 : -1;
    }

    public final long HISPj7KHQ7() {
        return this.dataEndPosition;
    }

    public final long getDurationUs() {
        return this.durationUs;
    }

    public final C4332OooOo00 getSeekPoints(long j) {
        if (!isSeekable()) {
            C4334OooOo0o oooOo0o = new C4334OooOo0o(0, this.dataStartPosition + ((long) this.xingFrameSize));
            return new C4332OooOo00(oooOo0o, oooOo0o);
        }
        long OooO00o = C4650Oooo0o0.OooO00o(j, 0, this.durationUs);
        double d = (((double) OooO00o) * 100.0d) / ((double) this.durationUs);
        double d2 = 0.0d;
        if (d > 0.0d) {
            if (d >= 100.0d) {
                d2 = 256.0d;
            } else {
                int i = (int) d;
                long[] jArr = this.tableOfContents;
                C3607eyd3OXAZgV.OooO0o0(jArr);
                double d3 = (double) jArr[i];
                d2 = d3 + (((i == 99 ? 256.0d : (double) jArr[i + 1]) - d3) * (d - ((double) i)));
            }
        }
        C4334OooOo0o oooOo0o2 = new C4334OooOo0o(OooO00o, this.dataStartPosition + C4650Oooo0o0.OooO00o(Math.round((d2 / 256.0d) * ((double) this.dataSize)), (long) this.xingFrameSize, this.dataSize - 1));
        return new C4332OooOo00(oooOo0o2, oooOo0o2);
    }

    public final long getTimeUs(long j) {
        long j2 = j - this.dataStartPosition;
        if (!isSeekable() || j2 <= ((long) this.xingFrameSize)) {
            return 0;
        }
        long[] jArr = this.tableOfContents;
        C3607eyd3OXAZgV.OooO0o0(jArr);
        double d = (((double) j2) * 256.0d) / ((double) this.dataSize);
        int R7N8DF4OVS = C4650Oooo0o0.R7N8DF4OVS(jArr, (long) d, true);
        long j3 = this.durationUs;
        long j4 = (((long) R7N8DF4OVS) * j3) / 100;
        long j5 = jArr[R7N8DF4OVS];
        int i = R7N8DF4OVS + 1;
        long j6 = (j3 * ((long) i)) / 100;
        long j7 = R7N8DF4OVS == 99 ? 256 : jArr[i];
        return Math.round((j5 == j7 ? 0.0d : (d - ((double) j5)) / ((double) (j7 - j5))) * ((double) (j6 - j4))) + j4;
    }

    public final boolean isSeekable() {
        return this.tableOfContents != null;
    }
}
