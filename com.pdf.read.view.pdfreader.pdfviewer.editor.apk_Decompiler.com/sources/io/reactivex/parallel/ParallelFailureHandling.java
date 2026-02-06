package io.reactivex.parallel;

import oOOO0O0O.oO0OOo0.C7870eyd3OXAZgV;

public enum ParallelFailureHandling implements C7870eyd3OXAZgV {
    STOP,
    ERROR,
    SKIP,
    RETRY;

    public ParallelFailureHandling apply(Long l, Throwable th) {
        return this;
    }
}
