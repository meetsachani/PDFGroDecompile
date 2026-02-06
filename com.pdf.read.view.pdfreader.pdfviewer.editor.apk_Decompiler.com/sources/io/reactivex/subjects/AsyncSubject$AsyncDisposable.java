package io.reactivex.subjects;

import io.reactivex.internal.observers.DeferredScalarDisposable;
import oOOO0O0O.o0000O0.DxDJysLV5r;
import oOOO0O0O.oO0OOO0.C7781OooO;
import oOOO0O0O.oO0o0ooO.C8165HISPj7KHQ7;

final class AsyncSubject$AsyncDisposable<T> extends DeferredScalarDisposable<T> {
    private static final long serialVersionUID = 5629876084736248016L;
    final C8165HISPj7KHQ7 parent;

    public AsyncSubject$AsyncDisposable(C7781OooO oooO, C8165HISPj7KHQ7 hISPj7KHQ7) {
        super(oooO);
    }

    public void dispose() {
        if (tryDispose()) {
            throw null;
        }
    }

    public void onComplete() {
        if (!isDisposed()) {
            this.downstream.onComplete();
        }
    }

    public void onError(Throwable th) {
        if (isDisposed()) {
            DxDJysLV5r.OooOOo(th);
        } else {
            this.downstream.onError(th);
        }
    }
}
