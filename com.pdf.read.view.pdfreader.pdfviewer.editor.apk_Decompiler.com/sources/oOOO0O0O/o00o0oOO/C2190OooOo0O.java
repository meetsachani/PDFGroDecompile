package oOOO0O0O.o00O0OoO;

import oOOO0O0O.o00O00O.C1919OooOo0o;
import oOOO0O0O.oO0oOO0O.C8253OooO0Oo;

/* renamed from: oOOO0O0O.o00O0OoO.OooOo0O  reason: case insensitive filesystem */
public final class C2190OooOo0O implements C2203Oooo0OO {
    private final long firstFrameOffset;
    private final OooOo flacStreamMetadata;

    public C2190OooOo0O(OooOo oooOo, long j) {
        this.flacStreamMetadata = oooOo;
        this.firstFrameOffset = j;
    }

    public final long getDurationUs() {
        return this.flacStreamMetadata.eyd3OXAZgV();
    }

    public final Oooo0 getSeekPoints(long j) {
        C8253OooO0Oo.OooOOOO(this.flacStreamMetadata.OooO0O0);
        OooOo oooOo = this.flacStreamMetadata;
        C2191OooOo0o oooOo0o = oooOo.OooO0O0;
        long[] jArr = oooOo0o.HISPj7KHQ7;
        int BsUTWEAMAI = C1919OooOo0o.BsUTWEAMAI(jArr, C1919OooOo0o.OyIbF7L6XB((((long) oooOo.BsUTWEAMAI) * j) / 1000000, 0, oooOo.OooO00o - 1), false);
        long j2 = 0;
        long j3 = BsUTWEAMAI == -1 ? 0 : jArr[BsUTWEAMAI];
        long[] jArr2 = oooOo0o.Wja3o2vx62;
        if (BsUTWEAMAI != -1) {
            j2 = jArr2[BsUTWEAMAI];
        }
        int i = this.flacStreamMetadata.BsUTWEAMAI;
        long j4 = (j3 * 1000000) / ((long) i);
        long j5 = this.firstFrameOffset;
        C2205Oooo0o0 oooo0o0 = new C2205Oooo0o0(j4, j2 + j5);
        if (j4 == j || BsUTWEAMAI == jArr.length - 1) {
            return new Oooo0(oooo0o0, oooo0o0);
        }
        int i2 = BsUTWEAMAI + 1;
        return new Oooo0(oooo0o0, new C2205Oooo0o0((jArr[i2] * 1000000) / ((long) i), j5 + jArr2[i2]));
    }

    public final boolean isSeekable() {
        return true;
    }
}
