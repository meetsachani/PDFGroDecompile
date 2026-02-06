package oOOO0O0O.o0OOoOO;

import oOOO0O0O.o0OOo0oO.C4332OooOo00;
import oOOO0O0O.o0OOo0oO.C4334OooOo0o;
import oOOO0O0O.o0Oo0Oo.C4634OooOOo0;
import oOOO0O0O.o0Oo0Oo.C4650Oooo0o0;

/* renamed from: oOOO0O0O.o0OOoOO.Wja3o2vx62  reason: case insensitive filesystem */
public final class C4380Wja3o2vx62 implements C4378R7N8DF4OVS {
    private final long dataEndPosition;
    private long durationUs;
    private final C4634OooOOo0 positions;
    private final C4634OooOOo0 timesUs;

    public C4380Wja3o2vx62(long j, long j2, long j3) {
        this.durationUs = j;
        this.dataEndPosition = j3;
        C4634OooOOo0 oooOOo0 = new C4634OooOOo0();
        this.timesUs = oooOOo0;
        C4634OooOOo0 oooOOo02 = new C4634OooOOo0();
        this.positions = oooOOo02;
        oooOOo0.HISPj7KHQ7(0);
        oooOOo02.HISPj7KHQ7(j2);
    }

    public final void DxDJysLV5r(long j) {
        this.durationUs = j;
    }

    public final long HISPj7KHQ7() {
        return this.dataEndPosition;
    }

    public final boolean Wja3o2vx62(long j) {
        C4634OooOOo0 oooOOo0 = this.timesUs;
        return j - oooOOo0.Wja3o2vx62(oooOOo0.eyd3OXAZgV() - 1) < 100000;
    }

    public final void eyd3OXAZgV(long j, long j2) {
        if (!Wja3o2vx62(j)) {
            this.timesUs.HISPj7KHQ7(j);
            this.positions.HISPj7KHQ7(j2);
        }
    }

    public final long getDurationUs() {
        return this.durationUs;
    }

    public final C4332OooOo00 getSeekPoints(long j) {
        int DxDJysLV5r = C4650Oooo0o0.DxDJysLV5r(this.timesUs, j);
        long Wja3o2vx62 = this.timesUs.Wja3o2vx62(DxDJysLV5r);
        C4334OooOo0o oooOo0o = new C4334OooOo0o(Wja3o2vx62, this.positions.Wja3o2vx62(DxDJysLV5r));
        if (Wja3o2vx62 == j || DxDJysLV5r == this.timesUs.eyd3OXAZgV() - 1) {
            return new C4332OooOo00(oooOo0o, oooOo0o);
        }
        int i = DxDJysLV5r + 1;
        return new C4332OooOo00(oooOo0o, new C4334OooOo0o(this.timesUs.Wja3o2vx62(i), this.positions.Wja3o2vx62(i)));
    }

    public final long getTimeUs(long j) {
        return this.timesUs.Wja3o2vx62(C4650Oooo0o0.DxDJysLV5r(this.positions, j));
    }

    public final boolean isSeekable() {
        return true;
    }
}
