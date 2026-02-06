package io.reactivex.internal.operators.flowable;

import java.util.concurrent.TimeUnit;
import oOOO0O0O.oO0OOO0.C7793OooOOO;
import oOOO0O0O.oOOOOOoo.eyd3OXAZgV;

final class FlowableSampleTimed$SampleTimedNoLast<T> extends FlowableSampleTimed$SampleTimedSubscriber<T> {
    private static final long serialVersionUID = -7139995637533111443L;

    public FlowableSampleTimed$SampleTimedNoLast(eyd3OXAZgV eyd3oxazgv, long j, TimeUnit timeUnit, C7793OooOOO oooOOO) {
        super(eyd3oxazgv, j, timeUnit, oooOOO);
    }

    public void complete() {
        this.downstream.onComplete();
    }

    public void run() {
        emit();
    }
}
