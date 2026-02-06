package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.disposables.SequentialDisposable;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.HISPj7KHQ7;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.o0O0Oo.C3813Wja3o2vx62;
import oOOO0O0O.oO0OOO0.C7794OooOOO0;
import oOOO0O0O.oO0OOO0.C7800SJowARcXwM;
import oOOO0O0O.oO0OOOO0.Wja3o2vx62;
import oOOO0O0O.oO0Oo0o0.C7931OooOOo;
import oOOO0O0O.oOOOOOoo.DxDJysLV5r;
import oOOO0O0O.oOOOOOoo.eyd3OXAZgV;

final class FlowableTimeoutTimed$TimeoutSubscriber<T> extends AtomicLong implements C7800SJowARcXwM, DxDJysLV5r, C7931OooOOo {
    private static final long serialVersionUID = 3764492702657003550L;
    final eyd3OXAZgV downstream;
    final AtomicLong requested = new AtomicLong();
    final SequentialDisposable task = new SequentialDisposable();
    final long timeout;
    final TimeUnit unit;
    final AtomicReference<DxDJysLV5r> upstream = new AtomicReference<>();
    final C7794OooOOO0 worker;

    public FlowableTimeoutTimed$TimeoutSubscriber(eyd3OXAZgV eyd3oxazgv, long j, TimeUnit timeUnit, C7794OooOOO0 oooOOO0) {
        this.downstream = eyd3oxazgv;
        this.timeout = j;
        this.unit = timeUnit;
        this.worker = oooOOO0;
    }

    public void cancel() {
        SubscriptionHelper.cancel(this.upstream);
        this.worker.dispose();
    }

    public void onComplete() {
        if (getAndSet(Long.MAX_VALUE) != Long.MAX_VALUE) {
            this.task.dispose();
            this.downstream.onComplete();
            this.worker.dispose();
        }
    }

    public void onError(Throwable th) {
        if (getAndSet(Long.MAX_VALUE) != Long.MAX_VALUE) {
            this.task.dispose();
            this.downstream.onError(th);
            this.worker.dispose();
            return;
        }
        oOOO0O0O.o0000O0.DxDJysLV5r.OooOOo(th);
    }

    public void onNext(T t) {
        long j = get();
        if (j != Long.MAX_VALUE) {
            long j2 = 1 + j;
            if (compareAndSet(j, j2)) {
                ((Wja3o2vx62) this.task.get()).dispose();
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
            this.downstream.onError(new TimeoutException(HISPj7KHQ7.eyd3OXAZgV(this.timeout, this.unit)));
            this.worker.dispose();
        }
    }

    public void request(long j) {
        SubscriptionHelper.deferredRequest(this.upstream, this.requested, j);
    }

    public void startTimeout(long j) {
        this.task.replace(this.worker.Wja3o2vx62(new C3813Wja3o2vx62(j, (Object) this, 2), this.timeout, this.unit));
    }
}
