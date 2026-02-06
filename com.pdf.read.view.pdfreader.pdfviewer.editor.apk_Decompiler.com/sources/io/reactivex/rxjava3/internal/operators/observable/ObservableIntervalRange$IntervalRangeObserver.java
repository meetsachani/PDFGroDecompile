package io.reactivex.rxjava3.internal.operators.observable;

import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.oO0o000O.C8081OooO0Oo;
import oOOO0O0O.ooOOoOoo.C9997Wja3o2vx62;

final class ObservableIntervalRange$IntervalRangeObserver extends AtomicReference<C9997Wja3o2vx62> implements C9997Wja3o2vx62, Runnable {
    private static final long serialVersionUID = 1891866368734007884L;
    long count;
    final C8081OooO0Oo downstream;
    final long end;

    public ObservableIntervalRange$IntervalRangeObserver(C8081OooO0Oo oooO0Oo, long j, long j2) {
        this.downstream = oooO0Oo;
        this.count = j;
        this.end = j2;
    }

    public void dispose() {
        DisposableHelper.dispose(this);
    }

    public boolean isDisposed() {
        return get() == DisposableHelper.DISPOSED;
    }

    public void run() {
        if (!isDisposed()) {
            long j = this.count;
            this.downstream.onNext(Long.valueOf(j));
            if (j == this.end) {
                if (!isDisposed()) {
                    this.downstream.onComplete();
                }
                DisposableHelper.dispose(this);
                return;
            }
            this.count = j + 1;
        }
    }

    public void setResource(C9997Wja3o2vx62 wja3o2vx62) {
        DisposableHelper.setOnce(this, wja3o2vx62);
    }
}
