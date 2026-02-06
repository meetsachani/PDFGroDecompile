package com.google.android.exoplayer2.audio;

import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o0OOo0O.Oooo000;

public final class AudioSink$WriteException extends Exception {
    public final int errorCode;
    public final Oooo000 format;
    public final boolean isRecoverable;

    public AudioSink$WriteException(int i, Oooo000 oooo000, boolean z) {
        super(C2371HISPj7KHQ7.cWbN6pumKk(i, "AudioTrack write failed: "));
        this.isRecoverable = z;
        this.errorCode = i;
        this.format = oooo000;
    }
}
