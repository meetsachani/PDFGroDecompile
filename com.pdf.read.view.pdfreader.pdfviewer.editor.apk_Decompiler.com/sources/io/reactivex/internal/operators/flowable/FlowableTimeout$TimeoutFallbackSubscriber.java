package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.disposables.SequentialDisposable;
import io.reactivex.internal.subscriptions.SubscriptionArbiter;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.oO0OOO0.C7800SJowARcXwM;
import oOOO0O0O.oO0OOo0.C7867SJowARcXwM;
import oOOO0O0O.oO0OOoO.C7880Wja3o2vx62;
import oOOO0O0O.oO0Oo0o0.C7930OooOOOo;
import oOOO0O0O.oO0Oo0o0.C7932OooOOo0;
import oOOO0O0O.oOOOOOoo.DxDJysLV5r;
import oOOO0O0O.oOOOOOoo.Wja3o2vx62;
import oOOO0O0O.oOOOOOoo.eyd3OXAZgV;

final class FlowableTimeout$TimeoutFallbackSubscriber<T> extends SubscriptionArbiter implements C7800SJowARcXwM, C7930OooOOOo {
    private static final long serialVersionUID = 3764492702657003550L;
    long consumed;
    final eyd3OXAZgV downstream;
    Wja3o2vx62 fallback;
    final AtomicLong index;
    final C7867SJowARcXwM itemTimeoutIndicator;
    final SequentialDisposable task = new SequentialDisposable();
    final AtomicReference<DxDJysLV5r> upstream = new AtomicReference<>();

    public FlowableTimeout$TimeoutFallbackSubscriber(eyd3OXAZgV eyd3oxazgv, C7867SJowARcXwM sJowARcXwM, Wja3o2vx62 wja3o2vx62) {
        super(true);
        this.downstream = eyd3oxazgv;
        this.itemTimeoutIndicator = sJowARcXwM;
        this.fallback = wja3o2vx62;
        this.index = new AtomicLong();
    }

    public void cancel() {
        super.cancel();
        this.task.dispose();
    }

    public void onComplete() {
        if (this.index.getAndSet(Long.MAX_VALUE) != Long.MAX_VALUE) {
            this.task.dispose();
            this.downstream.onComplete();
            this.task.dispose();
        }
    }

    public void onError(Throwable th) {
        if (this.index.getAndSet(Long.MAX_VALUE) != Long.MAX_VALUE) {
            this.task.dispose();
            this.downstream.onError(th);
            this.task.dispose();
            return;
        }
        oOOO0O0O.o0000O0.DxDJysLV5r.OooOOo(th);
    }

    public void onNext(T t) {
        long j = this.index.get();
        if (j != Long.MAX_VALUE) {
            long j2 = j + 1;
            if (this.index.compareAndSet(j, j2)) {
                oOOO0O0O.oO0OOOO0.Wja3o2vx62 wja3o2vx62 = (oOOO0O0O.oO0OOOO0.Wja3o2vx62) this.task.get();
                if (wja3o2vx62 != null) {
                    wja3o2vx62.dispose();
                }
                this.consumed++;
                this.downstream.onNext(t);
                try {
                    Object apply = this.itemTimeoutIndicator.apply(t);
                    C7880Wja3o2vx62.Wja3o2vx62(apply, "The itemTimeoutIndicator returned a null Publisher.");
                    Wja3o2vx62 wja3o2vx622 = (Wja3o2vx62) apply;
                    FlowableTimeout$TimeoutConsumer flowableTimeout$TimeoutConsumer = new FlowableTimeout$TimeoutConsumer(j2, this);
                    if (this.task.replace(flowableTimeout$TimeoutConsumer)) {
                        wja3o2vx622.subscribe(flowableTimeout$TimeoutConsumer);
                    }
                } catch (Throwable th) {
                    oOOO0O0O.o0000O0.DxDJysLV5r.OooOoo0(th);
                    this.upstream.get().cancel();
                    this.index.getAndSet(Long.MAX_VALUE);
                    this.downstream.onError(th);
                }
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
            Wja3o2vx62 wja3o2vx62 = this.fallback;
            this.fallback = null;
            long j2 = this.consumed;
            if (j2 != 0) {
                produced(j2);
            }
            wja3o2vx62.subscribe(new C7932OooOOo0(this.downstream, this));
        }
    }

    public void onTimeoutError(long j, Throwable th) {
        if (this.index.compareAndSet(j, Long.MAX_VALUE)) {
            SubscriptionHelper.cancel(this.upstream);
            this.downstream.onError(th);
            return;
        }
        oOOO0O0O.o0000O0.DxDJysLV5r.OooOOo(th);
    }

    public void startFirstTimeout(Wja3o2vx62 wja3o2vx62) {
        if (wja3o2vx62 != null) {
            FlowableTimeout$TimeoutConsumer flowableTimeout$TimeoutConsumer = new FlowableTimeout$TimeoutConsumer(0, this);
            if (this.task.replace(flowableTimeout$TimeoutConsumer)) {
                wja3o2vx62.subscribe(flowableTimeout$TimeoutConsumer);
            }
        }
    }
}
