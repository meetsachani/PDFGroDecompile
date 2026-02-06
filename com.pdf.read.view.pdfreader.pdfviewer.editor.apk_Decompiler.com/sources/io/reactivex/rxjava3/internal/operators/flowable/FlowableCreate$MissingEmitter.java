package io.reactivex.rxjava3.internal.operators.flowable;

import io.reactivex.rxjava3.internal.util.HISPj7KHQ7;
import oOOO0O0O.oOOOOOoo.eyd3OXAZgV;

final class FlowableCreate$MissingEmitter<T> extends FlowableCreate$BaseEmitter<T> {
    private static final long serialVersionUID = 3776720187248809713L;

    public FlowableCreate$MissingEmitter(eyd3OXAZgV eyd3oxazgv) {
        super(eyd3oxazgv);
    }

    public void onNext(T t) {
        long j;
        if (!isCancelled()) {
            if (t != null) {
                this.downstream.onNext(t);
                do {
                    j = get();
                    if (j == 0 || compareAndSet(j, j - 1)) {
                        return;
                    }
                    j = get();
                    return;
                } while (compareAndSet(j, j - 1));
                return;
            }
            onError(HISPj7KHQ7.Wja3o2vx62("onNext called with a null value."));
        }
    }
}
