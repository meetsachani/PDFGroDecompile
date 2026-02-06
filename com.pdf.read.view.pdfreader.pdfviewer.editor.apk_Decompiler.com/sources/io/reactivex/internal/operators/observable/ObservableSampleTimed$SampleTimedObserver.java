package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.oO0OOO0.C7781OooO;
import oOOO0O0O.oO0OOO0.C7793OooOOO;
import oOOO0O0O.oO0OOOO0.Wja3o2vx62;

abstract class ObservableSampleTimed$SampleTimedObserver<T> extends AtomicReference<T> implements C7781OooO, Wja3o2vx62, Runnable {
    private static final long serialVersionUID = -3517602651313910099L;
    final C7781OooO downstream;
    final long period;
    final C7793OooOOO scheduler;
    final AtomicReference<Wja3o2vx62> timer = new AtomicReference<>();
    final TimeUnit unit;
    Wja3o2vx62 upstream;

    public ObservableSampleTimed$SampleTimedObserver(C7781OooO oooO, long j, TimeUnit timeUnit, C7793OooOOO oooOOO) {
        this.downstream = oooO;
        this.period = j;
        this.unit = timeUnit;
        this.scheduler = oooOOO;
    }

    public void cancelTimer() {
        DisposableHelper.dispose(this.timer);
    }

    public abstract void complete();

    public void dispose() {
        cancelTimer();
        this.upstream.dispose();
    }

    public void emit() {
        Object andSet = getAndSet((Object) null);
        if (andSet != null) {
            this.downstream.onNext(andSet);
        }
    }

    public boolean isDisposed() {
        return this.upstream.isDisposed();
    }

    public void onComplete() {
        cancelTimer();
        complete();
    }

    public void onError(Throwable th) {
        cancelTimer();
        this.downstream.onError(th);
    }

    public void onNext(T t) {
        lazySet(t);
    }

    public void onSubscribe(Wja3o2vx62 wja3o2vx62) {
        if (DisposableHelper.validate(this.upstream, wja3o2vx62)) {
            this.upstream = wja3o2vx62;
            this.downstream.onSubscribe(this);
            C7793OooOOO oooOOO = this.scheduler;
            long j = this.period;
            DisposableHelper.replace(this.timer, oooOOO.BsUTWEAMAI(this, j, j, this.unit));
        }
    }
}
