package io.reactivex.rxjava3.internal.operators.flowable;

import io.reactivex.rxjava3.exceptions.MissingBackpressureException;
import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o0O000oo.C3595DxDJysLV5r;
import oOOO0O0O.oOOOOOoo.DxDJysLV5r;
import oOOO0O0O.oOOOOOoo.eyd3OXAZgV;
import oOOO0O0O.ooOOoOoo.C9997Wja3o2vx62;

final class FlowableIntervalRange$IntervalRangeSubscriber extends AtomicLong implements DxDJysLV5r, Runnable {
    private static final long serialVersionUID = -2809475196591179431L;
    long count;
    final eyd3OXAZgV downstream;
    final long end;
    final AtomicReference<C9997Wja3o2vx62> resource = new AtomicReference<>();

    public FlowableIntervalRange$IntervalRangeSubscriber(eyd3OXAZgV eyd3oxazgv, long j, long j2) {
        this.downstream = eyd3oxazgv;
        this.count = j;
        this.end = j2;
    }

    public void cancel() {
        DisposableHelper.dispose(this.resource);
    }

    public void request(long j) {
        if (SubscriptionHelper.validate(j)) {
            C3595DxDJysLV5r.OooO0OO(this, j);
        }
    }

    public void run() {
        C9997Wja3o2vx62 wja3o2vx62 = this.resource.get();
        DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
        if (wja3o2vx62 != disposableHelper) {
            long j = get();
            if (j != 0) {
                long j2 = this.count;
                this.downstream.onNext(Long.valueOf(j2));
                if (j2 == this.end) {
                    if (this.resource.get() != disposableHelper) {
                        this.downstream.onComplete();
                    }
                    DisposableHelper.dispose(this.resource);
                    return;
                }
                this.count = j2 + 1;
                if (j != Long.MAX_VALUE) {
                    decrementAndGet();
                    return;
                }
                return;
            }
            this.downstream.onError(new MissingBackpressureException(C2371HISPj7KHQ7.OooO0o(new StringBuilder("Can't deliver value "), this.count, " due to lack of requests")));
            DisposableHelper.dispose(this.resource);
        }
    }

    public void setResource(C9997Wja3o2vx62 wja3o2vx62) {
        DisposableHelper.setOnce(this.resource, wja3o2vx62);
    }
}
