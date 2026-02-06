package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.disposables.SequentialDisposable;
import io.reactivex.internal.subscriptions.SubscriptionArbiter;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.o0O0Oo.C3813Wja3o2vx62;
import oOOO0O0O.oO0OOO0.C7794OooOOO0;
import oOOO0O0O.oO0OOO0.C7800SJowARcXwM;
import oOOO0O0O.oO0Oo0o0.C7931OooOOo;
import oOOO0O0O.oO0Oo0o0.C7932OooOOo0;
import oOOO0O0O.oOOOOOoo.DxDJysLV5r;
import oOOO0O0O.oOOOOOoo.Wja3o2vx62;
import oOOO0O0O.oOOOOOoo.eyd3OXAZgV;

final class FlowableTimeoutTimed$TimeoutFallbackSubscriber<T> extends SubscriptionArbiter implements C7800SJowARcXwM, C7931OooOOo {
    private static final long serialVersionUID = 3764492702657003550L;
    long consumed;
    final eyd3OXAZgV downstream;
    Wja3o2vx62 fallback;
    final AtomicLong index = new AtomicLong();
    final SequentialDisposable task = new SequentialDisposable();
    final long timeout;
    final TimeUnit unit;
    final AtomicReference<DxDJysLV5r> upstream = new AtomicReference<>();
    final C7794OooOOO0 worker;

    public FlowableTimeoutTimed$TimeoutFallbackSubscriber(eyd3OXAZgV eyd3oxazgv, long j, TimeUnit timeUnit, C7794OooOOO0 oooOOO0, Wja3o2vx62 wja3o2vx62) {
        super(true);
        this.downstream = eyd3oxazgv;
        this.timeout = j;
        this.unit = timeUnit;
        this.worker = oooOOO0;
        this.fallback = wja3o2vx62;
    }

    public void cancel() {
        super.cancel();
        this.worker.dispose();
    }

    public void onComplete() {
        if (this.index.getAndSet(Long.MAX_VALUE) != Long.MAX_VALUE) {
            this.task.dispose();
            this.downstream.onComplete();
            this.worker.dispose();
        }
    }

    public void onError(Throwable th) {
        if (this.index.getAndSet(Long.MAX_VALUE) != Long.MAX_VALUE) {
            this.task.dispose();
            this.downstream.onError(th);
            this.worker.dispose();
            return;
        }
        oOOO0O0O.o0000O0.DxDJysLV5r.OooOOo(th);
    }

    public void onNext(T t) {
        long j = this.index.get();
        if (j != Long.MAX_VALUE) {
            long j2 = j + 1;
            if (this.index.compareAndSet(j, j2)) {
                ((oOOO0O0O.oO0OOOO0.Wja3o2vx62) this.task.get()).dispose();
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
            wja3o2vx62.subscribe(new C7932OooOOo0(this.downstream, this));
            this.worker.dispose();
        }
    }

    public void startTimeout(long j) {
        this.task.replace(this.worker.Wja3o2vx62(new C3813Wja3o2vx62(j, (Object) this, 2), this.timeout, this.unit));
    }
}
