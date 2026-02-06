package oOOO0O0O.o0OOoOOO;

import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import oOOO0O0O.o0Oo0Oo.C4643OooOoo0;

/* renamed from: oOOO0O0O.o0OOoOOO.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C4406eyd3OXAZgV {
    public long DxDJysLV5r;
    public final int HISPj7KHQ7;
    public int Wja3o2vx62;
    private final C4643OooOoo0 chunkOffsets;
    private final boolean chunkOffsetsAreLongs;
    public int eyd3OXAZgV;
    private int nextSamplesPerChunkChangeIndex;
    private int remainingSamplesPerChunkChanges;
    private final C4643OooOoo0 stsc;

    public C4406eyd3OXAZgV(C4643OooOoo0 oooOoo0, C4643OooOoo0 oooOoo02, boolean z) {
        this.stsc = oooOoo0;
        this.chunkOffsets = oooOoo02;
        this.chunkOffsetsAreLongs = z;
        oooOoo02.OooOoOO(12);
        this.HISPj7KHQ7 = oooOoo02.OooOo00();
        oooOoo0.OooOoOO(12);
        this.remainingSamplesPerChunkChanges = oooOoo0.OooOo00();
        C6887OooO0oo.OooOO0o("first_chunk must be 1", oooOoo0.OooO00o() != 1 ? false : true);
        this.Wja3o2vx62 = -1;
    }

    public final boolean HISPj7KHQ7() {
        int i = this.Wja3o2vx62 + 1;
        this.Wja3o2vx62 = i;
        if (i == this.HISPj7KHQ7) {
            return false;
        }
        this.DxDJysLV5r = this.chunkOffsetsAreLongs ? this.chunkOffsets.OooOo0() : this.chunkOffsets.OooOOo();
        if (this.Wja3o2vx62 == this.nextSamplesPerChunkChangeIndex) {
            this.eyd3OXAZgV = this.stsc.OooOo00();
            this.stsc.OooOoo0(4);
            int i2 = this.remainingSamplesPerChunkChanges - 1;
            this.remainingSamplesPerChunkChanges = i2;
            this.nextSamplesPerChunkChangeIndex = i2 > 0 ? this.stsc.OooOo00() - 1 : -1;
        }
        return true;
    }
}
