package io.reactivex.internal.operators.flowable;

import oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62;
import oOOO0O0O.oOOOOOoo.eyd3OXAZgV;

abstract class FlowableCreate$NoOverflowBaseAsyncEmitter<T> extends FlowableCreate$BaseEmitter<T> {
    private static final long serialVersionUID = 4127754106204442833L;

    public FlowableCreate$NoOverflowBaseAsyncEmitter(eyd3OXAZgV eyd3oxazgv) {
        super(eyd3oxazgv);
    }

    public final void onNext(T t) {
        if (!isCancelled()) {
            if (t == null) {
                onError(new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources."));
            } else if (get() != 0) {
                this.downstream.onNext(t);
                C4651Wja3o2vx62.OoooO(this, 1);
            } else {
                onOverflow();
            }
        }
    }

    public abstract void onOverflow();
}
