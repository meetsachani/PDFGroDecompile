package io.reactivex.internal.operators.observable;

import oOOO0O0O.o0000O0.DxDJysLV5r;
import oOOO0O0O.oO0Oooo.C8035Wja3o2vx62;

public final class OyIbF7L6XB extends C8035Wja3o2vx62 {
    public final ObservableWindowBoundary$WindowBoundaryMainObserver o0000OO;
    public boolean o0000OOO;

    public OyIbF7L6XB(ObservableWindowBoundary$WindowBoundaryMainObserver observableWindowBoundary$WindowBoundaryMainObserver) {
        this.o0000OO = observableWindowBoundary$WindowBoundaryMainObserver;
    }

    public final void onComplete() {
        if (!this.o0000OOO) {
            this.o0000OOO = true;
            this.o0000OO.innerComplete();
        }
    }

    public final void onError(Throwable th) {
        if (this.o0000OOO) {
            DxDJysLV5r.OooOOo(th);
            return;
        }
        this.o0000OOO = true;
        this.o0000OO.innerError(th);
    }

    public final void onNext(Object obj) {
        if (!this.o0000OOO) {
            this.o0000OO.innerNext();
        }
    }
}
