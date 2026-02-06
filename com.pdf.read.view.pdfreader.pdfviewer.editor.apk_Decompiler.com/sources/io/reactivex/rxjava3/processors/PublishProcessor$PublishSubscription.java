package io.reactivex.rxjava3.processors;

import io.reactivex.rxjava3.exceptions.MissingBackpressureException;
import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicLong;
import oOOO0O0O.o0O000oo.C3595DxDJysLV5r;
import oOOO0O0O.oO0o0o0o.C8144BsUTWEAMAI;
import oOOO0O0O.oO0oOO0O.C8252OooO0OO;
import oOOO0O0O.oOOOOOoo.DxDJysLV5r;
import oOOO0O0O.oOOOOOoo.eyd3OXAZgV;

final class PublishProcessor$PublishSubscription<T> extends AtomicLong implements DxDJysLV5r {
    private static final long serialVersionUID = 3562861878281475070L;
    final eyd3OXAZgV downstream;
    final C8144BsUTWEAMAI parent;

    public PublishProcessor$PublishSubscription(eyd3OXAZgV eyd3oxazgv, C8144BsUTWEAMAI bsUTWEAMAI) {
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
            C8252OooO0OO.OooOo00(th);
        }
    }

    public void onNext(T t) {
        long j = get();
        if (j != Long.MIN_VALUE) {
            if (j != 0) {
                this.downstream.onNext(t);
                C3595DxDJysLV5r.Oooo0oO(this, 1);
                return;
            }
            cancel();
            this.downstream.onError(new MissingBackpressureException("Could not emit value due to lack of requests"));
        }
    }

    public void request(long j) {
        if (SubscriptionHelper.validate(j)) {
            C3595DxDJysLV5r.OooO0Oo(this, j);
        }
    }
}
