package io.reactivex.rxjava3.processors;

import io.reactivex.rxjava3.internal.subscriptions.DeferredScalarSubscription;
import oOOO0O0O.oO0o0o0o.C8146HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8252OooO0OO;
import oOOO0O0O.oOOOOOoo.eyd3OXAZgV;

final class AsyncProcessor$AsyncSubscription<T> extends DeferredScalarSubscription<T> {
    private static final long serialVersionUID = 5629876084736248016L;
    final C8146HISPj7KHQ7 parent;

    public AsyncProcessor$AsyncSubscription(eyd3OXAZgV eyd3oxazgv, C8146HISPj7KHQ7 hISPj7KHQ7) {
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
            C8252OooO0OO.OooOo00(th);
        } else {
            this.downstream.onError(th);
        }
    }
}
