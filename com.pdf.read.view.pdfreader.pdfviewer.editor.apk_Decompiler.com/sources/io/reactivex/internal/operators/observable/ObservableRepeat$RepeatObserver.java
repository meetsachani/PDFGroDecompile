package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.SequentialDisposable;
import java.util.concurrent.atomic.AtomicInteger;
import oOOO0O0O.oO0OOO0.C7781OooO;
import oOOO0O0O.oO0OOO0.C7789OooO0oo;
import oOOO0O0O.oO0OOOO0.Wja3o2vx62;

final class ObservableRepeat$RepeatObserver<T> extends AtomicInteger implements C7781OooO {
    private static final long serialVersionUID = -7098360935104053232L;
    final C7781OooO downstream;
    long remaining;
    final SequentialDisposable sd;
    final C7789OooO0oo source;

    public ObservableRepeat$RepeatObserver(C7781OooO oooO, long j, SequentialDisposable sequentialDisposable, C7789OooO0oo oooO0oo) {
        this.downstream = oooO;
        this.sd = sequentialDisposable;
        this.source = oooO0oo;
        this.remaining = j;
    }

    public void onComplete() {
        long j = this.remaining;
        if (j != Long.MAX_VALUE) {
            this.remaining = j - 1;
        }
        if (j != 0) {
            subscribeNext();
        } else {
            this.downstream.onComplete();
        }
    }

    public void onError(Throwable th) {
        this.downstream.onError(th);
    }

    public void onNext(T t) {
        this.downstream.onNext(t);
    }

    public void onSubscribe(Wja3o2vx62 wja3o2vx62) {
        this.sd.replace(wja3o2vx62);
    }

    public void subscribeNext() {
        if (getAndIncrement() == 0) {
            int i = 1;
            while (!this.sd.isDisposed()) {
                this.source.subscribe(this);
                i = addAndGet(-i);
                if (i == 0) {
                    return;
                }
            }
        }
    }
}
