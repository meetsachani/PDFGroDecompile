package io.reactivex.internal.operators.completable;

import io.reactivex.internal.disposables.SequentialDisposable;
import java.util.concurrent.atomic.AtomicInteger;
import oOOO0O0O.oO0OOO0.C7780HISPj7KHQ7;
import oOOO0O0O.oO0OOO0.C7801Wja3o2vx62;
import oOOO0O0O.oO0OOO0.C7803eyd3OXAZgV;
import oOOO0O0O.oO0OOOO0.Wja3o2vx62;

final class CompletableConcatArray$ConcatInnerObserver extends AtomicInteger implements C7801Wja3o2vx62 {
    private static final long serialVersionUID = -7965400327305809232L;
    final C7801Wja3o2vx62 downstream;
    int index;
    final SequentialDisposable sd = new SequentialDisposable();
    final C7803eyd3OXAZgV[] sources;

    public CompletableConcatArray$ConcatInnerObserver(C7801Wja3o2vx62 wja3o2vx62, C7803eyd3OXAZgV[] eyd3oxazgvArr) {
        this.downstream = wja3o2vx62;
        this.sources = eyd3oxazgvArr;
    }

    public void next() {
        if (!this.sd.isDisposed() && getAndIncrement() == 0) {
            C7803eyd3OXAZgV[] eyd3oxazgvArr = this.sources;
            while (!this.sd.isDisposed()) {
                int i = this.index;
                this.index = i + 1;
                if (i == eyd3oxazgvArr.length) {
                    this.downstream.onComplete();
                    return;
                }
                ((C7780HISPj7KHQ7) eyd3oxazgvArr[i]).eyd3OXAZgV(this);
                if (decrementAndGet() == 0) {
                    return;
                }
            }
        }
    }

    public void onComplete() {
        next();
    }

    public void onError(Throwable th) {
        this.downstream.onError(th);
    }

    public void onSubscribe(Wja3o2vx62 wja3o2vx62) {
        this.sd.replace(wja3o2vx62);
    }
}
