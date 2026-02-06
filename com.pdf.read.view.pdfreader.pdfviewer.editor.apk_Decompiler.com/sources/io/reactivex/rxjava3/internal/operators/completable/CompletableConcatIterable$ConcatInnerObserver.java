package io.reactivex.rxjava3.internal.operators.completable;

import io.reactivex.rxjava3.internal.disposables.SequentialDisposable;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.oO0o000O.C8080HISPj7KHQ7;
import oOOO0O0O.oO0o000O.Wja3o2vx62;
import oOOO0O0O.oOO000oo.C8900eyd3OXAZgV;
import oOOO0O0O.ooOOoOoo.C9997Wja3o2vx62;

final class CompletableConcatIterable$ConcatInnerObserver extends AtomicInteger implements C8080HISPj7KHQ7 {
    private static final long serialVersionUID = -7965400327305809232L;
    final C8080HISPj7KHQ7 downstream;
    final SequentialDisposable sd = new SequentialDisposable();
    final Iterator<? extends Wja3o2vx62> sources;

    public CompletableConcatIterable$ConcatInnerObserver(C8080HISPj7KHQ7 hISPj7KHQ7, Iterator<? extends Wja3o2vx62> it2) {
        this.downstream = hISPj7KHQ7;
        this.sources = it2;
    }

    public void next() {
        if (!this.sd.isDisposed() && getAndIncrement() == 0) {
            Iterator<? extends Wja3o2vx62> it2 = this.sources;
            if (!this.sd.isDisposed()) {
                try {
                    if (!it2.hasNext()) {
                        this.downstream.onComplete();
                        return;
                    }
                    try {
                        Object next = it2.next();
                        Objects.requireNonNull(next, "The CompletableSource returned is null");
                        C8900eyd3OXAZgV.OooO0O0(next);
                        throw null;
                    } catch (Throwable th) {
                        C3607eyd3OXAZgV.Oooo0OO(th);
                        this.downstream.onError(th);
                    }
                } catch (Throwable th2) {
                    C3607eyd3OXAZgV.Oooo0OO(th2);
                    this.downstream.onError(th2);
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
