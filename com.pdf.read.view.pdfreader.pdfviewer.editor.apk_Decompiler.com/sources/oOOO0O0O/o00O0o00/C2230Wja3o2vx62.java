package oOOO0O0O.o00O0o00;

import oOOO0O0O.o00O0OoO.C2203Oooo0OO;
import oOOO0O0O.o00O0OoO.Oooo0;

/* renamed from: oOOO0O0O.o00O0o00.Wja3o2vx62  reason: case insensitive filesystem */
public final class C2230Wja3o2vx62 implements C2203Oooo0OO {
    public final /* synthetic */ C2224DxDJysLV5r HISPj7KHQ7;
    private final long durationUs;

    public C2230Wja3o2vx62(C2224DxDJysLV5r dxDJysLV5r, long j) {
        this.HISPj7KHQ7 = dxDJysLV5r;
        this.durationUs = j;
    }

    public final long getDurationUs() {
        return this.durationUs;
    }

    public final Oooo0 getSeekPoints(long j) {
        C2224DxDJysLV5r dxDJysLV5r = this.HISPj7KHQ7;
        Oooo0 DxDJysLV5r = dxDJysLV5r.chunkReaders[0].DxDJysLV5r(j);
        for (int i = 1; i < dxDJysLV5r.chunkReaders.length; i++) {
            Oooo0 DxDJysLV5r2 = dxDJysLV5r.chunkReaders[i].DxDJysLV5r(j);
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
