package oOOO0O0O.o00OOO;

import oOOO0O0O.o00O00O.C1913OooOOOo;
import oOOO0O0O.o00O00O.C1918OooOo0O;
import oOOO0O0O.o00O00O.OooOOOO;

/* renamed from: oOOO0O0O.o00OOO.OooOoO0  reason: case insensitive filesystem */
public final class C2309OooOoO0 {
    private static final int PES_SCRATCH_SIZE = 64;
    private boolean dtsFlag;
    private int extendedHeaderLength;
    private final OooO0O0 pesPayloadReader;
    private final OooOOOO pesScratch = new OooOOOO(new byte[64], 64);
    private boolean ptsFlag;
    private boolean seenFirstDts;
    private long timeUs;
    private final C1918OooOo0O timestampAdjuster;

    public C2309OooOoO0(OooO0O0 oooO0O0, C1918OooOo0O oooOo0O) {
        this.pesPayloadReader = oooO0O0;
        this.timestampAdjuster = oooOo0O;
    }

    public final void HISPj7KHQ7(C1913OooOOOo oooOOOo) {
        oooOOOo.OooO00o(this.pesScratch.HISPj7KHQ7, 0, 3);
        this.pesScratch.OooO0o0(0);
        this.pesScratch.OooO0oO(8);
        this.ptsFlag = this.pesScratch.cWbN6pumKk();
        this.dtsFlag = this.pesScratch.cWbN6pumKk();
        this.pesScratch.OooO0oO(6);
        int SJowARcXwM = this.pesScratch.SJowARcXwM(8);
        this.extendedHeaderLength = SJowARcXwM;
        oooOOOo.OooO00o(this.pesScratch.HISPj7KHQ7, 0, SJowARcXwM);
        this.pesScratch.OooO0o0(0);
        this.timeUs = 0;
        if (this.ptsFlag) {
            this.pesScratch.OooO0oO(4);
            this.pesScratch.OooO0oO(1);
            this.pesScratch.OooO0oO(1);
            long SJowARcXwM2 = (((long) this.pesScratch.SJowARcXwM(3)) << 30) | ((long) (this.pesScratch.SJowARcXwM(15) << 15)) | ((long) this.pesScratch.SJowARcXwM(15));
            this.pesScratch.OooO0oO(1);
            if (!this.seenFirstDts && this.dtsFlag) {
                this.pesScratch.OooO0oO(4);
                this.pesScratch.OooO0oO(1);
                this.pesScratch.OooO0oO(1);
                this.pesScratch.OooO0oO(1);
                this.timestampAdjuster.Wja3o2vx62((((long) this.pesScratch.SJowARcXwM(3)) << 30) | ((long) (this.pesScratch.SJowARcXwM(15) << 15)) | ((long) this.pesScratch.SJowARcXwM(15)));
                this.seenFirstDts = true;
            }
            this.timeUs = this.timestampAdjuster.Wja3o2vx62(SJowARcXwM2);
        }
        this.pesPayloadReader.eyd3OXAZgV(4, this.timeUs);
        this.pesPayloadReader.Wja3o2vx62(oooOOOo);
        this.pesPayloadReader.DxDJysLV5r(false);
    }

    public final void Wja3o2vx62() {
        this.seenFirstDts = false;
        this.pesPayloadReader.seek();
    }
}
