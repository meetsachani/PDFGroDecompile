package oOOO0O0O.o0OOoO0o;

import oOOO0O0O.o0OOo0oO.C4332OooOo00;
import oOOO0O0O.o0OOo0oO.C4333OooOo0O;
import oOOO0O0O.o0OOo0oO.C4334OooOo0o;

/* renamed from: oOOO0O0O.o0OOoO0o.DxDJysLV5r  reason: case insensitive filesystem */
public final class C4371DxDJysLV5r implements C4333OooOo0O {
    public final /* synthetic */ C4333OooOo0O HISPj7KHQ7;
    public final /* synthetic */ BsUTWEAMAI Wja3o2vx62;

    public C4371DxDJysLV5r(BsUTWEAMAI bsUTWEAMAI, C4333OooOo0O oooOo0O) {
        this.Wja3o2vx62 = bsUTWEAMAI;
        this.HISPj7KHQ7 = oooOo0O;
    }

    public final long getDurationUs() {
        return this.HISPj7KHQ7.getDurationUs();
    }

    public final C4332OooOo00 getSeekPoints(long j) {
        C4332OooOo00 seekPoints = this.HISPj7KHQ7.getSeekPoints(j);
        C4334OooOo0o oooOo0o = seekPoints.HISPj7KHQ7;
        long j2 = oooOo0o.HISPj7KHQ7;
        long j3 = oooOo0o.Wja3o2vx62;
        BsUTWEAMAI bsUTWEAMAI = this.Wja3o2vx62;
        C4334OooOo0o oooOo0o2 = new C4334OooOo0o(j2, bsUTWEAMAI.startOffset + j3);
        C4334OooOo0o oooOo0o3 = seekPoints.Wja3o2vx62;
        return new C4332OooOo00(oooOo0o2, new C4334OooOo0o(oooOo0o3.HISPj7KHQ7, bsUTWEAMAI.startOffset + oooOo0o3.Wja3o2vx62));
    }

    public final boolean isSeekable() {
        return this.HISPj7KHQ7.isSeekable();
    }
}
