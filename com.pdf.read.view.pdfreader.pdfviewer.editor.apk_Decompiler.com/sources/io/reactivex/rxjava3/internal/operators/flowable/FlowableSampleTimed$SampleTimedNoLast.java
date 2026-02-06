package io.reactivex.rxjava3.internal.operators.flowable;

import java.util.concurrent.TimeUnit;
import oOOO0O0O.oO0o000O.OooO0o;
import oOOO0O0O.oOOOOOoo.eyd3OXAZgV;

final class FlowableSampleTimed$SampleTimedNoLast<T> extends FlowableSampleTimed$SampleTimedSubscriber<T> {
    private static final long serialVersionUID = -7139995637533111443L;

    public FlowableSampleTimed$SampleTimedNoLast(eyd3OXAZgV eyd3oxazgv, long j, TimeUnit timeUnit, OooO0o oooO0o) {
        super(eyd3oxazgv, j, timeUnit, oooO0o);
    }

    public void complete() {
        this.downstream.onComplete();
    }

    public void run() {
        emit();
    }
}
