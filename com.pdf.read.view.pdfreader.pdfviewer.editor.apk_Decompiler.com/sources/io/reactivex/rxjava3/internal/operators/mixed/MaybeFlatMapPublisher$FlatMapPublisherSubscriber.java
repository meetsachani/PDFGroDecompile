package io.reactivex.rxjava3.internal.operators.mixed;

import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.oO0o000O.R7N8DF4OVS;
import oOOO0O0O.oO0o000O.cWbN6pumKk;
import oOOO0O0O.oO0o0O00.SJowARcXwM;
import oOOO0O0O.oOOOOOoo.DxDJysLV5r;
import oOOO0O0O.oOOOOOoo.Wja3o2vx62;
import oOOO0O0O.oOOOOOoo.eyd3OXAZgV;
import oOOO0O0O.ooOOoOoo.C9997Wja3o2vx62;

final class MaybeFlatMapPublisher$FlatMapPublisherSubscriber<T, R> extends AtomicReference<DxDJysLV5r> implements R7N8DF4OVS, cWbN6pumKk, DxDJysLV5r {
    private static final long serialVersionUID = -8948264376121066672L;
    final eyd3OXAZgV downstream;
    final SJowARcXwM mapper;
    final AtomicLong requested = new AtomicLong();
    C9997Wja3o2vx62 upstream;

    public MaybeFlatMapPublisher$FlatMapPublisherSubscriber(eyd3OXAZgV eyd3oxazgv, SJowARcXwM sJowARcXwM) {
        this.downstream = eyd3oxazgv;
        this.mapper = sJowARcXwM;
    }

    public void cancel() {
        this.upstream.dispose();
        SubscriptionHelper.cancel(this);
    }

    public void onComplete() {
        this.downstream.onComplete();
    }

    public void onError(Throwable th) {
        this.downstream.onError(th);
    }

    public void onNext(R r) {
        this.downstream.onNext(r);
    }

    public void onSubscribe(C9997Wja3o2vx62 wja3o2vx62) {
        if (DisposableHelper.validate(this.upstream, wja3o2vx62)) {
            this.upstream = wja3o2vx62;
            this.downstream.onSubscribe(this);
        }
    }

    public void onSuccess(T t) {
        try {
            Object apply = this.mapper.apply(t);
            Objects.requireNonNull(apply, "The mapper returned a null Publisher");
            Wja3o2vx62 wja3o2vx62 = (Wja3o2vx62) apply;
            if (get() != SubscriptionHelper.CANCELLED) {
                wja3o2vx62.subscribe(this);
            }
        } catch (Throwable th) {
            C3607eyd3OXAZgV.Oooo0OO(th);
            this.downstream.onError(th);
        }
    }

    public void request(long j) {
        SubscriptionHelper.deferredRequest(this, this.requested, j);
    }

    public void onSubscribe(DxDJysLV5r dxDJysLV5r) {
        SubscriptionHelper.deferredSetOnce(this, this.requested, dxDJysLV5r);
    }
}
