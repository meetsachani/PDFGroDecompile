package oOOO0O0O.o00O0OoO;

import com.inmobi.commons.core.configs.AdConfig;
import oOOO0O0O.oO0oOO0O.C8253OooO0Oo;

/* renamed from: oOOO0O0O.o00O0OoO.OoooO0  reason: case insensitive filesystem */
public final class C2209OoooO0 {
    private int chunkFlags;
    private int chunkOffset;
    private int chunkSampleCount;
    private int chunkSize;
    private long chunkTimeUs;
    private boolean foundSyncframe;
    private final byte[] syncframePrefix = new byte[10];

    public final void DxDJysLV5r(C2187OooOOo0 oooOOo0) {
        if (!this.foundSyncframe) {
            int i = 0;
            oooOOo0.peekFully(this.syncframePrefix, 0, 10);
            oooOOo0.resetPeekPosition();
            byte[] bArr = this.syncframePrefix;
            if (bArr[4] == -8 && bArr[5] == 114 && bArr[6] == 111) {
                byte b2 = bArr[7];
                if ((b2 & 254) == 186) {
                    i = 40 << ((bArr[(b2 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) == 187 ? (char) 9 : 8] >> 4) & 7);
                }
            }
            if (i != 0) {
                this.foundSyncframe = true;
            }
        }
    }

    public final void HISPj7KHQ7(C2210OoooO00 ooooO00, C2199Oooo oooo) {
        if (this.chunkSampleCount > 0) {
            ooooO00.HISPj7KHQ7(this.chunkTimeUs, this.chunkFlags, this.chunkSize, this.chunkOffset, oooo);
            this.chunkSampleCount = 0;
        }
    }

    public final void Wja3o2vx62() {
        this.foundSyncframe = false;
        this.chunkSampleCount = 0;
    }

    public final void eyd3OXAZgV(C2210OoooO00 ooooO00, long j, int i, int i2, int i3, C2199Oooo oooo) {
        C8253OooO0Oo.OooOOO(this.chunkOffset <= i2 + i3, "TrueHD chunk samples must be contiguous in the sample queue.");
        if (this.foundSyncframe) {
            int i4 = this.chunkSampleCount;
            int i5 = i4 + 1;
            this.chunkSampleCount = i5;
            if (i4 == 0) {
                this.chunkTimeUs = j;
                this.chunkFlags = i;
                this.chunkSize = 0;
            }
            this.chunkSize += i2;
            this.chunkOffset = i3;
            if (i5 >= 16) {
                HISPj7KHQ7(ooooO00, oooo);
            }
        }
    }
}
