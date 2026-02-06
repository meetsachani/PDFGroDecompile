package oOOO0O0O.o00OOO;

import com.mbridge.msdk.playercommon.exoplayer2.C;
import oOOO0O0O.o00O0OoO.C2199Oooo;
import oOOO0O0O.o00O0OoO.C2210OoooO00;

public final class OooOO0O {
    private static final int FIRST_SLICE_FLAG_OFFSET = 2;
    private boolean isFirstPrefixNalUnit;
    private boolean isFirstSlice;
    private boolean lookingForFirstSliceFlag;
    private int nalUnitBytesRead;
    private boolean nalUnitHasKeyframeData;
    private long nalUnitPosition;
    private long nalUnitTimeUs;
    private final C2210OoooO00 output;
    private boolean readingPrefix;
    private boolean readingSample;
    private boolean sampleIsKeyframe;
    private long samplePosition;
    private long sampleTimeUs;

    public OooOO0O(C2210OoooO00 ooooO00) {
        this.output = ooooO00;
    }

    public final void BsUTWEAMAI() {
        this.lookingForFirstSliceFlag = false;
        this.isFirstSlice = false;
        this.isFirstPrefixNalUnit = false;
        this.readingSample = false;
        this.readingPrefix = false;
    }

    public final void DxDJysLV5r(byte[] bArr, int i, int i2) {
        if (this.lookingForFirstSliceFlag) {
            int i3 = this.nalUnitBytesRead;
            int i4 = (i + 2) - i3;
            if (i4 < i2) {
                this.isFirstSlice = (bArr[i4] & 128) != 0;
                this.lookingForFirstSliceFlag = false;
                return;
            }
            this.nalUnitBytesRead = (i2 - i) + i3;
        }
    }

    public final void HISPj7KHQ7(long j) {
        this.sampleIsKeyframe = this.nalUnitHasKeyframeData;
        eyd3OXAZgV((int) (j - this.nalUnitPosition));
        this.samplePosition = this.nalUnitPosition;
        this.nalUnitPosition = j;
        eyd3OXAZgV(0);
        this.readingSample = false;
    }

    public final void R7N8DF4OVS(long j, int i, int i2, long j2, boolean z) {
        boolean z2 = false;
        this.isFirstSlice = false;
        this.isFirstPrefixNalUnit = false;
        this.nalUnitTimeUs = j2;
        this.nalUnitBytesRead = 0;
        this.nalUnitPosition = j;
        if (i2 >= 32 && i2 != 40) {
            if (this.readingSample && !this.readingPrefix) {
                if (z) {
                    eyd3OXAZgV(i);
                }
                this.readingSample = false;
            }
            if ((32 <= i2 && i2 <= 35) || i2 == 39) {
                this.isFirstPrefixNalUnit = !this.readingPrefix;
                this.readingPrefix = true;
            }
        }
        boolean z3 = i2 >= 16 && i2 <= 21;
        this.nalUnitHasKeyframeData = z3;
        if (z3 || i2 <= 9) {
            z2 = true;
        }
        this.lookingForFirstSliceFlag = z2;
    }

    public final void Wja3o2vx62(long j, int i, boolean z) {
        if (this.readingPrefix && this.isFirstSlice) {
            this.sampleIsKeyframe = this.nalUnitHasKeyframeData;
            this.readingPrefix = false;
        } else if (this.isFirstPrefixNalUnit || this.isFirstSlice) {
            if (z && this.readingSample) {
                eyd3OXAZgV(i + ((int) (j - this.nalUnitPosition)));
            }
            this.samplePosition = this.nalUnitPosition;
            this.sampleTimeUs = this.nalUnitTimeUs;
            this.sampleIsKeyframe = this.nalUnitHasKeyframeData;
            this.readingSample = true;
        }
    }

    public final void eyd3OXAZgV(int i) {
        long j = this.sampleTimeUs;
        if (j != C.TIME_UNSET) {
            boolean z = this.sampleIsKeyframe;
            this.output.HISPj7KHQ7(j, z ? 1 : 0, (int) (this.nalUnitPosition - this.samplePosition), i, (C2199Oooo) null);
        }
    }
}
