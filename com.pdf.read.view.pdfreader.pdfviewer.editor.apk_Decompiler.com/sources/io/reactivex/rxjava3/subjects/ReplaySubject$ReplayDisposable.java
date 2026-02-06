package io.reactivex.rxjava3.subjects;

import java.util.concurrent.atomic.AtomicInteger;
import oOOO0O0O.oO0o000O.C8081OooO0Oo;
import oOOO0O0O.oO0o0oO.BsUTWEAMAI;
import oOOO0O0O.ooOOoOoo.C9997Wja3o2vx62;

final class ReplaySubject$ReplayDisposable<T> extends AtomicInteger implements C9997Wja3o2vx62 {
    private static final long serialVersionUID = 466549804534799122L;
    volatile boolean cancelled;
    final C8081OooO0Oo downstream;
    Object index;
    final BsUTWEAMAI state;

    public ReplaySubject$ReplayDisposable(C8081OooO0Oo oooO0Oo, BsUTWEAMAI bsUTWEAMAI) {
        this.downstream = oooO0Oo;
    }

    public void dispose() {
        if (!this.cancelled) {
            this.cancelled = true;
            throw null;
        }
    }

    public boolean isDisposed() {
        return this.cancelled;
    }
}
