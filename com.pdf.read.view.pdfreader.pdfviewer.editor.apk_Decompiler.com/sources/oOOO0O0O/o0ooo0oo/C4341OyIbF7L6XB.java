package oOOO0O0O.o0OOo0oO;

import com.mbridge.msdk.playercommon.exoplayer2.C;

/* renamed from: oOOO0O0O.o0OOo0oO.OyIbF7L6XB  reason: case insensitive filesystem */
public class C4341OyIbF7L6XB implements C4333OooOo0O {
    private final boolean allowSeeksIfLengthUnknown;
    private final int bitrate;
    private final long dataSize;
    private final long durationUs;
    private final long firstFrameBytePosition;
    private final int frameSize;
    private final long inputLength;

    public C4341OyIbF7L6XB(long j, long j2, int i, int i2, boolean z) {
        this.inputLength = j;
        this.firstFrameBytePosition = j2;
        this.frameSize = i2 == -1 ? 1 : i2;
        this.bitrate = i;
        this.allowSeeksIfLengthUnknown = z;
        if (j == -1) {
            this.dataSize = -1;
            this.durationUs = C.TIME_UNSET;
            return;
        }
        long j3 = j - j2;
        this.dataSize = j3;
        this.durationUs = (Math.max(0, j3) * 8000000) / ((long) i);
    }

    public final long Wja3o2vx62(long j) {
        return (Math.max(0, j - this.firstFrameBytePosition) * 8000000) / ((long) this.bitrate);
    }

    public final long getDurationUs() {
        return this.durationUs;
    }

    public final C4332OooOo00 getSeekPoints(long j) {
        long j2 = this.dataSize;
        if (j2 != -1 || this.allowSeeksIfLengthUnknown) {
            long j3 = (long) this.frameSize;
            long j4 = (((((long) this.bitrate) * j) / 8000000) / j3) * j3;
            if (j2 != -1) {
                j4 = Math.min(j4, j2 - j3);
            }
            long max = this.firstFrameBytePosition + Math.max(j4, 0);
            long Wja3o2vx62 = Wja3o2vx62(max);
            C4334OooOo0o oooOo0o = new C4334OooOo0o(Wja3o2vx62, max);
            if (this.dataSize != -1 && Wja3o2vx62 < j) {
                int i = this.frameSize;
                if (((long) i) + max < this.inputLength) {
                    long j5 = max + ((long) i);
                    return new C4332OooOo00(oooOo0o, new C4334OooOo0o(Wja3o2vx62(j5), j5));
                }
            }
            return new C4332OooOo00(oooOo0o, oooOo0o);
        }
        C4334OooOo0o oooOo0o2 = new C4334OooOo0o(0, this.firstFrameBytePosition);
        return new C4332OooOo00(oooOo0o2, oooOo0o2);
    }

    public long getTimeUs(long j) {
        return Wja3o2vx62(j);
    }

    public final boolean isSeekable() {
        return this.dataSize != -1 || this.allowSeeksIfLengthUnknown;
    }
}
