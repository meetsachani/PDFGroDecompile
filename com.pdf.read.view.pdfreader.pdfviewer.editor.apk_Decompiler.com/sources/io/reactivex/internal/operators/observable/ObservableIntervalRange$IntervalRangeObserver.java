package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.oO0OOO0.C7781OooO;
import oOOO0O0O.oO0OOOO0.Wja3o2vx62;

final class ObservableIntervalRange$IntervalRangeObserver extends AtomicReference<Wja3o2vx62> implements Wja3o2vx62, Runnable {
    private static final long serialVersionUID = 1891866368734007884L;
    long count;
    final C7781OooO downstream;
    final long end;

    public ObservableIntervalRange$IntervalRangeObserver(C7781OooO oooO, long j, long j2) {
        this.downstream = oooO;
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
                DisposableHelper.dispose(this);
                this.downstream.onComplete();
                return;
            }
            this.count = j + 1;
        }
    }

    public void setResource(Wja3o2vx62 wja3o2vx62) {
        DisposableHelper.setOnce(this, wja3o2vx62);
    }
}
