package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.oO0OOOO0.Wja3o2vx62;
import oOOO0O0O.oO0OoO0.C7954R7N8DF4OVS;

final class ObservableDebounceTimed$DebounceEmitter<T> extends AtomicReference<Wja3o2vx62> implements Runnable, Wja3o2vx62 {
    private static final long serialVersionUID = 6812032969491025141L;
    final long idx;
    final AtomicBoolean once = new AtomicBoolean();
    final C7954R7N8DF4OVS parent;
    final T value;

    public ObservableDebounceTimed$DebounceEmitter(T t, long j, C7954R7N8DF4OVS r7n8df4ovs) {
        this.value = t;
        this.idx = j;
    }

    public void dispose() {
        DisposableHelper.dispose(this);
    }

    public boolean isDisposed() {
        return get() == DisposableHelper.DISPOSED;
    }

    public void run() {
        if (this.once.compareAndSet(false, true)) {
            throw null;
        }
    }

    public void setResource(Wja3o2vx62 wja3o2vx62) {
        DisposableHelper.replace(this, wja3o2vx62);
    }
}
