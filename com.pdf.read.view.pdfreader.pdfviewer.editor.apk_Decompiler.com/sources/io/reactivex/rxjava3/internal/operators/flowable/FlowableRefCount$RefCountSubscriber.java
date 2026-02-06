package io.reactivex.rxjava3.internal.operators.flowable;

import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicBoolean;
import oOOO0O0O.oO0o000O.R7N8DF4OVS;
import oOOO0O0O.oO0o0OO0.C8114cWbN6pumKk;
import oOOO0O0O.oO0oOO0O.C8252OooO0OO;
import oOOO0O0O.oOOOOOoo.DxDJysLV5r;
import oOOO0O0O.oOOOOOoo.eyd3OXAZgV;

final class FlowableRefCount$RefCountSubscriber<T> extends AtomicBoolean implements R7N8DF4OVS, DxDJysLV5r {
    private static final long serialVersionUID = -7419642935409022375L;
    final FlowableRefCount$RefConnection connection;
    final eyd3OXAZgV downstream;
    final C8114cWbN6pumKk parent;
    DxDJysLV5r upstream;

    public FlowableRefCount$RefCountSubscriber(eyd3OXAZgV eyd3oxazgv, C8114cWbN6pumKk cwbn6pumkk, FlowableRefCount$RefConnection flowableRefCount$RefConnection) {
        this.downstream = eyd3oxazgv;
        this.connection = flowableRefCount$RefConnection;
    }

    public void cancel() {
        this.upstream.cancel();
        if (compareAndSet(false, true)) {
            throw null;
        }
    }

    public void onComplete() {
        if (compareAndSet(false, true)) {
            throw null;
        }
    }

    public void onError(Throwable th) {
        if (!compareAndSet(false, true)) {
            C8252OooO0OO.OooOo00(th);
            return;
        }
        throw null;
    }

    public void onNext(T t) {
        this.downstream.onNext(t);
    }

    public void onSubscribe(DxDJysLV5r dxDJysLV5r) {
        if (SubscriptionHelper.validate(this.upstream, dxDJysLV5r)) {
            this.upstream = dxDJysLV5r;
            this.downstream.onSubscribe(this);
        }
    }

    public void request(long j) {
        this.upstream.request(j);
    }
}
