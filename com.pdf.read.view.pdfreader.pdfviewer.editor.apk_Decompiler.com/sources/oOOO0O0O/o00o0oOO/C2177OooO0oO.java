package oOOO0O0O.o00O0OoO;

import com.mbridge.msdk.playercommon.exoplayer2.C;

/* renamed from: oOOO0O0O.o00O0OoO.OooO0oO  reason: case insensitive filesystem */
public class C2177OooO0oO implements C2203Oooo0OO {
    private final boolean allowSeeksIfLengthUnknown;
    private final int bitrate;
    private final long dataSize;
    private final long durationUs;
    private final long firstFrameBytePosition;
    private final int frameSize;
    private final long inputLength;

    public C2177OooO0oO(long j, long j2, int i, int i2, boolean z) {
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

    public final Oooo0 getSeekPoints(long j) {
        long j2 = this.dataSize;
        if (j2 != -1 || this.allowSeeksIfLengthUnknown) {
            long j3 = (long) this.frameSize;
            long j4 = (((((long) this.bitrate) * j) / 8000000) / j3) * j3;
            if (j2 != -1) {
                j4 = Math.min(j4, j2 - j3);
            }
            long max = this.firstFrameBytePosition + Math.max(j4, 0);
            long Wja3o2vx62 = Wja3o2vx62(max);
            C2205Oooo0o0 oooo0o0 = new C2205Oooo0o0(Wja3o2vx62, max);
            if (this.dataSize != -1 && Wja3o2vx62 < j) {
                int i = this.frameSize;
                if (((long) i) + max < this.inputLength) {
                    long j5 = max + ((long) i);
                    return new Oooo0(oooo0o0, new C2205Oooo0o0(Wja3o2vx62(j5), j5));
                }
            }
            return new Oooo0(oooo0o0, oooo0o0);
        }
        C2205Oooo0o0 oooo0o02 = new C2205Oooo0o0(0, this.firstFrameBytePosition);
        return new Oooo0(oooo0o02, oooo0o02);
    }

    public long getTimeUs(long j) {
        return Wja3o2vx62(j);
    }

    public final boolean isSeekable() {
        return this.dataSize != -1 || this.allowSeeksIfLengthUnknown;
    }
}
