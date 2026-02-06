package io.reactivex.rxjava3.internal.operators.flowable;

import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.oO0o0O00.C8096eyd3OXAZgV;
import oOOO0O0O.oO0o0o0.C8137HISPj7KHQ7;
import oOOO0O0O.oOOOOOoo.DxDJysLV5r;
import oOOO0O0O.oOOOOOoo.eyd3OXAZgV;

final class FlowableWithLatestFrom$WithLatestFromSubscriber<T, U, R> extends AtomicReference<U> implements C8137HISPj7KHQ7, DxDJysLV5r {
    private static final long serialVersionUID = -312246233408980075L;
    final C8096eyd3OXAZgV combiner;
    final eyd3OXAZgV downstream;
    final AtomicReference<DxDJysLV5r> other = new AtomicReference<>();
    final AtomicLong requested = new AtomicLong();
    final AtomicReference<DxDJysLV5r> upstream = new AtomicReference<>();

    public FlowableWithLatestFrom$WithLatestFromSubscriber(eyd3OXAZgV eyd3oxazgv, C8096eyd3OXAZgV eyd3oxazgv2) {
        this.downstream = eyd3oxazgv;
        this.combiner = eyd3oxazgv2;
    }

    public void cancel() {
        SubscriptionHelper.cancel(this.upstream);
        SubscriptionHelper.cancel(this.other);
    }

    public void onComplete() {
        SubscriptionHelper.cancel(this.other);
        this.downstream.onComplete();
    }

    public void onError(Throwable th) {
        SubscriptionHelper.cancel(this.other);
        this.downstream.onError(th);
    }

    public void onNext(T t) {
        if (!tryOnNext(t)) {
            this.upstream.get().request(1);
        }
    }

    public void onSubscribe(DxDJysLV5r dxDJysLV5r) {
        SubscriptionHelper.deferredSetOnce(this.upstream, this.requested, dxDJysLV5r);
    }

    public void otherError(Throwable th) {
        SubscriptionHelper.cancel(this.upstream);
        this.downstream.onError(th);
    }

    public void request(long j) {
        SubscriptionHelper.deferredRequest(this.upstream, this.requested, j);
    }

    public boolean setOther(DxDJysLV5r dxDJysLV5r) {
        return SubscriptionHelper.setOnce(this.other, dxDJysLV5r);
    }

    public boolean tryOnNext(T t) {
        Object obj = get();
        if (obj != null) {
            try {
                Object apply = this.combiner.apply(t, obj);
                Objects.requireNonNull(apply, "The combiner returned a null value");
                this.downstream.onNext(apply);
                return true;
            } catch (Throwable th) {
                C3607eyd3OXAZgV.Oooo0OO(th);
                cancel();
                this.downstream.onError(th);
            }
        }
        return false;
    }
}
