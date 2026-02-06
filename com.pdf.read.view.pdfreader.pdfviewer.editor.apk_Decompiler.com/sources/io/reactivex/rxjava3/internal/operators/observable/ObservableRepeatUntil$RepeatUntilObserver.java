package io.reactivex.rxjava3.internal.operators.observable;

import io.reactivex.rxjava3.internal.disposables.SequentialDisposable;
import java.util.concurrent.atomic.AtomicInteger;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.oO0o000O.C8081OooO0Oo;
import oOOO0O0O.oO0o000O.OooO0OO;
import oOOO0O0O.oO0o0O00.C8090BsUTWEAMAI;
import oOOO0O0O.ooOOoOoo.C9997Wja3o2vx62;

final class ObservableRepeatUntil$RepeatUntilObserver<T> extends AtomicInteger implements C8081OooO0Oo {
    private static final long serialVersionUID = -7098360935104053232L;
    final C8081OooO0Oo downstream;
    final OooO0OO source;
    final C8090BsUTWEAMAI stop;
    final SequentialDisposable upstream;

    public ObservableRepeatUntil$RepeatUntilObserver(C8081OooO0Oo oooO0Oo, C8090BsUTWEAMAI bsUTWEAMAI, SequentialDisposable sequentialDisposable, OooO0OO oooO0OO) {
        this.downstream = oooO0Oo;
        this.upstream = sequentialDisposable;
        this.source = oooO0OO;
        this.stop = bsUTWEAMAI;
    }

    public void onComplete() {
        try {
            if (this.stop.getAsBoolean()) {
                this.downstream.onComplete();
            } else {
                subscribeNext();
            }
        } catch (Throwable th) {
            C3607eyd3OXAZgV.Oooo0OO(th);
            this.downstream.onError(th);
        }
    }

    public void onError(Throwable th) {
        this.downstream.onError(th);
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
            do {
                this.source.subscribe(this);
                i = addAndGet(-i);
            } while (i != 0);
        }
    }
}
