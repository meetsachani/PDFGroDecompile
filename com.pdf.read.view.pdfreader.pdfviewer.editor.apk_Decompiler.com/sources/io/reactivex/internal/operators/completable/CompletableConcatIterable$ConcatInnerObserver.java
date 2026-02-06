package io.reactivex.internal.operators.completable;

import io.reactivex.internal.disposables.SequentialDisposable;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;
import oOOO0O0O.o0000O0.DxDJysLV5r;
import oOOO0O0O.oO0OOO0.C7780HISPj7KHQ7;
import oOOO0O0O.oO0OOO0.C7801Wja3o2vx62;
import oOOO0O0O.oO0OOO0.C7803eyd3OXAZgV;
import oOOO0O0O.oO0OOOO0.Wja3o2vx62;
import oOOO0O0O.oO0OOoO.C7880Wja3o2vx62;

final class CompletableConcatIterable$ConcatInnerObserver extends AtomicInteger implements C7801Wja3o2vx62 {
    private static final long serialVersionUID = -7965400327305809232L;
    final C7801Wja3o2vx62 downstream;
    final SequentialDisposable sd = new SequentialDisposable();
    final Iterator<? extends C7803eyd3OXAZgV> sources;

    public CompletableConcatIterable$ConcatInnerObserver(C7801Wja3o2vx62 wja3o2vx62, Iterator<? extends C7803eyd3OXAZgV> it2) {
        this.downstream = wja3o2vx62;
        this.sources = it2;
    }

    public void next() {
        if (!this.sd.isDisposed() && getAndIncrement() == 0) {
            Iterator<? extends C7803eyd3OXAZgV> it2 = this.sources;
            while (!this.sd.isDisposed()) {
                try {
                    if (!it2.hasNext()) {
                        this.downstream.onComplete();
                        return;
                    }
                    try {
                        Object next = it2.next();
                        C7880Wja3o2vx62.Wja3o2vx62(next, "The CompletableSource returned is null");
                        ((C7780HISPj7KHQ7) ((C7803eyd3OXAZgV) next)).eyd3OXAZgV(this);
                        if (decrementAndGet() == 0) {
                            return;
                        }
                    } catch (Throwable th) {
                        DxDJysLV5r.OooOoo0(th);
                        this.downstream.onError(th);
                        return;
                    }
                } catch (Throwable th2) {
                    DxDJysLV5r.OooOoo0(th2);
                    this.downstream.onError(th2);
                    return;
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

    public void onSubscribe(Wja3o2vx62 wja3o2vx62) {
        this.sd.replace(wja3o2vx62);
    }
}
