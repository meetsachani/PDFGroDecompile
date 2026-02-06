package io.reactivex.subjects;

import java.util.concurrent.atomic.AtomicInteger;
import oOOO0O0O.oO0OOO0.C7781OooO;
import oOOO0O0O.oO0OOOO0.Wja3o2vx62;
import oOOO0O0O.oO0o0ooO.C8170cWbN6pumKk;

final class ReplaySubject$ReplayDisposable<T> extends AtomicInteger implements Wja3o2vx62 {
    private static final long serialVersionUID = 466549804534799122L;
    volatile boolean cancelled;
    final C7781OooO downstream;
    Object index;
    final C8170cWbN6pumKk state;

    public ReplaySubject$ReplayDisposable(C7781OooO oooO, C8170cWbN6pumKk cwbn6pumkk) {
        this.downstream = oooO;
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
