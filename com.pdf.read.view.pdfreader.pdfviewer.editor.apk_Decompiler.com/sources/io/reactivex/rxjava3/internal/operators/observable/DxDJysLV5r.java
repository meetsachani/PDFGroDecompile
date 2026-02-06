package io.reactivex.rxjava3.internal.operators.observable;

import oOOO0O0O.oO0o000O.C8081OooO0Oo;
import oOOO0O0O.ooOOoOoo.C9997Wja3o2vx62;

public final class DxDJysLV5r implements C8081OooO0Oo {
    public final ObservableSampleWithObservable$SampleMainObserver o0000OO0;

    public DxDJysLV5r(ObservableSampleWithObservable$SampleMainObserver observableSampleWithObservable$SampleMainObserver) {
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

    public final void onSubscribe(C9997Wja3o2vx62 wja3o2vx62) {
        this.o0000OO0.setOther(wja3o2vx62);
    }
}
