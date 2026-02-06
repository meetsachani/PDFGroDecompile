package oOOO0O0O.o0OOoOo0;

import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.o0OOo0oO.C4318OooO0oO;
import oOOO0O0O.o0OOo0oO.C4322OooOO0o;
import oOOO0O0O.o0OOo0oO.C4323OooOOO;
import oOOO0O0O.o0OOo0oO.C4324OooOOO0;
import oOOO0O0O.o0OOo0oO.C4333OooOo0O;
import oOOO0O0O.o0Oo0Oo.C4650Oooo0o0;

/* renamed from: oOOO0O0O.o0OOoOo0.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C4465eyd3OXAZgV implements C4462SJowARcXwM {
    private long firstFrameOffset = -1;
    private long pendingSeekGranule = -1;
    private C4324OooOOO0 seekTable;
    private C4323OooOOO streamMetadata;

    public C4465eyd3OXAZgV(C4323OooOOO oooOOO, C4324OooOOO0 oooOOO0) {
        this.streamMetadata = oooOOO;
        this.seekTable = oooOOO0;
    }

    public final void HISPj7KHQ7(long j) {
        this.firstFrameOffset = j;
    }

    public final long SJowARcXwM(C4318OooO0oO oooO0oO) {
        long j = this.pendingSeekGranule;
        if (j < 0) {
            return -1;
        }
        long j2 = -(j + 2);
        this.pendingSeekGranule = -1;
        return j2;
    }

    public final C4333OooOo0O createSeekMap() {
        C3607eyd3OXAZgV.OooO0Oo(this.firstFrameOffset != -1);
        return new C4322OooOO0o(this.streamMetadata, this.firstFrameOffset);
    }

    public final void startSeek(long j) {
        long[] jArr = this.seekTable.HISPj7KHQ7;
        this.pendingSeekGranule = jArr[C4650Oooo0o0.R7N8DF4OVS(jArr, j, true)];
    }
}
