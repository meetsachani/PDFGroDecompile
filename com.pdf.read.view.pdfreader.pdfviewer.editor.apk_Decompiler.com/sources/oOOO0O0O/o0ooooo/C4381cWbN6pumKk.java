package oOOO0O0O.o0OOoOO;

import oOOO0O0O.o0OOo0oO.C4332OooOo00;
import oOOO0O0O.o0OOo0oO.C4334OooOo0o;
import oOOO0O0O.o0Oo0Oo.C4650Oooo0o0;

/* renamed from: oOOO0O0O.o0OOoOO.cWbN6pumKk  reason: case insensitive filesystem */
public final class C4381cWbN6pumKk implements C4378R7N8DF4OVS {
    private static final String TAG = "VbriSeeker";
    private final long dataEndPosition;
    private final long durationUs;
    private final long[] positions;
    private final long[] timesUs;

    public C4381cWbN6pumKk(long[] jArr, long[] jArr2, long j, long j2) {
        this.timesUs = jArr;
        this.positions = jArr2;
        this.durationUs = j;
        this.dataEndPosition = j2;
    }

    public final long HISPj7KHQ7() {
        return this.dataEndPosition;
    }

    public final long getDurationUs() {
        return this.durationUs;
    }

    public final C4332OooOo00 getSeekPoints(long j) {
        int R7N8DF4OVS = C4650Oooo0o0.R7N8DF4OVS(this.timesUs, j, true);
        long[] jArr = this.timesUs;
        long j2 = jArr[R7N8DF4OVS];
        long[] jArr2 = this.positions;
        C4334OooOo0o oooOo0o = new C4334OooOo0o(j2, jArr2[R7N8DF4OVS]);
        if (j2 >= j || R7N8DF4OVS == jArr.length - 1) {
            return new C4332OooOo00(oooOo0o, oooOo0o);
        }
        int i = R7N8DF4OVS + 1;
        return new C4332OooOo00(oooOo0o, new C4334OooOo0o(jArr[i], jArr2[i]));
    }

    public final long getTimeUs(long j) {
        return this.timesUs[C4650Oooo0o0.R7N8DF4OVS(this.positions, j, true)];
    }

    public final boolean isSeekable() {
        return true;
    }
}
