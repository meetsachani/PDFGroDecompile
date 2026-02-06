package io.reactivex.rxjava3.internal.operators.flowable;

import oOOO0O0O.oO0o0oOo.C8156HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8252OooO0OO;

public final class R7N8DF4OVS extends C8156HISPj7KHQ7 {
    public final FlowableWindowBoundary$WindowBoundaryMainSubscriber o0000OO;
    public boolean o0000OOO;

    public R7N8DF4OVS(FlowableWindowBoundary$WindowBoundaryMainSubscriber flowableWindowBoundary$WindowBoundaryMainSubscriber) {
        this.o0000OO = flowableWindowBoundary$WindowBoundaryMainSubscriber;
    }

    public final void onComplete() {
        if (!this.o0000OOO) {
            this.o0000OOO = true;
            this.o0000OO.innerComplete();
        }
    }

    public final void onError(Throwable th) {
        if (this.o0000OOO) {
            C8252OooO0OO.OooOo00(th);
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
