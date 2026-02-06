package io.reactivex.internal.operators.observable;

import java.util.concurrent.TimeUnit;
import oOOO0O0O.oO0OOO0.C7781OooO;
import oOOO0O0O.oO0OOO0.C7793OooOOO;

final class ObservableSampleTimed$SampleTimedNoLast<T> extends ObservableSampleTimed$SampleTimedObserver<T> {
    private static final long serialVersionUID = -7139995637533111443L;

    public ObservableSampleTimed$SampleTimedNoLast(C7781OooO oooO, long j, TimeUnit timeUnit, C7793OooOOO oooOOO) {
        super(oooO, j, timeUnit, oooOOO);
    }

    public void complete() {
        this.downstream.onComplete();
    }

    public void run() {
        emit();
    }
}
