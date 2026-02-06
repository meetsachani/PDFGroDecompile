package oOOO0O0O.o0OOoO00;

import java.util.Arrays;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.o0OOo0oO.C4318OooO0oO;
import oOOO0O0O.o0OOo0oO.C4330OooOo;
import oOOO0O0O.o0OOo0oO.C4332OooOo00;
import oOOO0O0O.o0OOo0oO.C4334OooOo0o;
import oOOO0O0O.o0OOo0oO.C4336OooOoO0;
import oOOO0O0O.o0Oo0Oo.C4650Oooo0o0;

/* renamed from: oOOO0O0O.o0OOoO00.cWbN6pumKk  reason: case insensitive filesystem */
public final class C4366cWbN6pumKk {
    private static final int CHUNK_TYPE_AUDIO = 1651965952;
    private static final int CHUNK_TYPE_VIDEO_COMPRESSED = 1667497984;
    private static final int CHUNK_TYPE_VIDEO_UNCOMPRESSED = 1650720768;
    private static final int INITIAL_INDEX_SIZE = 512;
    public final C4336OooOoO0 HISPj7KHQ7;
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

    public C4366cWbN6pumKk(int i, int i2, long j, int i3, C4336OooOoO0 oooOoO0) {
        boolean z = true;
        if (!(i2 == 1 || i2 == 2)) {
            z = false;
        }
        C3607eyd3OXAZgV.OooO00o(z);
        this.durationUs = j;
        this.streamHeaderChunkCount = i3;
        this.HISPj7KHQ7 = oooOoO0;
        int i4 = (((i % 10) + 48) << 8) | ((i / 10) + 48);
        this.chunkId = (i2 == 2 ? CHUNK_TYPE_VIDEO_COMPRESSED : CHUNK_TYPE_AUDIO) | i4;
        this.alternativeChunkId = i2 == 2 ? i4 | CHUNK_TYPE_VIDEO_UNCOMPRESSED : -1;
        this.keyFrameOffsets = new long[512];
        this.keyFrameIndices = new int[512];
    }

    public final boolean BsUTWEAMAI(int i) {
        return this.chunkId == i || this.alternativeChunkId == i;
    }

    public final C4332OooOo00 DxDJysLV5r(long j) {
        int i = (int) (j / ((this.durationUs * ((long) 1)) / ((long) this.streamHeaderChunkCount)));
        int BsUTWEAMAI = C4650Oooo0o0.BsUTWEAMAI(this.keyFrameIndices, i, true, true);
        if (this.keyFrameIndices[BsUTWEAMAI] == i) {
            C4334OooOo0o eyd3OXAZgV = eyd3OXAZgV(BsUTWEAMAI);
            return new C4332OooOo00(eyd3OXAZgV, eyd3OXAZgV);
        }
        C4334OooOo0o eyd3OXAZgV2 = eyd3OXAZgV(BsUTWEAMAI);
        int i2 = BsUTWEAMAI + 1;
        return i2 < this.keyFrameOffsets.length ? new C4332OooOo00(eyd3OXAZgV2, eyd3OXAZgV(i2)) : new C4332OooOo00(eyd3OXAZgV2, eyd3OXAZgV2);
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
        this.currentChunkIndex = this.keyFrameIndices[C4650Oooo0o0.R7N8DF4OVS(this.keyFrameOffsets, j, true)];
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

    public final boolean cWbN6pumKk(C4318OooO0oO oooO0oO) {
        int i = this.bytesRemainingInCurrentChunk;
        int eyd3OXAZgV = i - this.HISPj7KHQ7.eyd3OXAZgV(oooO0oO, i, false);
        this.bytesRemainingInCurrentChunk = eyd3OXAZgV;
        boolean z = eyd3OXAZgV == 0;
        if (z) {
            if (this.currentChunkSize > 0) {
                int i2 = this.currentChunkIndex;
                this.HISPj7KHQ7.HISPj7KHQ7((this.durationUs * ((long) i2)) / ((long) this.streamHeaderChunkCount), Arrays.binarySearch(this.keyFrameIndices, i2) >= 0 ? 1 : 0, this.currentChunkSize, 0, (C4330OooOo) null);
            }
            this.currentChunkIndex++;
        }
        return z;
    }

    public final C4334OooOo0o eyd3OXAZgV(int i) {
        return new C4334OooOo0o(((this.durationUs * ((long) 1)) / ((long) this.streamHeaderChunkCount)) * ((long) this.keyFrameIndices[i]), this.keyFrameOffsets[i]);
    }
}
