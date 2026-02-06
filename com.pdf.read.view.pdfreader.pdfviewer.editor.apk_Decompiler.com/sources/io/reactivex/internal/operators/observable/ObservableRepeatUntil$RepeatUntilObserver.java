package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.SequentialDisposable;
import java.util.concurrent.atomic.AtomicInteger;
import oOOO0O0O.o0000O0.DxDJysLV5r;
import oOOO0O0O.oO0OOO0.C7781OooO;
import oOOO0O0O.oO0OOO0.C7789OooO0oo;
import oOOO0O0O.oO0OOOO0.Wja3o2vx62;
import oOOO0O0O.oO0OOo0.C7862BsUTWEAMAI;

final class ObservableRepeatUntil$RepeatUntilObserver<T> extends AtomicInteger implements C7781OooO {
    private static final long serialVersionUID = -7098360935104053232L;
    final C7781OooO downstream;
    final C7789OooO0oo source;
    final C7862BsUTWEAMAI stop;
    final SequentialDisposable upstream;

    public ObservableRepeatUntil$RepeatUntilObserver(C7781OooO oooO, C7862BsUTWEAMAI bsUTWEAMAI, SequentialDisposable sequentialDisposable, C7789OooO0oo oooO0oo) {
        this.downstream = oooO;
        this.upstream = sequentialDisposable;
        this.source = oooO0oo;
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
            DxDJysLV5r.OooOoo0(th);
            this.downstream.onError(th);
        }
    }

    public void onError(Throwable th) {
        this.downstream.onError(th);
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
            do {
                this.source.subscribe(this);
                i = addAndGet(-i);
            } while (i != 0);
        }
    }
}
