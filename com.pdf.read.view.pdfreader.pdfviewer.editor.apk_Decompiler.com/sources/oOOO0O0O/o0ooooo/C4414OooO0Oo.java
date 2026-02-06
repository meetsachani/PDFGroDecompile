package oOOO0O0O.o0OOoOo;

import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.PsExtractor;
import java.util.Arrays;
import oOOO0O0O.o0Oo0Oo.C4632OooOOOo;

/* renamed from: oOOO0O0O.o0OOoOo.OooO0Oo  reason: case insensitive filesystem */
public final class C4414OooO0Oo {
    private static final byte[] START_CODE = {0, 0, 1};
    private static final int STATE_EXPECT_VIDEO_OBJECT_LAYER_START = 3;
    private static final int STATE_EXPECT_VIDEO_OBJECT_START = 2;
    private static final int STATE_EXPECT_VISUAL_OBJECT_START = 1;
    private static final int STATE_SKIP_TO_VISUAL_OBJECT_SEQUENCE_START = 0;
    private static final int STATE_WAIT_FOR_VOP_START = 4;
    public int HISPj7KHQ7;
    public int Wja3o2vx62;
    public byte[] eyd3OXAZgV;
    private boolean isFilling;
    private int state;

    public final void HISPj7KHQ7(byte[] bArr, int i, int i2) {
        if (this.isFilling) {
            int i3 = i2 - i;
            byte[] bArr2 = this.eyd3OXAZgV;
            int length = bArr2.length;
            int i4 = this.HISPj7KHQ7;
            if (length < i4 + i3) {
                this.eyd3OXAZgV = Arrays.copyOf(bArr2, (i4 + i3) * 2);
            }
            System.arraycopy(bArr, i, this.eyd3OXAZgV, this.HISPj7KHQ7, i3);
            this.HISPj7KHQ7 += i3;
        }
    }

    public final boolean Wja3o2vx62(int i, int i2) {
        int i3 = this.state;
        if (i3 != 0) {
            if (i3 != 1) {
                if (i3 != 2) {
                    if (i3 != 3) {
                        if (i3 != 4) {
                            throw new IllegalStateException();
                        } else if (i == 179 || i == 181) {
                            this.HISPj7KHQ7 -= i2;
                            this.isFilling = false;
                            return true;
                        }
                    } else if ((i & PsExtractor.VIDEO_STREAM_MASK) != 32) {
                        C4632OooOOOo.R7N8DF4OVS("H263Reader", "Unexpected start code value");
                        eyd3OXAZgV();
                    } else {
                        this.Wja3o2vx62 = this.HISPj7KHQ7;
                        this.state = 4;
                    }
                } else if (i > 31) {
                    C4632OooOOOo.R7N8DF4OVS("H263Reader", "Unexpected start code value");
                    eyd3OXAZgV();
                } else {
                    this.state = 3;
                }
            } else if (i != 181) {
                C4632OooOOOo.R7N8DF4OVS("H263Reader", "Unexpected start code value");
                eyd3OXAZgV();
            } else {
                this.state = 2;
            }
        } else if (i == 176) {
            this.state = 1;
            this.isFilling = true;
        }
        byte[] bArr = START_CODE;
        HISPj7KHQ7(bArr, 0, bArr.length);
        return false;
    }

    public final void eyd3OXAZgV() {
        this.isFilling = false;
        this.HISPj7KHQ7 = 0;
        this.state = 0;
    }
}
