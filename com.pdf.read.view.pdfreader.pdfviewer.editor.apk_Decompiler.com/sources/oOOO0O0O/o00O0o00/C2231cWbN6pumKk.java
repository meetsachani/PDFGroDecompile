package oOOO0O0O.o00O0o00;

import java.util.Arrays;
import oOOO0O0O.o00O00O.C1919OooOo0o;
import oOOO0O0O.o00O0OoO.C2187OooOOo0;
import oOOO0O0O.o00O0OoO.C2199Oooo;
import oOOO0O0O.o00O0OoO.C2205Oooo0o0;
import oOOO0O0O.o00O0OoO.C2210OoooO00;
import oOOO0O0O.o00O0OoO.Oooo0;
import oOOO0O0O.oO0oOO0O.C8253OooO0Oo;

/* renamed from: oOOO0O0O.o00O0o00.cWbN6pumKk  reason: case insensitive filesystem */
public final class C2231cWbN6pumKk {
    private static final int CHUNK_TYPE_AUDIO = 1651965952;
    private static final int CHUNK_TYPE_VIDEO_COMPRESSED = 1667497984;
    private static final int CHUNK_TYPE_VIDEO_UNCOMPRESSED = 1650720768;
    private static final int INITIAL_INDEX_SIZE = 512;
    public final C2210OoooO00 HISPj7KHQ7;
    private final int alternativeChunkId;
    private int bytesRemainingInCurrentChunk;
    private final int chunkId;
    private int currentChunkIndex;
    private int currentChunkSize;
    private final long durationUs;
    private int indexChunkCount;
    private int indexSize;
    private int[] keyFrameIndices;
    private long[] keyFrameOffsets;
    private final int streamHeaderChunkCount;

    public C2231cWbN6pumKk(int i, int i2, long j, int i3, C2210OoooO00 ooooO00) {
        boolean z = true;
        if (!(i2 == 1 || i2 == 2)) {
            z = false;
        }
        C8253OooO0Oo.OooO0oo(z);
        this.durationUs = j;
        this.streamHeaderChunkCount = i3;
        this.HISPj7KHQ7 = ooooO00;
        int i4 = (((i % 10) + 48) << 8) | ((i / 10) + 48);
        this.chunkId = (i2 == 2 ? CHUNK_TYPE_VIDEO_COMPRESSED : CHUNK_TYPE_AUDIO) | i4;
        this.alternativeChunkId = i2 == 2 ? i4 | CHUNK_TYPE_VIDEO_UNCOMPRESSED : -1;
        this.keyFrameOffsets = new long[512];
        this.keyFrameIndices = new int[512];
    }

    public final boolean BsUTWEAMAI(int i) {
        return this.chunkId == i || this.alternativeChunkId == i;
    }

    public final Oooo0 DxDJysLV5r(long j) {
        int i = (int) (j / ((this.durationUs * ((long) 1)) / ((long) this.streamHeaderChunkCount)));
        int DxDJysLV5r = C1919OooOo0o.DxDJysLV5r(this.keyFrameIndices, i, true, true);
        if (this.keyFrameIndices[DxDJysLV5r] == i) {
            C2205Oooo0o0 eyd3OXAZgV = eyd3OXAZgV(DxDJysLV5r);
            return new Oooo0(eyd3OXAZgV, eyd3OXAZgV);
        }
        C2205Oooo0o0 eyd3OXAZgV2 = eyd3OXAZgV(DxDJysLV5r);
        int i2 = DxDJysLV5r + 1;
        return i2 < this.keyFrameOffsets.length ? new Oooo0(eyd3OXAZgV2, eyd3OXAZgV(i2)) : new Oooo0(eyd3OXAZgV2, eyd3OXAZgV2);
    }

    public final void HISPj7KHQ7(long j) {
        if (this.indexSize == this.keyFrameIndices.length) {
            long[] jArr = this.keyFrameOffsets;
            this.keyFrameOffsets = Arrays.copyOf(jArr, (jArr.length * 3) / 2);
            int[] iArr = this.keyFrameIndices;
            this.keyFrameIndices = Arrays.copyOf(iArr, (iArr.length * 3) / 2);
        }
        long[] jArr2 = this.keyFrameOffsets;
        int i = this.indexSize;
        jArr2[i] = j;
        this.keyFrameIndices[i] = this.indexChunkCount;
        this.indexSize = i + 1;
    }

    public final void OyIbF7L6XB(long j) {
        if (this.indexSize == 0) {
            this.currentChunkIndex = 0;
            return;
        }
        this.currentChunkIndex = this.keyFrameIndices[C1919OooOo0o.BsUTWEAMAI(this.keyFrameOffsets, j, true)];
    }

    public final void R7N8DF4OVS() {
        this.indexChunkCount++;
    }

    public final void SJowARcXwM(int i) {
        this.currentChunkSize = i;
        this.bytesRemainingInCurrentChunk = i;
    }

    public final void Wja3o2vx62() {
        this.keyFrameOffsets = Arrays.copyOf(this.keyFrameOffsets, this.indexSize);
        this.keyFrameIndices = Arrays.copyOf(this.keyFrameIndices, this.indexSize);
    }

    public final boolean cWbN6pumKk(C2187OooOOo0 oooOOo0) {
        int i = this.bytesRemainingInCurrentChunk;
        int DxDJysLV5r = i - this.HISPj7KHQ7.DxDJysLV5r(oooOOo0, i, false);
        this.bytesRemainingInCurrentChunk = DxDJysLV5r;
        boolean z = DxDJysLV5r == 0;
        if (z) {
            if (this.currentChunkSize > 0) {
                int i2 = this.currentChunkIndex;
                this.HISPj7KHQ7.HISPj7KHQ7((this.durationUs * ((long) i2)) / ((long) this.streamHeaderChunkCount), Arrays.binarySearch(this.keyFrameIndices, i2) >= 0 ? 1 : 0, this.currentChunkSize, 0, (C2199Oooo) null);
            }
            this.currentChunkIndex++;
        }
        return z;
    }

    public final C2205Oooo0o0 eyd3OXAZgV(int i) {
        return new C2205Oooo0o0(((this.durationUs * ((long) 1)) / ((long) this.streamHeaderChunkCount)) * ((long) this.keyFrameIndices[i]), this.keyFrameOffsets[i]);
    }
}
