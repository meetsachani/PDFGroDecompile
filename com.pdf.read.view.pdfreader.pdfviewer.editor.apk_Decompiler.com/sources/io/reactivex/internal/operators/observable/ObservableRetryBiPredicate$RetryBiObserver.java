package io.reactivex.internal.operators.observable;

import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.disposables.SequentialDisposable;
import java.util.concurrent.atomic.AtomicInteger;
import oOOO0O0O.o0000O0.DxDJysLV5r;
import oOOO0O0O.oO0OOO0.C7781OooO;
import oOOO0O0O.oO0OOO0.C7789OooO0oo;
import oOOO0O0O.oO0OOOO0.Wja3o2vx62;
import oOOO0O0O.oO0OOo0.C7863DxDJysLV5r;
import oOOO0O0O.oO0OOoO.C7880Wja3o2vx62;

final class ObservableRetryBiPredicate$RetryBiObserver<T> extends AtomicInteger implements C7781OooO {
    private static final long serialVersionUID = -7098360935104053232L;
    final C7781OooO downstream;
    final C7863DxDJysLV5r predicate;
    int retries;
    final C7789OooO0oo source;
    final SequentialDisposable upstream;

    public ObservableRetryBiPredicate$RetryBiObserver(C7781OooO oooO, C7863DxDJysLV5r dxDJysLV5r, SequentialDisposable sequentialDisposable, C7789OooO0oo oooO0oo) {
        this.downstream = oooO;
        this.upstream = sequentialDisposable;
        this.source = oooO0oo;
    }

    public void onComplete() {
        this.downstream.onComplete();
    }

    public void onError(Throwable th) {
        try {
            C7863DxDJysLV5r dxDJysLV5r = this.predicate;
            int i = this.retries + 1;
            this.retries = i;
            Integer valueOf = Integer.valueOf(i);
            ((C7880Wja3o2vx62) dxDJysLV5r).getClass();
            if (!C7880Wja3o2vx62.HISPj7KHQ7(valueOf, th)) {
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
