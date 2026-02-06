package io.reactivex.internal.operators.flowable;

import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.SequentialDisposable;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62;
import oOOO0O0O.oO0OOO0.C7793OooOOO;
import oOOO0O0O.oO0OOO0.C7800SJowARcXwM;
import oOOO0O0O.oOOOOOoo.DxDJysLV5r;
import oOOO0O0O.oOOOOOoo.eyd3OXAZgV;

abstract class FlowableSampleTimed$SampleTimedSubscriber<T> extends AtomicReference<T> implements C7800SJowARcXwM, DxDJysLV5r, Runnable {
    private static final long serialVersionUID = -3517602651313910099L;
    final eyd3OXAZgV downstream;
    final long period;
    final AtomicLong requested = new AtomicLong();
    final C7793OooOOO scheduler;
    final SequentialDisposable timer = new SequentialDisposable();
    final TimeUnit unit;
    DxDJysLV5r upstream;

    public FlowableSampleTimed$SampleTimedSubscriber(eyd3OXAZgV eyd3oxazgv, long j, TimeUnit timeUnit, C7793OooOOO oooOOO) {
        this.downstream = eyd3oxazgv;
        this.period = j;
        this.unit = timeUnit;
        this.scheduler = oooOOO;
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
            C4651Wja3o2vx62.OoooO(this.requested, 1);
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
            SequentialDisposable sequentialDisposable = this.timer;
            C7793OooOOO oooOOO = this.scheduler;
            long j = this.period;
            sequentialDisposable.replace(oooOOO.BsUTWEAMAI(this, j, j, this.unit));
            dxDJysLV5r.request(Long.MAX_VALUE);
        }
    }

    public void request(long j) {
        if (SubscriptionHelper.validate(j)) {
            C4651Wja3o2vx62.SJowARcXwM(this.requested, j);
        }
    }
}
