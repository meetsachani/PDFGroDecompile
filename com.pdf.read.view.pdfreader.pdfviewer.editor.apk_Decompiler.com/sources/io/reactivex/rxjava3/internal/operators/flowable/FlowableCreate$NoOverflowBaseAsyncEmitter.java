package io.reactivex.rxjava3.internal.operators.flowable;

import io.reactivex.rxjava3.internal.util.HISPj7KHQ7;
import oOOO0O0O.o0O000oo.C3595DxDJysLV5r;
import oOOO0O0O.oOOOOOoo.eyd3OXAZgV;

abstract class FlowableCreate$NoOverflowBaseAsyncEmitter<T> extends FlowableCreate$BaseEmitter<T> {
    private static final long serialVersionUID = 4127754106204442833L;

    public FlowableCreate$NoOverflowBaseAsyncEmitter(eyd3OXAZgV eyd3oxazgv) {
        super(eyd3oxazgv);
    }

    public final void onNext(T t) {
        if (!isCancelled()) {
            if (t == null) {
                onError(HISPj7KHQ7.Wja3o2vx62("onNext called with a null value."));
            } else if (get() != 0) {
                this.downstream.onNext(t);
                C3595DxDJysLV5r.Oooo0o(this, 1);
            } else {
                onOverflow();
            }
        }
    }

    public abstract void onOverflow();
}
