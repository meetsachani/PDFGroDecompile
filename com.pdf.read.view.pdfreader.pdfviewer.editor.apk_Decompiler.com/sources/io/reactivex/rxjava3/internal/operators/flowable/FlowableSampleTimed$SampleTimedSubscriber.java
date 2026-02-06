package io.reactivex.rxjava3.internal.operators.flowable;

import io.reactivex.rxjava3.exceptions.MissingBackpressureException;
import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import io.reactivex.rxjava3.internal.disposables.SequentialDisposable;
import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.o0O000oo.C3595DxDJysLV5r;
import oOOO0O0O.oO0o000O.OooO0o;
import oOOO0O0O.oO0o000O.R7N8DF4OVS;
import oOOO0O0O.oOOOOOoo.DxDJysLV5r;
import oOOO0O0O.oOOOOOoo.eyd3OXAZgV;

abstract class FlowableSampleTimed$SampleTimedSubscriber<T> extends AtomicReference<T> implements R7N8DF4OVS, DxDJysLV5r, Runnable {
    private static final long serialVersionUID = -3517602651313910099L;
    final eyd3OXAZgV downstream;
    final long period;
    final AtomicLong requested = new AtomicLong();
    final OooO0o scheduler;
    final SequentialDisposable timer = new SequentialDisposable();
    final TimeUnit unit;
    DxDJysLV5r upstream;

    public FlowableSampleTimed$SampleTimedSubscriber(eyd3OXAZgV eyd3oxazgv, long j, TimeUnit timeUnit, OooO0o oooO0o) {
        this.downstream = eyd3oxazgv;
        this.period = j;
        this.unit = timeUnit;
    }

    public void cancel() {
        cancelTimer();
        this.upstream.cancel();
    }

    public void cancelTimer() {
        DisposableHelper.dispose(this.timer);
    }

    public abstract void complete();

    public void emit() {
        Object andSet = getAndSet((Object) null);
        if (andSet == null) {
            return;
        }
        if (this.requested.get() != 0) {
            this.downstream.onNext(andSet);
            C3595DxDJysLV5r.Oooo0o(this.requested, 1);
            return;
        }
        cancel();
        this.downstream.onError(new MissingBackpressureException("Couldn't emit value due to lack of requests!"));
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

    public void onSubscribe(DxDJysLV5r dxDJysLV5r) {
        if (SubscriptionHelper.validate(this.upstream, dxDJysLV5r)) {
            this.upstream = dxDJysLV5r;
            this.downstream.onSubscribe(this);
            throw null;
        }
    }

    public void request(long j) {
        if (SubscriptionHelper.validate(j)) {
            C3595DxDJysLV5r.OooO0OO(this.requested, j);
        }
    }
}
