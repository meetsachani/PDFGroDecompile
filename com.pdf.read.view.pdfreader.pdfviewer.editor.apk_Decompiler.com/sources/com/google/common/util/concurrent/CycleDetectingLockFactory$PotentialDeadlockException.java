package com.google.common.util.concurrent;

import java.util.Objects;
import oOOO0O0O.o0Ooooo0.OooOO0O;
import oOOO0O0O.o0Ooooo0.OooOOO0;

public final class CycleDetectingLockFactory$PotentialDeadlockException extends CycleDetectingLockFactory$ExampleStackTrace {
    private final CycleDetectingLockFactory$ExampleStackTrace conflictingStackTrace;

    public /* synthetic */ CycleDetectingLockFactory$PotentialDeadlockException(OooOOO0 oooOOO0, OooOOO0 oooOOO02, CycleDetectingLockFactory$ExampleStackTrace cycleDetectingLockFactory$ExampleStackTrace, OooOO0O oooOO0O) {
        this(oooOOO0, oooOOO02, cycleDetectingLockFactory$ExampleStackTrace);
    }

    public CycleDetectingLockFactory$ExampleStackTrace getConflictingStackTrace() {
        return this.conflictingStackTrace;
    }

    public String getMessage() {
        String message = super.getMessage();
        Objects.requireNonNull(message);
        StringBuilder sb = new StringBuilder(message);
        for (Throwable th = this.conflictingStackTrace; th != null; th = th.getCause()) {
            sb.append(", ");
            sb.append(th.getMessage());
        }
        return sb.toString();
    }

    private CycleDetectingLockFactory$PotentialDeadlockException(OooOOO0 oooOOO0, OooOOO0 oooOOO02, CycleDetectingLockFactory$ExampleStackTrace cycleDetectingLockFactory$ExampleStackTrace) {
        super(oooOOO0, oooOOO02);
        this.conflictingStackTrace = cycleDetectingLockFactory$ExampleStackTrace;
        initCause(cycleDetectingLockFactory$ExampleStackTrace);
    }
}
