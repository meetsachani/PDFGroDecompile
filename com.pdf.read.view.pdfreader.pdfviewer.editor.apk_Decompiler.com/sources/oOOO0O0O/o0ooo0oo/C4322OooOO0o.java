package oOOO0O0O.o0OOo0oO;

import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.o0Oo0Oo.C4650Oooo0o0;

/* renamed from: oOOO0O0O.o0OOo0oO.OooOO0o  reason: case insensitive filesystem */
public final class C4322OooOO0o implements C4333OooOo0O {
    private final long firstFrameOffset;
    private final C4323OooOOO flacStreamMetadata;

    public C4322OooOO0o(C4323OooOOO oooOOO, long j) {
        this.flacStreamMetadata = oooOOO;
        this.firstFrameOffset = j;
    }

    public final long getDurationUs() {
        return this.flacStreamMetadata.eyd3OXAZgV();
    }

    public final C4332OooOo00 getSeekPoints(long j) {
        C3607eyd3OXAZgV.OooO0o0(this.flacStreamMetadata.OooO0O0);
        C4323OooOOO oooOOO = this.flacStreamMetadata;
        C4324OooOOO0 oooOOO0 = oooOOO.OooO0O0;
        long[] jArr = oooOOO0.HISPj7KHQ7;
        int R7N8DF4OVS = C4650Oooo0o0.R7N8DF4OVS(jArr, C4650Oooo0o0.OooO00o((((long) oooOOO.BsUTWEAMAI) * j) / 1000000, 0, oooOOO.OooO00o - 1), false);
        long j2 = 0;
        long j3 = R7N8DF4OVS == -1 ? 0 : jArr[R7N8DF4OVS];
        long[] jArr2 = oooOOO0.Wja3o2vx62;
        if (R7N8DF4OVS != -1) {
            j2 = jArr2[R7N8DF4OVS];
        }
        int i = this.flacStreamMetadata.BsUTWEAMAI;
        long j4 = (j3 * 1000000) / ((long) i);
        long j5 = this.firstFrameOffset;
        C4334OooOo0o oooOo0o = new C4334OooOo0o(j4, j2 + j5);
        if (j4 == j || R7N8DF4OVS == jArr.length - 1) {
            return new C4332OooOo00(oooOo0o, oooOo0o);
        }
        int i2 = R7N8DF4OVS + 1;
        return new C4332OooOo00(oooOo0o, new C4334OooOo0o((jArr[i2] * 1000000) / ((long) i), j5 + jArr2[i2]));
    }

    public final boolean isSeekable() {
        return true;
    }
}
