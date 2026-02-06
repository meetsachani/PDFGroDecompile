package oOOO0O0O.o0OOo0Oo;

import android.media.AudioTimestamp;
import android.media.AudioTrack;

/* renamed from: oOOO0O0O.o0OOo0Oo.OooOO0o  reason: case insensitive filesystem */
public final class C4237OooOO0o {
    private final AudioTimestamp audioTimestamp = new AudioTimestamp();
    private final AudioTrack audioTrack;
    private long lastTimestampPositionFrames;
    private long lastTimestampRawPositionFrames;
    private long rawTimestampFramePositionWrapCount;

    public C4237OooOO0o(AudioTrack audioTrack2) {
        this.audioTrack = audioTrack2;
    }

    public final long HISPj7KHQ7() {
        return this.lastTimestampPositionFrames;
    }

    public final long Wja3o2vx62() {
        return this.audioTimestamp.nanoTime / 1000;
    }

    public final boolean eyd3OXAZgV() {
        boolean timestamp = this.audioTrack.getTimestamp(this.audioTimestamp);
        if (timestamp) {
            long j = this.audioTimestamp.framePosition;
            if (this.lastTimestampRawPositionFrames > j) {
                this.rawTimestampFramePositionWrapCount++;
            }
            this.lastTimestampRawPositionFrames = j;
            this.lastTimestampPositionFrames = j + (this.rawTimestampFramePositionWrapCount << 32);
        }
        return timestamp;
    }
}
