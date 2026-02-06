package io.reactivex.internal.operators.single;

import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.oO0OOO0.C7796OooOOOo;
import oOOO0O0O.oO0OOO0.C7800SJowARcXwM;
import oOOO0O0O.oO0OOOO0.Wja3o2vx62;
import oOOO0O0O.oO0OOo0.C7867SJowARcXwM;
import oOOO0O0O.oO0OOoO.C7880Wja3o2vx62;
import oOOO0O0O.oOOOOOoo.DxDJysLV5r;
import oOOO0O0O.oOOOOOoo.eyd3OXAZgV;

final class SingleFlatMapPublisher$SingleFlatMapPublisherObserver<S, T> extends AtomicLong implements C7796OooOOOo, C7800SJowARcXwM, DxDJysLV5r {
    private static final long serialVersionUID = 7759721921468635667L;
    Wja3o2vx62 disposable;
    final eyd3OXAZgV downstream;
    final C7867SJowARcXwM mapper;
    final AtomicReference<DxDJysLV5r> parent = new AtomicReference<>();

    public SingleFlatMapPublisher$SingleFlatMapPublisherObserver(eyd3OXAZgV eyd3oxazgv, C7867SJowARcXwM sJowARcXwM) {
        this.downstream = eyd3oxazgv;
        this.mapper = sJowARcXwM;
    }

    public void cancel() {
        this.disposable.dispose();
        SubscriptionHelper.cancel(this.parent);
    }

    public void onComplete() {
        this.downstream.onComplete();
    }

    public void onError(Throwable th) {
        this.downstream.onError(th);
    }

    public void onNext(T t) {
        this.downstream.onNext(t);
    }

    public void onSubscribe(Wja3o2vx62 wja3o2vx62) {
        this.disposable = wja3o2vx62;
        this.downstream.onSubscribe(this);
    }

    public void onSuccess(S s) {
        try {
            Object apply = this.mapper.apply(s);
            C7880Wja3o2vx62.Wja3o2vx62(apply, "the mapper returned a null Publisher");
            ((oOOO0O0O.oOOOOOoo.Wja3o2vx62) apply).subscribe(this);
        } catch (Throwable th) {
            oOOO0O0O.o0000O0.DxDJysLV5r.OooOoo0(th);
            this.downstream.onError(th);
        }
    }

    public void request(long j) {
        SubscriptionHelper.deferredRequest(this.parent, this, j);
    }

    public void onSubscribe(DxDJysLV5r dxDJysLV5r) {
        SubscriptionHelper.deferredSetOnce(this.parent, this, dxDJysLV5r);
    }
}
