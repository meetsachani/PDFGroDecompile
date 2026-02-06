package io.reactivex.internal.operators.observable;

import oOOO0O0O.oO0OOO0.C7781OooO;
import oOOO0O0O.oO0OOOO0.Wja3o2vx62;

public final class BsUTWEAMAI implements C7781OooO {
    public final ObservableSampleWithObservable$SampleMainObserver o0000OO0;

    public BsUTWEAMAI(ObservableSampleWithObservable$SampleMainObserver observableSampleWithObservable$SampleMainObserver) {
        this.o0000OO0 = observableSampleWithObservable$SampleMainObserver;
    }

    public final void onComplete() {
        this.o0000OO0.complete();
    }

    public final void onError(Throwable th) {
        this.o0000OO0.error(th);
    }

    public final void onNext(Object obj) {
        this.o0000OO0.run();
    }

    public final void onSubscribe(Wja3o2vx62 wja3o2vx62) {
        this.o0000OO0.setOther(wja3o2vx62);
    }
}
