package com.grow.common.utilities.debug;

import androidx.annotation.Keep;
import org.jetbrains.annotations.NotNull;

@Keep
public final class SessionTracker {
    @NotNull
    public static final SessionTracker INSTANCE = new SessionTracker();
    private static long sessionEndTime;
    private static long sessionStartTime;

    private SessionTracker() {
    }

    public final void end() {
        sessionEndTime = System.currentTimeMillis();
    }

    public final long getDuration() {
        return sessionEndTime - sessionStartTime;
    }

    public final long getSessionStartTime() {
        return sessionStartTime;
    }

    public final void start() {
        sessionStartTime = System.currentTimeMillis();
    }
}
