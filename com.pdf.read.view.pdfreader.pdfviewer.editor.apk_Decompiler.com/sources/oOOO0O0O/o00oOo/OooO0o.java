package oOOO0O0O.o00OOO;

import com.mbridge.msdk.playercommon.exoplayer2.C;
import oOOO0O0O.o00O0OoO.C2199Oooo;
import oOOO0O0O.o00O0OoO.C2210OoooO00;
import oOOO0O0O.oO0oOO0O.C8253OooO0Oo;

public final class OooO0o {
    private static final int OFFSET_VOP_CODING_TYPE = 1;
    private static final int VOP_CODING_TYPE_INTRA = 0;
    private boolean lookingForVopCodingType;
    private final C2210OoooO00 output;
    private boolean readingSample;
    private boolean sampleIsKeyframe;
    private long samplePosition;
    private long sampleTimeUs;
    private int startCodeValue;
    private int vopBytesRead;

    public OooO0o(C2210OoooO00 ooooO00) {
        this.output = ooooO00;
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
        C8253OooO0Oo.OooOOO0(this.sampleTimeUs != C.TIME_UNSET);
        if (this.startCodeValue == 182 && z && this.readingSample) {
            this.output.HISPj7KHQ7(this.sampleTimeUs, this.sampleIsKeyframe ? 1 : 0, (int) (j - this.samplePosition), i, (C2199Oooo) null);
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
