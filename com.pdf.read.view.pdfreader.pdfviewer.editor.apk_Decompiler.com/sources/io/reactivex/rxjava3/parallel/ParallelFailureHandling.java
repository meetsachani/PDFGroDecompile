package io.reactivex.rxjava3.parallel;

import oOOO0O0O.oO0o0O00.C8096eyd3OXAZgV;

public enum ParallelFailureHandling implements C8096eyd3OXAZgV {
    STOP,
    ERROR,
    SKIP,
    RETRY;

    public ParallelFailureHandling apply(Long l, Throwable th) {
        return this;
    }
}
