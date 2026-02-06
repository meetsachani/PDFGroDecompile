package androidx.media3.common;

import oOOO0O0O.o00O000.C1898OoooOO0;

public final class IllegalSeekPositionException extends IllegalStateException {
    public final long positionMs;
    public final C1898OoooOO0 timeline;
    public final int windowIndex;

    public IllegalSeekPositionException(C1898OoooOO0 ooooOO0, int i, long j) {
        this.timeline = ooooOO0;
        this.windowIndex = i;
        this.positionMs = j;
    }
}
