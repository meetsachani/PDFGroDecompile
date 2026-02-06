package oOOO0O0O.o00O0OoO;

import oOOO0O0O.o00O00O.C1919OooOo0o;
import oOOO0O0O.oO0oOO0O.C8253OooO0Oo;

/* renamed from: oOOO0O0O.o00O0OoO.OooOooO  reason: case insensitive filesystem */
public final class C2197OooOooO implements C2203Oooo0OO {
    private final long durationUs;
    private final boolean isSeekable;
    private final long[] positions;
    private final long[] timesUs;

    public C2197OooOooO(long[] jArr, long[] jArr2, long j) {
        C8253OooO0Oo.OooO0oo(jArr.length == jArr2.length);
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

    public final Oooo0 getSeekPoints(long j) {
        if (!this.isSeekable) {
            C2205Oooo0o0 oooo0o0 = C2205Oooo0o0.eyd3OXAZgV;
            return new Oooo0(oooo0o0, oooo0o0);
        }
        int BsUTWEAMAI = C1919OooOo0o.BsUTWEAMAI(this.timesUs, j, true);
        long[] jArr = this.timesUs;
        long j2 = jArr[BsUTWEAMAI];
        long[] jArr2 = this.positions;
        C2205Oooo0o0 oooo0o02 = new C2205Oooo0o0(j2, jArr2[BsUTWEAMAI]);
        if (j2 == j || BsUTWEAMAI == jArr.length - 1) {
            return new Oooo0(oooo0o02, oooo0o02);
        }
        int i = BsUTWEAMAI + 1;
        return new Oooo0(oooo0o02, new C2205Oooo0o0(jArr[i], jArr2[i]));
    }

    public final boolean isSeekable() {
        return this.isSeekable;
    }
}
