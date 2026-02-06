package io.reactivex.processors;

import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicLong;
import oOOO0O0O.oO0o000.C8075DxDJysLV5r;
import oOOO0O0O.oOOOOOoo.DxDJysLV5r;
import oOOO0O0O.oOOOOOoo.eyd3OXAZgV;

final class MulticastProcessor$MulticastSubscription<T> extends AtomicLong implements DxDJysLV5r {
    private static final long serialVersionUID = -363282618957264509L;
    final eyd3OXAZgV downstream;
    long emitted;
    final C8075DxDJysLV5r parent;

    public MulticastProcessor$MulticastSubscription(eyd3OXAZgV eyd3oxazgv, C8075DxDJysLV5r dxDJysLV5r) {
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
        long j2;
        long j3;
        if (SubscriptionHelper.validate(j)) {
            do {
                j2 = get();
                if (j2 != Long.MIN_VALUE) {
                    j3 = Long.MAX_VALUE;
                    if (j2 != Long.MAX_VALUE) {
                        long j4 = j2 + j;
                        if (j4 >= 0) {
                            j3 = j4;
                        }
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            } while (!compareAndSet(j2, j3));
            throw null;
        }
    }
}
