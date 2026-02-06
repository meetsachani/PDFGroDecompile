package oOOO0O0O.o00OO0OO;

import oOOO0O0O.o00O00O.C1919OooOo0o;
import oOOO0O0O.o00O0OoO.C2187OooOOo0;
import oOOO0O0O.o00O0OoO.C2190OooOo0O;
import oOOO0O0O.o00O0OoO.C2191OooOo0o;
import oOOO0O0O.o00O0OoO.C2203Oooo0OO;
import oOOO0O0O.o00O0OoO.OooOo;
import oOOO0O0O.oO0oOO0O.C8253OooO0Oo;

public final class eyd3OXAZgV implements SJowARcXwM {
    private long firstFrameOffset = -1;
    private long pendingSeekGranule = -1;
    private C2191OooOo0o seekTable;
    private OooOo streamMetadata;

    public eyd3OXAZgV(OooOo oooOo, C2191OooOo0o oooOo0o) {
        this.streamMetadata = oooOo;
        this.seekTable = oooOo0o;
    }

    public final void HISPj7KHQ7(long j) {
        this.firstFrameOffset = j;
    }

    public final long OyIbF7L6XB(C2187OooOOo0 oooOOo0) {
        long j = this.pendingSeekGranule;
        if (j < 0) {
            return -1;
        }
        long j2 = -(j + 2);
        this.pendingSeekGranule = -1;
        return j2;
    }

    public final C2203Oooo0OO createSeekMap() {
        C8253OooO0Oo.OooOOO0(this.firstFrameOffset != -1);
        return new C2190OooOo0O(this.streamMetadata, this.firstFrameOffset);
    }

    public final void startSeek(long j) {
        long[] jArr = this.seekTable.HISPj7KHQ7;
        this.pendingSeekGranule = jArr[C1919OooOo0o.BsUTWEAMAI(jArr, j, true)];
    }
}
