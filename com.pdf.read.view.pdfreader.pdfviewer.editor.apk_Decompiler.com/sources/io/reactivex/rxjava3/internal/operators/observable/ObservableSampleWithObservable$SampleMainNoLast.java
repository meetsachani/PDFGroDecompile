package io.reactivex.rxjava3.internal.operators.observable;

import oOOO0O0O.oO0o000O.C8081OooO0Oo;
import oOOO0O0O.oO0o000O.OooO0OO;

final class ObservableSampleWithObservable$SampleMainNoLast<T> extends ObservableSampleWithObservable$SampleMainObserver<T> {
    private static final long serialVersionUID = -3029755663834015785L;

    public ObservableSampleWithObservable$SampleMainNoLast(C8081OooO0Oo oooO0Oo, OooO0OO oooO0OO) {
        super(oooO0Oo, oooO0OO);
    }

    public void completion() {
        this.downstream.onComplete();
    }

    public void run() {
        emit();
    }
}
