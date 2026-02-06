package oOOO0O0O.o00OO0O;

import oOOO0O0O.o00O00O.C1913OooOOOo;
import oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7;

public final class DxDJysLV5r {
    public long DxDJysLV5r;
    public final int HISPj7KHQ7;
    public int Wja3o2vx62;
    private final C1913OooOOOo chunkOffsets;
    private final boolean chunkOffsetsAreLongs;
    public int eyd3OXAZgV;
    private int nextSamplesPerChunkChangeIndex;
    private int remainingSamplesPerChunkChanges;
    private final C1913OooOOOo stsc;

    public DxDJysLV5r(C1913OooOOOo oooOOOo, C1913OooOOOo oooOOOo2, boolean z) {
        this.stsc = oooOOOo;
        this.chunkOffsets = oooOOOo2;
        this.chunkOffsetsAreLongs = z;
        oooOOOo2.OooOooO(12);
        this.HISPj7KHQ7 = oooOOOo2.OooOo0O();
        oooOOOo.OooOooO(12);
        this.remainingSamplesPerChunkChanges = oooOOOo.OooOo0O();
        C8275HISPj7KHQ7.OooO0oO("first_chunk must be 1", oooOOOo.OooO0OO() != 1 ? false : true);
        this.Wja3o2vx62 = -1;
    }

    public final boolean HISPj7KHQ7() {
        int i = this.Wja3o2vx62 + 1;
        this.Wja3o2vx62 = i;
        if (i == this.HISPj7KHQ7) {
            return false;
        }
        this.DxDJysLV5r = this.chunkOffsetsAreLongs ? this.chunkOffsets.OooOo0o() : this.chunkOffsets.OooOo00();
        if (this.Wja3o2vx62 == this.nextSamplesPerChunkChangeIndex) {
            this.eyd3OXAZgV = this.stsc.OooOo0O();
            this.stsc.OooOooo(4);
            int i2 = this.remainingSamplesPerChunkChanges - 1;
            this.remainingSamplesPerChunkChanges = i2;
            this.nextSamplesPerChunkChangeIndex = i2 > 0 ? this.stsc.OooOo0O() - 1 : -1;
        }
        return true;
    }
}
