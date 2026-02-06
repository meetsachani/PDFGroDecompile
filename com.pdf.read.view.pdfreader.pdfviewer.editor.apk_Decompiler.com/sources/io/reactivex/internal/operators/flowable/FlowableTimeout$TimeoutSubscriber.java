package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.disposables.SequentialDisposable;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.oO0OOO0.C7800SJowARcXwM;
import oOOO0O0O.oO0OOOO0.Wja3o2vx62;
import oOOO0O0O.oO0OOo0.C7867SJowARcXwM;
import oOOO0O0O.oO0OOoO.C7880Wja3o2vx62;
import oOOO0O0O.oO0Oo0o0.C7930OooOOOo;
import oOOO0O0O.oOOOOOoo.DxDJysLV5r;
import oOOO0O0O.oOOOOOoo.eyd3OXAZgV;

final class FlowableTimeout$TimeoutSubscriber<T> extends AtomicLong implements C7800SJowARcXwM, DxDJysLV5r, C7930OooOOOo {
    private static final long serialVersionUID = 3764492702657003550L;
    final eyd3OXAZgV downstream;
    final C7867SJowARcXwM itemTimeoutIndicator;
    final AtomicLong requested = new AtomicLong();
    final SequentialDisposable task = new SequentialDisposable();
    final AtomicReference<DxDJysLV5r> upstream = new AtomicReference<>();

    public FlowableTimeout$TimeoutSubscriber(eyd3OXAZgV eyd3oxazgv, C7867SJowARcXwM sJowARcXwM) {
        this.downstream = eyd3oxazgv;
        this.itemTimeoutIndicator = sJowARcXwM;
    }

    public void cancel() {
        SubscriptionHelper.cancel(this.upstream);
        this.task.dispose();
    }

    public void onComplete() {
        if (getAndSet(Long.MAX_VALUE) != Long.MAX_VALUE) {
            this.task.dispose();
            this.downstream.onComplete();
        }
    }

    public void onError(Throwable th) {
        if (getAndSet(Long.MAX_VALUE) != Long.MAX_VALUE) {
            this.task.dispose();
            this.downstream.onError(th);
            return;
        }
        oOOO0O0O.o0000O0.DxDJysLV5r.OooOOo(th);
    }

    public void onNext(T t) {
        long j = get();
        if (j != Long.MAX_VALUE) {
            long j2 = 1 + j;
            if (compareAndSet(j, j2)) {
                Wja3o2vx62 wja3o2vx62 = (Wja3o2vx62) this.task.get();
                if (wja3o2vx62 != null) {
                    wja3o2vx62.dispose();
                }
                this.downstream.onNext(t);
                try {
                    Object apply = this.itemTimeoutIndicator.apply(t);
                    C7880Wja3o2vx62.Wja3o2vx62(apply, "The itemTimeoutIndicator returned a null Publisher.");
                    oOOO0O0O.oOOOOOoo.Wja3o2vx62 wja3o2vx622 = (oOOO0O0O.oOOOOOoo.Wja3o2vx62) apply;
                    FlowableTimeout$TimeoutConsumer flowableTimeout$TimeoutConsumer = new FlowableTimeout$TimeoutConsumer(j2, this);
                    if (this.task.replace(flowableTimeout$TimeoutConsumer)) {
                        wja3o2vx622.subscribe(flowableTimeout$TimeoutConsumer);
                    }
                } catch (Throwable th) {
                    oOOO0O0O.o0000O0.DxDJysLV5r.OooOoo0(th);
                    this.upstream.get().cancel();
                    getAndSet(Long.MAX_VALUE);
                    this.downstream.onError(th);
                }
            }
        }
    }

    public void onSubscribe(DxDJysLV5r dxDJysLV5r) {
        SubscriptionHelper.deferredSetOnce(this.upstream, this.requested, dxDJysLV5r);
    }

    public void onTimeout(long j) {
        if (compareAndSet(j, Long.MAX_VALUE)) {
            SubscriptionHelper.cancel(this.upstream);
            this.downstream.onError(new TimeoutException());
        }
    }

    public void onTimeoutError(long j, Throwable th) {
        if (compareAndSet(j, Long.MAX_VALUE)) {
            SubscriptionHelper.cancel(this.upstream);
            this.downstream.onError(th);
            return;
        }
        oOOO0O0O.o0000O0.DxDJysLV5r.OooOOo(th);
    }

    public void request(long j) {
        SubscriptionHelper.deferredRequest(this.upstream, this.requested, j);
    }

    public void startFirstTimeout(oOOO0O0O.oOOOOOoo.Wja3o2vx62 wja3o2vx62) {
        if (wja3o2vx62 != null) {
            FlowableTimeout$TimeoutConsumer flowableTimeout$TimeoutConsumer = new FlowableTimeout$TimeoutConsumer(0, this);
            if (this.task.replace(flowableTimeout$TimeoutConsumer)) {
                wja3o2vx62.subscribe(flowableTimeout$TimeoutConsumer);
            }
        }
    }
}
