package io.reactivex.rxjava3.internal.operators.flowable;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import oOOO0O0O.oO0o000O.OooO0o;
import oOOO0O0O.oOOOOOoo.eyd3OXAZgV;

final class FlowableSampleTimed$SampleTimedEmitLast<T> extends FlowableSampleTimed$SampleTimedSubscriber<T> {
    private static final long serialVersionUID = -7139995637533111443L;
    final AtomicInteger wip = new AtomicInteger(1);

    public FlowableSampleTimed$SampleTimedEmitLast(eyd3OXAZgV eyd3oxazgv, long j, TimeUnit timeUnit, OooO0o oooO0o) {
        super(eyd3oxazgv, j, timeUnit, oooO0o);
    }

    public void complete() {
        emit();
        if (this.wip.decrementAndGet() == 0) {
            this.downstream.onComplete();
        }
    }

    public void run() {
        if (this.wip.incrementAndGet() == 2) {
            emit();
            if (this.wip.decrementAndGet() == 0) {
                this.downstream.onComplete();
            }
        }
    }
}
