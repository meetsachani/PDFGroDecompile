package oOOO0O0O.o0OOoOo;

import oOOO0O0O.o0Oo0Oo.C4641OooOoOO;
import oOOO0O0O.o0Oo0Oo.C4643OooOoo0;
import oOOO0O0O.o0Oo0Oo.C4649Oooo0OO;

/* renamed from: oOOO0O0O.o0OOoOo.OooOo0O  reason: case insensitive filesystem */
public final class C4432OooOo0O {
    private static final int PES_SCRATCH_SIZE = 64;
    private boolean dtsFlag;
    private int extendedHeaderLength;
    private final C4411OooO00o pesPayloadReader;
    private final C4641OooOoOO pesScratch = new C4641OooOoOO(new byte[64], 64);
    private boolean ptsFlag;
    private boolean seenFirstDts;
    private long timeUs;
    private final C4649Oooo0OO timestampAdjuster;

    public C4432OooOo0O(C4411OooO00o oooO00o, C4649Oooo0OO oooo0OO) {
        this.pesPayloadReader = oooO00o;
        this.timestampAdjuster = oooo0OO;
    }

    public final void HISPj7KHQ7(C4643OooOoo0 oooOoo0) {
        oooOoo0.OyIbF7L6XB(this.pesScratch.HISPj7KHQ7, 0, 3);
        this.pesScratch.OooO0OO(0);
        this.pesScratch.OooO0o0(8);
        this.ptsFlag = this.pesScratch.cWbN6pumKk();
        this.dtsFlag = this.pesScratch.cWbN6pumKk();
        this.pesScratch.OooO0o0(6);
        int SJowARcXwM = this.pesScratch.SJowARcXwM(8);
        this.extendedHeaderLength = SJowARcXwM;
        oooOoo0.OyIbF7L6XB(this.pesScratch.HISPj7KHQ7, 0, SJowARcXwM);
        this.pesScratch.OooO0OO(0);
        this.timeUs = 0;
        if (this.ptsFlag) {
            this.pesScratch.OooO0o0(4);
            this.pesScratch.OooO0o0(1);
            this.pesScratch.OooO0o0(1);
            long SJowARcXwM2 = (((long) this.pesScratch.SJowARcXwM(3)) << 30) | ((long) (this.pesScratch.SJowARcXwM(15) << 15)) | ((long) this.pesScratch.SJowARcXwM(15));
            this.pesScratch.OooO0o0(1);
            if (!this.seenFirstDts && this.dtsFlag) {
                this.pesScratch.OooO0o0(4);
                this.pesScratch.OooO0o0(1);
                this.pesScratch.OooO0o0(1);
                this.pesScratch.OooO0o0(1);
                this.timestampAdjuster.Wja3o2vx62((((long) this.pesScratch.SJowARcXwM(3)) << 30) | ((long) (this.pesScratch.SJowARcXwM(15) << 15)) | ((long) this.pesScratch.SJowARcXwM(15)));
                this.seenFirstDts = true;
            }
            this.timeUs = this.timestampAdjuster.Wja3o2vx62(SJowARcXwM2);
        }
        this.pesPayloadReader.eyd3OXAZgV(4, this.timeUs);
        this.pesPayloadReader.HISPj7KHQ7(oooOoo0);
        this.pesPayloadReader.packetFinished();
    }

    public final void Wja3o2vx62() {
        this.seenFirstDts = false;
        this.pesPayloadReader.seek();
    }
}
