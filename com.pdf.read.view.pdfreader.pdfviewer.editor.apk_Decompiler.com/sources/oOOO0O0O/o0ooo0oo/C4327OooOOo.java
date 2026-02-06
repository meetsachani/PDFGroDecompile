package oOOO0O0O.o0OOo0oO;

import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.o0Oo0Oo.C4650Oooo0o0;

/* renamed from: oOOO0O0O.o0OOo0oO.OooOOo  reason: case insensitive filesystem */
public final class C4327OooOOo implements C4333OooOo0O {
    private final long durationUs;
    private final boolean isSeekable;
    private final long[] positions;
    private final long[] timesUs;

    public C4327OooOOo(long[] jArr, long[] jArr2, long j) {
        C3607eyd3OXAZgV.OooO00o(jArr.length == jArr2.length);
        int length = jArr2.length;
        boolean z = length > 0;
        this.isSeekable = z;
        if (!z || jArr2[0] <= 0) {
            this.positions = jArr;
            this.timesUs = jArr2;
        } else {
            int i = length + 1;
            long[] jArr3 = new long[i];
            this.positions = jArr3;
            long[] jArr4 = new long[i];
            this.timesUs = jArr4;
            System.arraycopy(jArr, 0, jArr3, 1, length);
            System.arraycopy(jArr2, 0, jArr4, 1, length);
        }
        this.durationUs = j;
    }

    public final long getDurationUs() {
        return this.durationUs;
    }

    public final C4332OooOo00 getSeekPoints(long j) {
        if (!this.isSeekable) {
            C4334OooOo0o oooOo0o = C4334OooOo0o.eyd3OXAZgV;
            return new C4332OooOo00(oooOo0o, oooOo0o);
        }
        int R7N8DF4OVS = C4650Oooo0o0.R7N8DF4OVS(this.timesUs, j, true);
        long[] jArr = this.timesUs;
        long j2 = jArr[R7N8DF4OVS];
        long[] jArr2 = this.positions;
        C4334OooOo0o oooOo0o2 = new C4334OooOo0o(j2, jArr2[R7N8DF4OVS]);
        if (j2 == j || R7N8DF4OVS == jArr.length - 1) {
            return new C4332OooOo00(oooOo0o2, oooOo0o2);
        }
        int i = R7N8DF4OVS + 1;
        return new C4332OooOo00(oooOo0o2, new C4334OooOo0o(jArr[i], jArr2[i]));
    }

    public final boolean isSeekable() {
        return this.isSeekable;
    }
}
