package io.reactivex.internal.operators.flowable;

import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62;
import oOOO0O0O.oO0OOOO0.Wja3o2vx62;
import oOOO0O0O.oOOOOOoo.DxDJysLV5r;
import oOOO0O0O.oOOOOOoo.eyd3OXAZgV;

final class FlowableInterval$IntervalSubscriber extends AtomicLong implements DxDJysLV5r, Runnable {
    private static final long serialVersionUID = -2809475196591179431L;
    long count;
    final eyd3OXAZgV downstream;
    final AtomicReference<Wja3o2vx62> resource = new AtomicReference<>();

    public FlowableInterval$IntervalSubscriber(eyd3OXAZgV eyd3oxazgv) {
        this.downstream = eyd3oxazgv;
    }

    public void cancel() {
        DisposableHelper.dispose(this.resource);
    }

    public void request(long j) {
        if (SubscriptionHelper.validate(j)) {
            C4651Wja3o2vx62.SJowARcXwM(this, j);
        }
    }

    public void run() {
        if (this.resource.get() == DisposableHelper.DISPOSED) {
            return;
        }
        if (get() != 0) {
            eyd3OXAZgV eyd3oxazgv = this.downstream;
            long j = this.count;
            this.count = j + 1;
            eyd3oxazgv.onNext(Long.valueOf(j));
            C4651Wja3o2vx62.OoooO(this, 1);
            return;
        }
        this.downstream.onError(new MissingBackpressureException(C2371HISPj7KHQ7.OooO0o(new StringBuilder("Can't deliver value "), this.count, " due to lack of requests")));
        DisposableHelper.dispose(this.resource);
    }

    public void setResource(Wja3o2vx62 wja3o2vx62) {
        DisposableHelper.setOnce(this.resource, wja3o2vx62);
    }
}
