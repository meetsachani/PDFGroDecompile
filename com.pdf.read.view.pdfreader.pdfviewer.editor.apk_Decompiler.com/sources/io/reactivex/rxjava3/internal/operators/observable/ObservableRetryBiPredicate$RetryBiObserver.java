package io.reactivex.rxjava3.internal.operators.observable;

import io.reactivex.rxjava3.exceptions.CompositeException;
import io.reactivex.rxjava3.internal.disposables.SequentialDisposable;
import java.util.concurrent.atomic.AtomicInteger;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.oO0o000O.C8081OooO0Oo;
import oOOO0O0O.oO0o000O.OooO0OO;
import oOOO0O0O.oO0o0O0.C8089HISPj7KHQ7;
import oOOO0O0O.oO0o0O00.C8091DxDJysLV5r;
import oOOO0O0O.ooOOoOoo.C9997Wja3o2vx62;

final class ObservableRetryBiPredicate$RetryBiObserver<T> extends AtomicInteger implements C8081OooO0Oo {
    private static final long serialVersionUID = -7098360935104053232L;
    final C8081OooO0Oo downstream;
    final C8091DxDJysLV5r predicate;
    int retries;
    final OooO0OO source;
    final SequentialDisposable upstream;

    public ObservableRetryBiPredicate$RetryBiObserver(C8081OooO0Oo oooO0Oo, C8091DxDJysLV5r dxDJysLV5r, SequentialDisposable sequentialDisposable, OooO0OO oooO0OO) {
        this.downstream = oooO0Oo;
        this.upstream = sequentialDisposable;
        this.source = oooO0OO;
    }

    public void onComplete() {
        this.downstream.onComplete();
    }

    public void onError(Throwable th) {
        try {
            C8091DxDJysLV5r dxDJysLV5r = this.predicate;
            int i = this.retries + 1;
            this.retries = i;
            Integer valueOf = Integer.valueOf(i);
            ((C8089HISPj7KHQ7) dxDJysLV5r).getClass();
            if (!valueOf.equals(th)) {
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
