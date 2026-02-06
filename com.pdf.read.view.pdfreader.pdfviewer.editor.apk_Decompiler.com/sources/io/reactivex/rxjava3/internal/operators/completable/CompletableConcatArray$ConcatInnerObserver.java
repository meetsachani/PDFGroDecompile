package io.reactivex.rxjava3.internal.operators.completable;

import io.reactivex.rxjava3.internal.disposables.SequentialDisposable;
import java.util.concurrent.atomic.AtomicInteger;
import oOOO0O0O.oO0o000O.C8080HISPj7KHQ7;
import oOOO0O0O.oO0o000O.Wja3o2vx62;
import oOOO0O0O.ooOOoOoo.C9997Wja3o2vx62;

final class CompletableConcatArray$ConcatInnerObserver extends AtomicInteger implements C8080HISPj7KHQ7 {
    private static final long serialVersionUID = -7965400327305809232L;
    final C8080HISPj7KHQ7 downstream;
    int index;
    final SequentialDisposable sd = new SequentialDisposable();
    final Wja3o2vx62[] sources;

    public CompletableConcatArray$ConcatInnerObserver(C8080HISPj7KHQ7 hISPj7KHQ7, Wja3o2vx62[] wja3o2vx62Arr) {
        this.downstream = hISPj7KHQ7;
        this.sources = wja3o2vx62Arr;
    }

    public void next() {
        if (!this.sd.isDisposed() && getAndIncrement() == 0) {
            Wja3o2vx62[] wja3o2vx62Arr = this.sources;
            if (!this.sd.isDisposed()) {
                int i = this.index;
                this.index = i + 1;
                if (i == wja3o2vx62Arr.length) {
                    this.downstream.onComplete();
                } else {
                    Wja3o2vx62 wja3o2vx62 = wja3o2vx62Arr[i];
                    throw null;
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

    public void onSubscribe(C9997Wja3o2vx62 wja3o2vx62) {
        this.sd.replace(wja3o2vx62);
    }
}
