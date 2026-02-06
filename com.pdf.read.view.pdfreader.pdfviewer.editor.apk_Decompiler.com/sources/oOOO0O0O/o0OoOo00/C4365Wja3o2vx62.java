package oOOO0O0O.o0OOoO00;

import oOOO0O0O.o0OOo0oO.C4332OooOo00;
import oOOO0O0O.o0OOo0oO.C4333OooOo0O;

/* renamed from: oOOO0O0O.o0OOoO00.Wja3o2vx62  reason: case insensitive filesystem */
public final class C4365Wja3o2vx62 implements C4333OooOo0O {
    public final /* synthetic */ C4360DxDJysLV5r HISPj7KHQ7;
    private final long durationUs;

    public C4365Wja3o2vx62(C4360DxDJysLV5r dxDJysLV5r, long j) {
        this.HISPj7KHQ7 = dxDJysLV5r;
        this.durationUs = j;
    }

    public final long getDurationUs() {
        return this.durationUs;
    }

    public final C4332OooOo00 getSeekPoints(long j) {
        C4360DxDJysLV5r dxDJysLV5r = this.HISPj7KHQ7;
        C4332OooOo00 DxDJysLV5r = dxDJysLV5r.chunkReaders[0].DxDJysLV5r(j);
        for (int i = 1; i < dxDJysLV5r.chunkReaders.length; i++) {
            C4332OooOo00 DxDJysLV5r2 = dxDJysLV5r.chunkReaders[i].DxDJysLV5r(j);
            if (DxDJysLV5r2.HISPj7KHQ7.Wja3o2vx62 < DxDJysLV5r.HISPj7KHQ7.Wja3o2vx62) {
                DxDJysLV5r = DxDJysLV5r2;
            }
        }
        return DxDJysLV5r;
    }

    public final boolean isSeekable() {
        return true;
    }
}
