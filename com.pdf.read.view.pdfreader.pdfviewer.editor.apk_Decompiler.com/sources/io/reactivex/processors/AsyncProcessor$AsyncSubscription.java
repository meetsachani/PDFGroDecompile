package io.reactivex.processors;

import io.reactivex.internal.subscriptions.DeferredScalarSubscription;
import oOOO0O0O.o0000O0.DxDJysLV5r;
import oOOO0O0O.oO0o000.C8076HISPj7KHQ7;
import oOOO0O0O.oOOOOOoo.eyd3OXAZgV;

final class AsyncProcessor$AsyncSubscription<T> extends DeferredScalarSubscription<T> {
    private static final long serialVersionUID = 5629876084736248016L;
    final C8076HISPj7KHQ7 parent;

    public AsyncProcessor$AsyncSubscription(eyd3OXAZgV eyd3oxazgv, C8076HISPj7KHQ7 hISPj7KHQ7) {
        super(eyd3oxazgv);
    }

    public void cancel() {
        if (tryCancel()) {
            throw null;
        }
    }

    public void onComplete() {
        if (!isCancelled()) {
            this.downstream.onComplete();
        }
    }

    public void onError(Throwable th) {
        if (isCancelled()) {
            DxDJysLV5r.OooOOo(th);
        } else {
            this.downstream.onError(th);
        }
    }
}
