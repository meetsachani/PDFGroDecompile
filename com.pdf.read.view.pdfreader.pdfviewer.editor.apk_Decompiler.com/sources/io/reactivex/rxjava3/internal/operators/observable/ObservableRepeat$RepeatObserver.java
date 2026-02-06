package io.reactivex.rxjava3.internal.operators.observable;

import io.reactivex.rxjava3.internal.disposables.SequentialDisposable;
import java.util.concurrent.atomic.AtomicInteger;
import oOOO0O0O.oO0o000O.C8081OooO0Oo;
import oOOO0O0O.oO0o000O.OooO0OO;
import oOOO0O0O.ooOOoOoo.C9997Wja3o2vx62;

final class ObservableRepeat$RepeatObserver<T> extends AtomicInteger implements C8081OooO0Oo {
    private static final long serialVersionUID = -7098360935104053232L;
    final C8081OooO0Oo downstream;
    long remaining;
    final SequentialDisposable sd;
    final OooO0OO source;

    public ObservableRepeat$RepeatObserver(C8081OooO0Oo oooO0Oo, long j, SequentialDisposable sequentialDisposable, OooO0OO oooO0OO) {
        this.downstream = oooO0Oo;
        this.sd = sequentialDisposable;
        this.source = oooO0OO;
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

    public void onSubscribe(C9997Wja3o2vx62 wja3o2vx62) {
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
