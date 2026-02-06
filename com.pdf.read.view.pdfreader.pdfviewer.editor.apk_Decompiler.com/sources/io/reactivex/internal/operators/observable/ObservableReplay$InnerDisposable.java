package io.reactivex.internal.operators.observable;

import java.util.concurrent.atomic.AtomicInteger;
import oOOO0O0O.oO0OOO0.C7781OooO;
import oOOO0O0O.oO0OOOO0.Wja3o2vx62;

final class ObservableReplay$InnerDisposable<T> extends AtomicInteger implements Wja3o2vx62 {
    private static final long serialVersionUID = 2728361546769921047L;
    volatile boolean cancelled;
    final C7781OooO child;
    Object index;
    final ObservableReplay$ReplayObserver<T> parent;

    public ObservableReplay$InnerDisposable(ObservableReplay$ReplayObserver<T> observableReplay$ReplayObserver, C7781OooO oooO) {
        this.parent = observableReplay$ReplayObserver;
        this.child = oooO;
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
