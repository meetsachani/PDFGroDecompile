package io.reactivex.internal.operators.flowable;

import oOOO0O0O.o0000O0.DxDJysLV5r;
import oOOO0O0O.oO0o0ooo.C8172HISPj7KHQ7;

public final class OooOO0O extends C8172HISPj7KHQ7 {
    public final FlowableWindowBoundarySupplier$WindowBoundaryMainSubscriber o0000OO;
    public boolean o0000OOO;

    public OooOO0O(FlowableWindowBoundarySupplier$WindowBoundaryMainSubscriber flowableWindowBoundarySupplier$WindowBoundaryMainSubscriber) {
        this.o0000OO = flowableWindowBoundarySupplier$WindowBoundaryMainSubscriber;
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
            this.o0000OOO = true;
            dispose();
            this.o0000OO.innerNext(this);
        }
    }
}
