package oOOO0O0O.o00O00oO;

import android.media.AudioTimestamp;
import android.media.AudioTrack;

/* renamed from: oOOO0O0O.o00O00oO.OooOOOo  reason: case insensitive filesystem */
public final class C2027OooOOOo {
    private long accumulatedRawTimestampFramePosition;
    private final AudioTimestamp audioTimestamp = new AudioTimestamp();
    private final AudioTrack audioTrack;
    private boolean expectTimestampFramePositionReset;
    private long lastTimestampPositionFrames;
    private long lastTimestampRawPositionFrames;
    private long rawTimestampFramePositionWrapCount;

    public C2027OooOOOo(AudioTrack audioTrack2) {
        this.audioTrack = audioTrack2;
    }

    public final boolean DxDJysLV5r() {
        boolean timestamp = this.audioTrack.getTimestamp(this.audioTimestamp);
        if (timestamp) {
            long j = this.audioTimestamp.framePosition;
            long j2 = this.lastTimestampRawPositionFrames;
            if (j2 > j) {
                if (this.expectTimestampFramePositionReset) {
                    this.accumulatedRawTimestampFramePosition += j2;
                    this.expectTimestampFramePositionReset = false;
                } else {
                    this.rawTimestampFramePositionWrapCount++;
                }
            }
            this.lastTimestampRawPositionFrames = j;
            this.lastTimestampPositionFrames = j + this.accumulatedRawTimestampFramePosition + (this.rawTimestampFramePositionWrapCount << 32);
        }
        return timestamp;
    }

    public final void HISPj7KHQ7() {
        this.expectTimestampFramePositionReset = true;
    }

    public final long Wja3o2vx62() {
        return this.lastTimestampPositionFrames;
    }

    public final long eyd3OXAZgV() {
        return this.audioTimestamp.nanoTime / 1000;
    }
}
