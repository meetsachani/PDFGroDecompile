package io.reactivex.rxjava3.internal.operators.observable;

import io.reactivex.rxjava3.exceptions.CompositeException;
import io.reactivex.rxjava3.internal.disposables.SequentialDisposable;
import java.util.concurrent.atomic.AtomicInteger;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.oO0o000O.C8081OooO0Oo;
import oOOO0O0O.oO0o000O.OooO0OO;
import oOOO0O0O.oO0o0O00.OyIbF7L6XB;
import oOOO0O0O.ooOOoOoo.C9997Wja3o2vx62;

final class ObservableRetryPredicate$RepeatObserver<T> extends AtomicInteger implements C8081OooO0Oo {
    private static final long serialVersionUID = -7098360935104053232L;
    final C8081OooO0Oo downstream;
    final OyIbF7L6XB predicate;
    long remaining;
    final OooO0OO source;
    final SequentialDisposable upstream;

    public ObservableRetryPredicate$RepeatObserver(C8081OooO0Oo oooO0Oo, long j, OyIbF7L6XB oyIbF7L6XB, SequentialDisposable sequentialDisposable, OooO0OO oooO0OO) {
        this.downstream = oooO0Oo;
        this.upstream = sequentialDisposable;
        this.source = oooO0OO;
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
            C3607eyd3OXAZgV.Oooo0OO(th2);
            this.downstream.onError(new CompositeException(th, th2));
        }
    }

    public void onNext(T t) {
        this.downstream.onNext(t);
    }

    public void onSubscribe(C9997Wja3o2vx62 wja3o2vx62) {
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
