package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.o0000O0.DxDJysLV5r;
import oOOO0O0O.oO0OOO0.C7781OooO;
import oOOO0O0O.oO0OOO0.C7794OooOOO0;
import oOOO0O0O.oO0OOOO0.Wja3o2vx62;

final class ObservableThrottleFirstTimed$DebounceTimedObserver<T> extends AtomicReference<Wja3o2vx62> implements C7781OooO, Wja3o2vx62, Runnable {
    private static final long serialVersionUID = 786994795061867455L;
    boolean done;
    final C7781OooO downstream;
    volatile boolean gate;
    final long timeout;
    final TimeUnit unit;
    Wja3o2vx62 upstream;
    final C7794OooOOO0 worker;

    public ObservableThrottleFirstTimed$DebounceTimedObserver(C7781OooO oooO, long j, TimeUnit timeUnit, C7794OooOOO0 oooOOO0) {
        this.downstream = oooO;
        this.timeout = j;
        this.unit = timeUnit;
        this.worker = oooOOO0;
    }

    public void dispose() {
        this.upstream.dispose();
        this.worker.dispose();
    }

    public boolean isDisposed() {
        return this.worker.isDisposed();
    }

    public void onComplete() {
        if (!this.done) {
            this.done = true;
            this.downstream.onComplete();
            this.worker.dispose();
        }
    }

    public void onError(Throwable th) {
        if (this.done) {
            DxDJysLV5r.OooOOo(th);
            return;
        }
        this.done = true;
        this.downstream.onError(th);
        this.worker.dispose();
    }

    public void onNext(T t) {
        if (!this.gate && !this.done) {
            this.gate = true;
            this.downstream.onNext(t);
            Wja3o2vx62 wja3o2vx62 = (Wja3o2vx62) get();
            if (wja3o2vx62 != null) {
                wja3o2vx62.dispose();
            }
            DisposableHelper.replace(this, this.worker.Wja3o2vx62(this, this.timeout, this.unit));
        }
    }

    public void onSubscribe(Wja3o2vx62 wja3o2vx62) {
        if (DisposableHelper.validate(this.upstream, wja3o2vx62)) {
            this.upstream = wja3o2vx62;
            this.downstream.onSubscribe(this);
        }
    }

    public void run() {
        this.gate = false;
    }
}
