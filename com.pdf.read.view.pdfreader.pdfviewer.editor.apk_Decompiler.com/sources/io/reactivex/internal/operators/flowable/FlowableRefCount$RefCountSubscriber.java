package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicBoolean;
import oOOO0O0O.oO0OOO0.C7800SJowARcXwM;
import oOOO0O0O.oO0Oo0o0.OooOOO0;
import oOOO0O0O.oOOOOOoo.DxDJysLV5r;
import oOOO0O0O.oOOOOOoo.eyd3OXAZgV;

final class FlowableRefCount$RefCountSubscriber<T> extends AtomicBoolean implements C7800SJowARcXwM, DxDJysLV5r {
    private static final long serialVersionUID = -7419642935409022375L;
    final FlowableRefCount$RefConnection connection;
    final eyd3OXAZgV downstream;
    final OooOOO0 parent;
    DxDJysLV5r upstream;

    public FlowableRefCount$RefCountSubscriber(eyd3OXAZgV eyd3oxazgv, OooOOO0 oooOOO0, FlowableRefCount$RefConnection flowableRefCount$RefConnection) {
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
            oOOO0O0O.o0000O0.DxDJysLV5r.OooOOo(th);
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
