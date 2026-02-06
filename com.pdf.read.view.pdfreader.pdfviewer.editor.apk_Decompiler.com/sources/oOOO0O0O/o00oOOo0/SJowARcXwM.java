package oOOO0O0O.o00OOOO0;

import java.math.RoundingMode;
import oOOO0O0O.o00O00O.C1919OooOo0o;
import oOOO0O0O.o00O0OoO.C2203Oooo0OO;
import oOOO0O0O.o00O0OoO.C2205Oooo0o0;
import oOOO0O0O.o00O0OoO.Oooo0;

public final class SJowARcXwM implements C2203Oooo0OO {
    private final long blockCount;
    private final long durationUs;
    private final long firstBlockPosition;
    private final int framesPerBlock;
    private final BsUTWEAMAI wavFormat;

    public SJowARcXwM(BsUTWEAMAI bsUTWEAMAI, int i, long j, long j2) {
        this.wavFormat = bsUTWEAMAI;
        this.framesPerBlock = i;
        this.firstBlockPosition = j;
        long j3 = (j2 - j) / ((long) bsUTWEAMAI.eyd3OXAZgV);
        this.blockCount = j3;
        this.durationUs = Wja3o2vx62(j3);
    }

    public final long Wja3o2vx62(long j) {
        long j2 = j * ((long) this.framesPerBlock);
        long j3 = (long) this.wavFormat.Wja3o2vx62;
        int i = C1919OooOo0o.HISPj7KHQ7;
        return C1919OooOo0o.OooOoo0(j2, 1000000, j3, RoundingMode.FLOOR);
    }

    public final long getDurationUs() {
        return this.durationUs;
    }

    public final Oooo0 getSeekPoints(long j) {
        long OyIbF7L6XB = C1919OooOo0o.OyIbF7L6XB((((long) this.wavFormat.Wja3o2vx62) * j) / (((long) this.framesPerBlock) * 1000000), 0, this.blockCount - 1);
        long j2 = (((long) this.wavFormat.eyd3OXAZgV) * OyIbF7L6XB) + this.firstBlockPosition;
        long Wja3o2vx62 = Wja3o2vx62(OyIbF7L6XB);
        C2205Oooo0o0 oooo0o0 = new C2205Oooo0o0(Wja3o2vx62, j2);
        if (Wja3o2vx62 >= j || OyIbF7L6XB == this.blockCount - 1) {
            return new Oooo0(oooo0o0, oooo0o0);
        }
        long j3 = OyIbF7L6XB + 1;
        return new Oooo0(oooo0o0, new C2205Oooo0o0(Wja3o2vx62(j3), (((long) this.wavFormat.eyd3OXAZgV) * j3) + this.firstBlockPosition));
    }

    public final boolean isSeekable() {
        return true;
    }
}
