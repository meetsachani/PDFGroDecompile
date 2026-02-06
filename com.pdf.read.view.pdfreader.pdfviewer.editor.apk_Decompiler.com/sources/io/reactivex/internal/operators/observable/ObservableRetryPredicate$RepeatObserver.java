package io.reactivex.internal.operators.observable;

import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.disposables.SequentialDisposable;
import java.util.concurrent.atomic.AtomicInteger;
import oOOO0O0O.o0000O0.DxDJysLV5r;
import oOOO0O0O.oO0OOO0.C7781OooO;
import oOOO0O0O.oO0OOO0.C7789OooO0oo;
import oOOO0O0O.oO0OOOO0.Wja3o2vx62;
import oOOO0O0O.oO0OOo0.C7865OyIbF7L6XB;

final class ObservableRetryPredicate$RepeatObserver<T> extends AtomicInteger implements C7781OooO {
    private static final long serialVersionUID = -7098360935104053232L;
    final C7781OooO downstream;
    final C7865OyIbF7L6XB predicate;
    long remaining;
    final C7789OooO0oo source;
    final SequentialDisposable upstream;

    public ObservableRetryPredicate$RepeatObserver(C7781OooO oooO, long j, C7865OyIbF7L6XB oyIbF7L6XB, SequentialDisposable sequentialDisposable, C7789OooO0oo oooO0oo) {
        this.downstream = oooO;
        this.upstream = sequentialDisposable;
        this.source = oooO0oo;
        this.predicate = oyIbF7L6XB;
        this.remaining = j;
    }

    public void onComplete() {
        this.downstream.onComplete();
    }

    public void onError(Throwable th) {
        long j = this.remaining;
        if (j != Long.MAX_VALUE) {
            this.remaining = j - 1;
        }
        if (j == 0) {
            this.downstream.onError(th);
            return;
        }
        try {
            if (!this.predicate.test(th)) {
                this.downstream.onError(th);
            } else {
                subscribeNext();
            }
        } catch (Throwable th2) {
            DxDJysLV5r.OooOoo0(th2);
            this.downstream.onError(new CompositeException(th, th2));
        }
    }

    public void onNext(T t) {
        this.downstream.onNext(t);
    }

    public void onSubscribe(Wja3o2vx62 wja3o2vx62) {
        this.upstream.replace(wja3o2vx62);
    }

    public void subscribeNext() {
        if (getAndIncrement() == 0) {
            int i = 1;
            while (!this.upstream.isDisposed()) {
                this.source.subscribe(this);
                i = addAndGet(-i);
                if (i == 0) {
                    return;
                }
            }
        }
    }
}
