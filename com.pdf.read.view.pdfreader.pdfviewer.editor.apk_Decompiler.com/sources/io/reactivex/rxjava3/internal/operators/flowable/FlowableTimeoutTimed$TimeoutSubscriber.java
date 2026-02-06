package io.reactivex.rxjava3.internal.operators.flowable;

import io.reactivex.rxjava3.internal.disposables.SequentialDisposable;
import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import io.reactivex.rxjava3.internal.util.HISPj7KHQ7;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.oO0o000O.C8082OooO0o0;
import oOOO0O0O.oO0o000O.R7N8DF4OVS;
import oOOO0O0O.oO0o0OO0.C8105OooO0O0;
import oOOO0O0O.oO0oOO0O.C8252OooO0OO;
import oOOO0O0O.oOOOOOoo.DxDJysLV5r;
import oOOO0O0O.oOOOOOoo.eyd3OXAZgV;
import oOOO0O0O.ooOOoOoo.C9997Wja3o2vx62;

final class FlowableTimeoutTimed$TimeoutSubscriber<T> extends AtomicLong implements R7N8DF4OVS, DxDJysLV5r, C8105OooO0O0 {
    private static final long serialVersionUID = 3764492702657003550L;
    final eyd3OXAZgV downstream;
    final AtomicLong requested = new AtomicLong();
    final SequentialDisposable task = new SequentialDisposable();
    final long timeout;
    final TimeUnit unit;
    final AtomicReference<DxDJysLV5r> upstream = new AtomicReference<>();
    final C8082OooO0o0 worker;

    public FlowableTimeoutTimed$TimeoutSubscriber(eyd3OXAZgV eyd3oxazgv, long j, TimeUnit timeUnit, C8082OooO0o0 oooO0o0) {
        this.downstream = eyd3oxazgv;
        this.timeout = j;
        this.unit = timeUnit;
    }

    public void cancel() {
        SubscriptionHelper.cancel(this.upstream);
        throw null;
    }

    public void onComplete() {
        if (getAndSet(Long.MAX_VALUE) != Long.MAX_VALUE) {
            this.task.dispose();
            this.downstream.onComplete();
            throw null;
        }
    }

    public void onError(Throwable th) {
        if (getAndSet(Long.MAX_VALUE) == Long.MAX_VALUE) {
            C8252OooO0OO.OooOo00(th);
            return;
        }
        this.task.dispose();
        this.downstream.onError(th);
        throw null;
    }

    public void onNext(T t) {
        long j = get();
        if (j != Long.MAX_VALUE) {
            long j2 = 1 + j;
            if (compareAndSet(j, j2)) {
                ((C9997Wja3o2vx62) this.task.get()).dispose();
                this.downstream.onNext(t);
                startTimeout(j2);
            }
        }
    }

    public void onSubscribe(DxDJysLV5r dxDJysLV5r) {
        SubscriptionHelper.deferredSetOnce(this.upstream, this.requested, dxDJysLV5r);
    }

    public void onTimeout(long j) {
        if (compareAndSet(j, Long.MAX_VALUE)) {
            SubscriptionHelper.cancel(this.upstream);
            this.downstream.onError(new TimeoutException(HISPj7KHQ7.DxDJysLV5r(this.timeout, this.unit)));
            throw null;
        }
    }

    public void request(long j) {
        SubscriptionHelper.deferredRequest(this.upstream, this.requested, j);
    }

    public void startTimeout(long j) {
        throw null;
    }
}
