package com.google.firebase.sessions;

import android.os.SystemClock;
import kotlin.time.DurationUnit;
import oOOO0O0O.oO0oOo0.C8326HISPj7KHQ7;
import oOOO0O0O.oO0oOo0.C8328eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;

public final class WallClock implements TimeProvider {
    @NotNull
    public static final WallClock INSTANCE = new WallClock();
    private static final long US_PER_MILLIS = 1000;

    private WallClock() {
    }

    public long currentTimeUs() {
        return System.currentTimeMillis() * 1000;
    }

    /* renamed from: elapsedRealtime-UwyO8pc  reason: not valid java name */
    public long m249elapsedRealtimeUwyO8pc() {
        int i = C8326HISPj7KHQ7.o0000OO0;
        return C8328eyd3OXAZgV.SJowARcXwM(SystemClock.elapsedRealtime(), DurationUnit.MILLISECONDS);
    }
}
