package io.reactivex.internal.operators.flowable;

import java.util.concurrent.atomic.AtomicBoolean;
import oOOO0O0O.oOOOOOoo.DxDJysLV5r;
import oOOO0O0O.oOOOOOoo.eyd3OXAZgV;

final class FlowableConcatMap$SimpleScalarSubscription<T> extends AtomicBoolean implements DxDJysLV5r {
    final eyd3OXAZgV downstream;
    final T value;

    public FlowableConcatMap$SimpleScalarSubscription(T t, eyd3OXAZgV eyd3oxazgv) {
        this.value = t;
        this.downstream = eyd3oxazgv;
    }

    public void cancel() {
    }

    public void request(long j) {
        if (j > 0 && compareAndSet(false, true)) {
            eyd3OXAZgV eyd3oxazgv = this.downstream;
            eyd3oxazgv.onNext(this.value);
            eyd3oxazgv.onComplete();
        }
    }
}
