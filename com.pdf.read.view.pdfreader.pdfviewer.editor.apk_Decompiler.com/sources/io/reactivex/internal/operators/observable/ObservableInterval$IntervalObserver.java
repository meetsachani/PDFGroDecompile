package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.oO0OOO0.C7781OooO;
import oOOO0O0O.oO0OOOO0.Wja3o2vx62;

final class ObservableInterval$IntervalObserver extends AtomicReference<Wja3o2vx62> implements Wja3o2vx62, Runnable {
    private static final long serialVersionUID = 346773832286157679L;
    long count;
    final C7781OooO downstream;

    public ObservableInterval$IntervalObserver(C7781OooO oooO) {
        this.downstream = oooO;
    }

    public void dispose() {
        DisposableHelper.dispose(this);
    }

    public boolean isDisposed() {
        return get() == DisposableHelper.DISPOSED;
    }

    public void run() {
        if (get() != DisposableHelper.DISPOSED) {
            C7781OooO oooO = this.downstream;
            long j = this.count;
            this.count = 1 + j;
            oooO.onNext(Long.valueOf(j));
        }
    }

    public void setResource(Wja3o2vx62 wja3o2vx62) {
        DisposableHelper.setOnce(this, wja3o2vx62);
    }
}
