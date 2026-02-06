package oOOO0O0O.o0OOoOo;

import com.mbridge.msdk.playercommon.exoplayer2.C;
import oOOO0O0O.o0OOo0oO.C4330OooOo;
import oOOO0O0O.o0OOo0oO.C4336OooOoO0;

/* renamed from: oOOO0O0O.o0OOoOo.OooOO0  reason: case insensitive filesystem */
public final class C4419OooOO0 {
    private static final int FIRST_SLICE_FLAG_OFFSET = 2;
    private boolean isFirstPrefixNalUnit;
    private boolean isFirstSlice;
    private boolean lookingForFirstSliceFlag;
    private int nalUnitBytesRead;
    private boolean nalUnitHasKeyframeData;
    private long nalUnitPosition;
    private long nalUnitTimeUs;
    private final C4336OooOoO0 output;
    private boolean readingPrefix;
    private boolean readingSample;
    private boolean sampleIsKeyframe;
    private long samplePosition;
    private long sampleTimeUs;

    public C4419OooOO0(C4336OooOoO0 oooOoO0) {
        this.output = oooOoO0;
    }

    public final void DxDJysLV5r(long j, int i, int i2, long j2, boolean z) {
        long j3 = j;
        int i3 = i2;
        boolean z2 = false;
        this.isFirstSlice = false;
        this.isFirstPrefixNalUnit = false;
        this.nalUnitTimeUs = j2;
        this.nalUnitBytesRead = 0;
        this.nalUnitPosition = j3;
        if (i3 >= 32 && i3 != 40) {
            if (this.readingSample && !this.readingPrefix) {
                if (z) {
                    long j4 = this.sampleTimeUs;
                    if (j4 != C.TIME_UNSET) {
                        this.output.HISPj7KHQ7(j4, this.sampleIsKeyframe ? 1 : 0, (int) (j3 - this.samplePosition), i, (C4330OooOo) null);
                    }
                }
                this.readingSample = false;
            }
            if ((32 <= i3 && i3 <= 35) || i3 == 39) {
                this.isFirstPrefixNalUnit = !this.readingPrefix;
                this.readingPrefix = true;
            }
        }
        boolean z3 = i3 >= 16 && i3 <= 21;
        this.nalUnitHasKeyframeData = z3;
        if (z3 || i3 <= 9) {
            z2 = true;
        }
        this.lookingForFirstSliceFlag = z2;
    }

    public final void HISPj7KHQ7(long j, int i, boolean z) {
        if (this.readingPrefix && this.isFirstSlice) {
            this.sampleIsKeyframe = this.nalUnitHasKeyframeData;
            this.readingPrefix = false;
        } else if (this.isFirstPrefixNalUnit || this.isFirstSlice) {
            if (z && this.readingSample) {
                long j2 = this.nalUnitPosition;
                int i2 = i + ((int) (j - j2));
                long j3 = this.sampleTimeUs;
                if (j3 != C.TIME_UNSET) {
                    boolean z2 = this.sampleIsKeyframe;
                    this.output.HISPj7KHQ7(j3, z2 ? 1 : 0, (int) (j2 - this.samplePosition), i2, (C4330OooOo) null);
                }
            }
            this.samplePosition = this.nalUnitPosition;
            this.sampleTimeUs = this.nalUnitTimeUs;
            this.sampleIsKeyframe = this.nalUnitHasKeyframeData;
            this.readingSample = true;
        }
    }

    public final void Wja3o2vx62(byte[] bArr, int i, int i2) {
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

    public final void eyd3OXAZgV() {
        this.lookingForFirstSliceFlag = false;
        this.isFirstSlice = false;
        this.isFirstPrefixNalUnit = false;
        this.readingSample = false;
        this.readingPrefix = false;
    }
}
