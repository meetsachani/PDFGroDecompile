package io.reactivex.rxjava3.internal.operators.observable;

import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.oO0o000O.C8081OooO0Oo;
import oOOO0O0O.oO0o000O.OooO0o;
import oOOO0O0O.ooOOoOoo.C9997Wja3o2vx62;

abstract class ObservableSampleTimed$SampleTimedObserver<T> extends AtomicReference<T> implements C8081OooO0Oo, C9997Wja3o2vx62, Runnable {
    private static final long serialVersionUID = -3517602651313910099L;
    final C8081OooO0Oo downstream;
    final long period;
    final OooO0o scheduler;
    final AtomicReference<C9997Wja3o2vx62> timer = new AtomicReference<>();
    final TimeUnit unit;
    C9997Wja3o2vx62 upstream;

    public ObservableSampleTimed$SampleTimedObserver(C8081OooO0Oo oooO0Oo, long j, TimeUnit timeUnit, OooO0o oooO0o) {
        this.downstream = oooO0Oo;
        this.period = j;
        this.unit = timeUnit;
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

    public void onSubscribe(C9997Wja3o2vx62 wja3o2vx62) {
        if (DisposableHelper.validate(this.upstream, wja3o2vx62)) {
            this.upstream = wja3o2vx62;
            this.downstream.onSubscribe(this);
            throw null;
        }
    }
}
