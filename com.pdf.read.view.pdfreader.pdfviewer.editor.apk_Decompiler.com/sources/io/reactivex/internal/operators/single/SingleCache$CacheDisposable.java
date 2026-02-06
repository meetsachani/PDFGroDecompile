package io.reactivex.internal.operators.single;

import java.util.concurrent.atomic.AtomicBoolean;
import oOOO0O0O.oO0OOO0.C7796OooOOOo;
import oOOO0O0O.oO0OOOO0.Wja3o2vx62;
import oOOO0O0O.oO0OoO.C7940HISPj7KHQ7;

final class SingleCache$CacheDisposable<T> extends AtomicBoolean implements Wja3o2vx62 {
    private static final long serialVersionUID = 7514387411091976596L;
    final C7796OooOOOo downstream;
    final C7940HISPj7KHQ7 parent;

    public SingleCache$CacheDisposable(C7796OooOOOo oooOOOo, C7940HISPj7KHQ7 hISPj7KHQ7) {
        this.downstream = oooOOOo;
    }

    public void dispose() {
        if (compareAndSet(false, true)) {
            throw null;
        }
    }

    public boolean isDisposed() {
        return get();
    }
}
