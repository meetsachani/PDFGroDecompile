package io.reactivex.processors;

import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicLong;
import oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62;
import oOOO0O0O.oO0o000.C8074BsUTWEAMAI;
import oOOO0O0O.oOOOOOoo.DxDJysLV5r;
import oOOO0O0O.oOOOOOoo.eyd3OXAZgV;

final class PublishProcessor$PublishSubscription<T> extends AtomicLong implements DxDJysLV5r {
    private static final long serialVersionUID = 3562861878281475070L;
    final eyd3OXAZgV downstream;
    final C8074BsUTWEAMAI parent;

    public PublishProcessor$PublishSubscription(eyd3OXAZgV eyd3oxazgv, C8074BsUTWEAMAI bsUTWEAMAI) {
        this.downstream = eyd3oxazgv;
    }

    public void cancel() {
        if (getAndSet(Long.MIN_VALUE) != Long.MIN_VALUE) {
            throw null;
        }
    }

    public boolean isCancelled() {
        return get() == Long.MIN_VALUE;
    }

    public boolean isFull() {
        return get() == 0;
    }

    public void onComplete() {
        if (get() != Long.MIN_VALUE) {
            this.downstream.onComplete();
        }
    }

    public void onError(Throwable th) {
        if (get() != Long.MIN_VALUE) {
            this.downstream.onError(th);
        } else {
            oOOO0O0O.o0000O0.DxDJysLV5r.OooOOo(th);
        }
    }

    public void onNext(T t) {
        long j = get();
        if (j != Long.MIN_VALUE) {
            if (j != 0) {
                this.downstream.onNext(t);
                C4651Wja3o2vx62.OoooOO0(this, 1);
                return;
            }
            cancel();
            this.downstream.onError(new MissingBackpressureException("Could not emit value due to lack of requests"));
        }
    }

    public void request(long j) {
        if (SubscriptionHelper.validate(j)) {
            C4651Wja3o2vx62.OyIbF7L6XB(this, j);
        }
    }
}
