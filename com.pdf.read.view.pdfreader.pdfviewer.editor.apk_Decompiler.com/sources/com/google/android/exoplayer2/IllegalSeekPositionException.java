package com.google.android.exoplayer2;

import oOOO0O0O.o0OOo0O.C4204o00000oO;

public final class IllegalSeekPositionException extends IllegalStateException {
    public final long positionMs;
    public final C4204o00000oO timeline;
    public final int windowIndex;

    public IllegalSeekPositionException(C4204o00000oO o00000oo, int i, long j) {
        this.timeline = o00000oo;
        this.windowIndex = i;
        this.positionMs = j;
    }
}
