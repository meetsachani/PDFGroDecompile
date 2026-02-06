package io.reactivex.rxjava3.internal.operators.observable;

import java.util.concurrent.atomic.AtomicInteger;
import oOOO0O0O.oO0o000O.C8081OooO0Oo;
import oOOO0O0O.ooOOoOoo.C9997Wja3o2vx62;

final class ObservableReplay$InnerDisposable<T> extends AtomicInteger implements C9997Wja3o2vx62 {
    private static final long serialVersionUID = 2728361546769921047L;
    volatile boolean cancelled;
    final C8081OooO0Oo child;
    Object index;
    final ObservableReplay$ReplayObserver<T> parent;

    public ObservableReplay$InnerDisposable(ObservableReplay$ReplayObserver<T> observableReplay$ReplayObserver, C8081OooO0Oo oooO0Oo) {
        this.parent = observableReplay$ReplayObserver;
        this.child = oooO0Oo;
    }

    public void dispose() {
        if (!this.cancelled) {
            this.cancelled = true;
            this.parent.remove(this);
            this.index = null;
        }
    }

    public <U> U index() {
        return this.index;
    }

    public boolean isDisposed() {
        return this.cancelled;
    }
}
