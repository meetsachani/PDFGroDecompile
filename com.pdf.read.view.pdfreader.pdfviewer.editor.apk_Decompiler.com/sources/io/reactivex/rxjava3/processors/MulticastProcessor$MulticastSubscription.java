package io.reactivex.rxjava3.processors;

import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicLong;
import oOOO0O0O.o0O000oo.C3595DxDJysLV5r;
import oOOO0O0O.oO0o0o0o.C8145DxDJysLV5r;
import oOOO0O0O.oOOOOOoo.DxDJysLV5r;
import oOOO0O0O.oOOOOOoo.eyd3OXAZgV;

final class MulticastProcessor$MulticastSubscription<T> extends AtomicLong implements DxDJysLV5r {
    private static final long serialVersionUID = -363282618957264509L;
    final eyd3OXAZgV downstream;
    long emitted;
    final C8145DxDJysLV5r parent;

    public MulticastProcessor$MulticastSubscription(eyd3OXAZgV eyd3oxazgv, C8145DxDJysLV5r dxDJysLV5r) {
        this.downstream = eyd3oxazgv;
    }

    public void cancel() {
        if (getAndSet(Long.MIN_VALUE) != Long.MIN_VALUE) {
            throw null;
        }
    }

    public void onComplete() {
        if (get() != Long.MIN_VALUE) {
            this.downstream.onComplete();
        }
    }

    public void onError(Throwable th) {
        if (get() != Long.MIN_VALUE) {
            this.downstream.onError(th);
        }
    }

    public void onNext(T t) {
        if (get() != Long.MIN_VALUE) {
            this.emitted++;
            this.downstream.onNext(t);
        }
    }

    public void request(long j) {
        if (SubscriptionHelper.validate(j)) {
            long OooO0Oo = C3595DxDJysLV5r.OooO0Oo(this, j);
            if (OooO0Oo != Long.MIN_VALUE && OooO0Oo != Long.MAX_VALUE) {
                throw null;
            }
        }
    }
}
