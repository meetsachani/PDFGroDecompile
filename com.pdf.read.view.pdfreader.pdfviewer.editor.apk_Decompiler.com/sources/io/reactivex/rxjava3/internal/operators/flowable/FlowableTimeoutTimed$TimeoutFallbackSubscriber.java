package io.reactivex.rxjava3.internal.operators.flowable;

import io.reactivex.rxjava3.internal.disposables.SequentialDisposable;
import io.reactivex.rxjava3.internal.subscriptions.SubscriptionArbiter;
import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.oO0o000O.C8082OooO0o0;
import oOOO0O0O.oO0o000O.R7N8DF4OVS;
import oOOO0O0O.oO0o0OO0.C8104OooO00o;
import oOOO0O0O.oO0o0OO0.C8105OooO0O0;
import oOOO0O0O.oO0oOO0O.C8252OooO0OO;
import oOOO0O0O.oOOOOOoo.DxDJysLV5r;
import oOOO0O0O.oOOOOOoo.Wja3o2vx62;
import oOOO0O0O.oOOOOOoo.eyd3OXAZgV;
import oOOO0O0O.ooOOoOoo.C9997Wja3o2vx62;

final class FlowableTimeoutTimed$TimeoutFallbackSubscriber<T> extends SubscriptionArbiter implements R7N8DF4OVS, C8105OooO0O0 {
    private static final long serialVersionUID = 3764492702657003550L;
    long consumed;
    final eyd3OXAZgV downstream;
    Wja3o2vx62 fallback;
    final AtomicLong index = new AtomicLong();
    final SequentialDisposable task = new SequentialDisposable();
    final long timeout;
    final TimeUnit unit;
    final AtomicReference<DxDJysLV5r> upstream = new AtomicReference<>();
    final C8082OooO0o0 worker;

    public FlowableTimeoutTimed$TimeoutFallbackSubscriber(eyd3OXAZgV eyd3oxazgv, long j, TimeUnit timeUnit, C8082OooO0o0 oooO0o0, Wja3o2vx62 wja3o2vx62) {
        super(true);
        this.downstream = eyd3oxazgv;
        this.timeout = j;
        this.unit = timeUnit;
        this.fallback = wja3o2vx62;
    }

    public void cancel() {
        super.cancel();
        throw null;
    }

    public void onComplete() {
        if (this.index.getAndSet(Long.MAX_VALUE) != Long.MAX_VALUE) {
            this.task.dispose();
            this.downstream.onComplete();
            throw null;
        }
    }

    public void onError(Throwable th) {
        if (this.index.getAndSet(Long.MAX_VALUE) == Long.MAX_VALUE) {
            C8252OooO0OO.OooOo00(th);
            return;
        }
        this.task.dispose();
        this.downstream.onError(th);
        throw null;
    }

    public void onNext(T t) {
        long j = this.index.get();
        if (j != Long.MAX_VALUE) {
            long j2 = j + 1;
            if (this.index.compareAndSet(j, j2)) {
                ((C9997Wja3o2vx62) this.task.get()).dispose();
                this.consumed++;
                this.downstream.onNext(t);
                startTimeout(j2);
            }
        }
    }

    public void onSubscribe(DxDJysLV5r dxDJysLV5r) {
        if (SubscriptionHelper.setOnce(this.upstream, dxDJysLV5r)) {
            setSubscription(dxDJysLV5r);
        }
    }

    public void onTimeout(long j) {
        if (this.index.compareAndSet(j, Long.MAX_VALUE)) {
            SubscriptionHelper.cancel(this.upstream);
            long j2 = this.consumed;
            if (j2 != 0) {
                produced(j2);
            }
            Wja3o2vx62 wja3o2vx62 = this.fallback;
            this.fallback = null;
            wja3o2vx62.subscribe(new C8104OooO00o(this.downstream, this));
            throw null;
        }
    }

    public void startTimeout(long j) {
        throw null;
    }
}
