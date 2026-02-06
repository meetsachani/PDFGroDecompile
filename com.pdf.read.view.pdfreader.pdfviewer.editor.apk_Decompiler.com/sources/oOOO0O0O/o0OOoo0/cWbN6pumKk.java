package oOOO0O0O.o0OOoo0;

import oOOO0O0O.o0OOo0oO.C4332OooOo00;
import oOOO0O0O.o0OOo0oO.C4333OooOo0O;
import oOOO0O0O.o0OOo0oO.C4334OooOo0o;
import oOOO0O0O.o0Oo0Oo.C4650Oooo0o0;

public final class cWbN6pumKk implements C4333OooOo0O {
    private final long blockCount;
    private final long durationUs;
    private final long firstBlockPosition;
    private final int framesPerBlock;
    private final C4467BsUTWEAMAI wavFormat;

    public cWbN6pumKk(C4467BsUTWEAMAI bsUTWEAMAI, int i, long j, long j2) {
        this.wavFormat = bsUTWEAMAI;
        this.framesPerBlock = i;
        this.firstBlockPosition = j;
        long j3 = (j2 - j) / ((long) bsUTWEAMAI.eyd3OXAZgV);
        this.blockCount = j3;
        this.durationUs = C4650Oooo0o0.OooOoO0(j3 * ((long) i), 1000000, (long) bsUTWEAMAI.Wja3o2vx62);
    }

    public final long getDurationUs() {
        return this.durationUs;
    }

    public final C4332OooOo00 getSeekPoints(long j) {
        long OooO00o = C4650Oooo0o0.OooO00o((((long) this.wavFormat.Wja3o2vx62) * j) / (((long) this.framesPerBlock) * 1000000), 0, this.blockCount - 1);
        long j2 = this.firstBlockPosition;
        C4467BsUTWEAMAI bsUTWEAMAI = this.wavFormat;
        long j3 = (((long) bsUTWEAMAI.eyd3OXAZgV) * OooO00o) + j2;
        long OooOoO0 = C4650Oooo0o0.OooOoO0(OooO00o * ((long) this.framesPerBlock), 1000000, (long) bsUTWEAMAI.Wja3o2vx62);
        C4334OooOo0o oooOo0o = new C4334OooOo0o(OooOoO0, j3);
        if (OooOoO0 >= j || OooO00o == this.blockCount - 1) {
            return new C4332OooOo00(oooOo0o, oooOo0o);
        }
        long j4 = OooO00o + 1;
        long j5 = this.firstBlockPosition;
        C4467BsUTWEAMAI bsUTWEAMAI2 = this.wavFormat;
        return new C4332OooOo00(oooOo0o, new C4334OooOo0o(C4650Oooo0o0.OooOoO0(j4 * ((long) this.framesPerBlock), 1000000, (long) bsUTWEAMAI2.Wja3o2vx62), (((long) bsUTWEAMAI2.eyd3OXAZgV) * j4) + j5));
    }

    public final boolean isSeekable() {
        return true;
    }
}
