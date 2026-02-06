package io.reactivex.rxjava3.internal.operators.observable;

import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.oO0o000O.C8081OooO0Oo;
import oOOO0O0O.ooOOoOoo.C9997Wja3o2vx62;

final class ObservableInterval$IntervalObserver extends AtomicReference<C9997Wja3o2vx62> implements C9997Wja3o2vx62, Runnable {
    private static final long serialVersionUID = 346773832286157679L;
    long count;
    final C8081OooO0Oo downstream;

    public ObservableInterval$IntervalObserver(C8081OooO0Oo oooO0Oo) {
        this.downstream = oooO0Oo;
    }

    public void dispose() {
        DisposableHelper.dispose(this);
    }

    public boolean isDisposed() {
        return get() == DisposableHelper.DISPOSED;
    }

    public void run() {
        if (get() != DisposableHelper.DISPOSED) {
            C8081OooO0Oo oooO0Oo = this.downstream;
            long j = this.count;
            this.count = 1 + j;
            oooO0Oo.onNext(Long.valueOf(j));
        }
    }

    public void setResource(C9997Wja3o2vx62 wja3o2vx62) {
        DisposableHelper.setOnce(this, wja3o2vx62);
    }
}
