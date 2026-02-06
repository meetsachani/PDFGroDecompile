package io.reactivex.rxjava3.internal.operators.flowable;

import io.reactivex.rxjava3.exceptions.MissingBackpressureException;
import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.o0O000oo.C3595DxDJysLV5r;
import oOOO0O0O.oO0o000O.R7N8DF4OVS;
import oOOO0O0O.oOOOOOoo.DxDJysLV5r;
import oOOO0O0O.oOOOOOoo.Wja3o2vx62;
import oOOO0O0O.oOOOOOoo.eyd3OXAZgV;

abstract class FlowableSamplePublisher$SamplePublisherSubscriber<T> extends AtomicReference<T> implements R7N8DF4OVS, DxDJysLV5r {
    private static final long serialVersionUID = -3517602651313910099L;
    final eyd3OXAZgV downstream;
    final AtomicReference<DxDJysLV5r> other = new AtomicReference<>();
    final AtomicLong requested = new AtomicLong();
    final Wja3o2vx62 sampler;
    DxDJysLV5r upstream;

    public FlowableSamplePublisher$SamplePublisherSubscriber(eyd3OXAZgV eyd3oxazgv, Wja3o2vx62 wja3o2vx62) {
        this.downstream = eyd3oxazgv;
        this.sampler = wja3o2vx62;
    }

    public void cancel() {
        SubscriptionHelper.cancel(this.other);
        this.upstream.cancel();
    }

    public void complete() {
        this.upstream.cancel();
        completion();
    }

    public abstract void completion();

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

    public void error(Throwable th) {
        this.upstream.cancel();
        this.downstream.onError(th);
    }

    public void onComplete() {
        SubscriptionHelper.cancel(this.other);
        completion();
    }

    public void onError(Throwable th) {
        SubscriptionHelper.cancel(this.other);
        this.downstream.onError(th);
    }

    public void onNext(T t) {
        lazySet(t);
    }

    public void onSubscribe(DxDJysLV5r dxDJysLV5r) {
        if (SubscriptionHelper.validate(this.upstream, dxDJysLV5r)) {
            this.upstream = dxDJysLV5r;
            this.downstream.onSubscribe(this);
            if (this.other.get() == null) {
                this.sampler.subscribe(new BsUTWEAMAI(this));
                dxDJysLV5r.request(Long.MAX_VALUE);
            }
        }
    }

    public void request(long j) {
        if (SubscriptionHelper.validate(j)) {
            C3595DxDJysLV5r.OooO0OO(this.requested, j);
        }
    }

    public abstract void run();

    public void setOther(DxDJysLV5r dxDJysLV5r) {
        SubscriptionHelper.setOnce(this.other, dxDJysLV5r, Long.MAX_VALUE);
    }
}
