package oOOO0O0O.o0OOoOo;

import com.mbridge.msdk.playercommon.exoplayer2.C;
import oOOO0O0O.o0OOo0oO.C4330OooOo;
import oOOO0O0O.o0OOo0oO.C4336OooOoO0;

/* renamed from: oOOO0O0O.o0OOoOo.OooO0o0  reason: case insensitive filesystem */
public final class C4416OooO0o0 {
    private static final int OFFSET_VOP_CODING_TYPE = 1;
    private static final int VOP_CODING_TYPE_INTRA = 0;
    private boolean lookingForVopCodingType;
    private final C4336OooOoO0 output;
    private boolean readingSample;
    private boolean sampleIsKeyframe;
    private long samplePosition;
    private long sampleTimeUs;
    private int startCodeValue;
    private int vopBytesRead;

    public C4416OooO0o0(C4336OooOoO0 oooOoO0) {
        this.output = oooOoO0;
    }

    public final void DxDJysLV5r() {
        this.readingSample = false;
        this.lookingForVopCodingType = false;
        this.sampleIsKeyframe = false;
        this.startCodeValue = -1;
    }

    public final void HISPj7KHQ7(byte[] bArr, int i, int i2) {
        if (this.lookingForVopCodingType) {
            int i3 = this.vopBytesRead;
            int i4 = (i + 1) - i3;
            if (i4 < i2) {
                this.sampleIsKeyframe = ((bArr[i4] & 192) >> 6) == 0;
                this.lookingForVopCodingType = false;
                return;
            }
            this.vopBytesRead = (i2 - i) + i3;
        }
    }

    public final void Wja3o2vx62(long j, int i, boolean z) {
        if (this.startCodeValue == 182 && z && this.readingSample) {
            long j2 = this.sampleTimeUs;
            if (j2 != C.TIME_UNSET) {
                int i2 = (int) (j - this.samplePosition);
                this.output.HISPj7KHQ7(j2, this.sampleIsKeyframe ? 1 : 0, i2, i, (C4330OooOo) null);
            }
        }
        if (this.startCodeValue != 179) {
            this.samplePosition = j;
        }
    }

    public final void eyd3OXAZgV(int i, long j) {
        this.startCodeValue = i;
        this.sampleIsKeyframe = false;
        boolean z = true;
        this.readingSample = i == 182 || i == 179;
        if (i != 182) {
            z = false;
        }
        this.lookingForVopCodingType = z;
        this.vopBytesRead = 0;
        this.sampleTimeUs = j;
    }
}
