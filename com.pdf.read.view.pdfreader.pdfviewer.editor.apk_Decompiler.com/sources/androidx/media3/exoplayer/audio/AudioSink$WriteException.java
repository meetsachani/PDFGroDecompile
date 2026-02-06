package androidx.media3.exoplayer.audio;

import androidx.media3.common.Wja3o2vx62;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

public final class AudioSink$WriteException extends Exception {
    public final int errorCode;
    public final Wja3o2vx62 format;
    public final boolean isRecoverable;

    public AudioSink$WriteException(int i, Wja3o2vx62 wja3o2vx62, boolean z) {
        super(C2371HISPj7KHQ7.cWbN6pumKk(i, "AudioTrack write failed: "));
        this.isRecoverable = z;
        this.errorCode = i;
        this.format = wja3o2vx62;
    }
}
