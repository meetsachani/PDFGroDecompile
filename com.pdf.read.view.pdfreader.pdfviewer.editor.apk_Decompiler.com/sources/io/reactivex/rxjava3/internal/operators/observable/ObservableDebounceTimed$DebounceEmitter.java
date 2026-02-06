package io.reactivex.rxjava3.internal.operators.observable;

import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.oO0o0OOo.C8119DxDJysLV5r;
import oOOO0O0O.ooOOoOoo.C9997Wja3o2vx62;

final class ObservableDebounceTimed$DebounceEmitter<T> extends AtomicReference<C9997Wja3o2vx62> implements Runnable, C9997Wja3o2vx62 {
    private static final long serialVersionUID = 6812032969491025141L;
    final long idx;
    final AtomicBoolean once = new AtomicBoolean();
    final C8119DxDJysLV5r parent;
    final T value;

    public ObservableDebounceTimed$DebounceEmitter(T t, long j, C8119DxDJysLV5r dxDJysLV5r) {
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

    public void setResource(C9997Wja3o2vx62 wja3o2vx62) {
        DisposableHelper.replace(this, wja3o2vx62);
    }
}
