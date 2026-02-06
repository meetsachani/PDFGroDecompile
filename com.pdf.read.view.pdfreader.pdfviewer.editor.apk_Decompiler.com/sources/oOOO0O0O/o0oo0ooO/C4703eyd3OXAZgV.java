package oOOO0O0O.o0Oo0OoO;

import java.util.Arrays;

/* renamed from: oOOO0O0O.o0Oo0OoO.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C4703eyd3OXAZgV {
    private long firstFrameDurationNs;
    private long firstFramePresentationTimeNs;
    private long frameCount;
    private long lastFramePresentationTimeNs;
    private long matchingFrameCount;
    private long matchingFrameDurationSumNs;
    private int recentFrameOutlierCount;
    private final boolean[] recentFrameOutlierFlags = new boolean[15];

    public final void BsUTWEAMAI(long j) {
        long j2 = this.frameCount;
        if (j2 == 0) {
            this.firstFramePresentationTimeNs = j;
        } else if (j2 == 1) {
            long j3 = j - this.firstFramePresentationTimeNs;
            this.firstFrameDurationNs = j3;
            this.matchingFrameDurationSumNs = j3;
            this.matchingFrameCount = 1;
        } else {
            long j4 = j - this.lastFramePresentationTimeNs;
            int i = (int) (j2 % 15);
            if (Math.abs(j4 - this.firstFrameDurationNs) <= 1000000) {
                this.matchingFrameCount++;
                this.matchingFrameDurationSumNs += j4;
                boolean[] zArr = this.recentFrameOutlierFlags;
                if (zArr[i]) {
                    zArr[i] = false;
                    this.recentFrameOutlierCount--;
                }
            } else {
                boolean[] zArr2 = this.recentFrameOutlierFlags;
                if (!zArr2[i]) {
                    zArr2[i] = true;
                    this.recentFrameOutlierCount++;
                }
            }
        }
        this.frameCount++;
        this.lastFramePresentationTimeNs = j;
    }

    public final boolean DxDJysLV5r() {
        return this.frameCount > 15 && this.recentFrameOutlierCount == 0;
    }

    public final long HISPj7KHQ7() {
        long j = this.matchingFrameCount;
        if (j == 0) {
            return 0;
        }
        return this.matchingFrameDurationSumNs / j;
    }

    public final void R7N8DF4OVS() {
        this.frameCount = 0;
        this.matchingFrameCount = 0;
        this.matchingFrameDurationSumNs = 0;
        this.recentFrameOutlierCount = 0;
        Arrays.fill(this.recentFrameOutlierFlags, false);
    }

    public final long Wja3o2vx62() {
        return this.matchingFrameDurationSumNs;
    }

    public final boolean eyd3OXAZgV() {
        long j = this.frameCount;
        if (j == 0) {
            return false;
        }
        return this.recentFrameOutlierFlags[(int) ((j - 1) % 15)];
    }
}
