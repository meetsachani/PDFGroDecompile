package com.facebook.appevents;

import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public final class FlushStatistics {
    private int numEvents;
    @NotNull
    private FlushResult result = FlushResult.SUCCESS;

    public final int getNumEvents() {
        return this.numEvents;
    }

    @NotNull
    public final FlushResult getResult() {
        return this.result;
    }

    public final void setNumEvents(int i) {
        this.numEvents = i;
    }

    public final void setResult(@NotNull FlushResult flushResult) {
        C8255OooO0o0.OooOOO0(flushResult, "<set-?>");
        this.result = flushResult;
    }
}
