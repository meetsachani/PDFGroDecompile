package io.reactivex.rxjava3.subjects;

import io.reactivex.rxjava3.internal.observers.DeferredScalarDisposable;
import oOOO0O0O.oO0o000O.C8081OooO0Oo;
import oOOO0O0O.oO0o0oO.C8150HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8252OooO0OO;

final class AsyncSubject$AsyncDisposable<T> extends DeferredScalarDisposable<T> {
    private static final long serialVersionUID = 5629876084736248016L;
    final C8150HISPj7KHQ7 parent;

    public AsyncSubject$AsyncDisposable(C8081OooO0Oo oooO0Oo, C8150HISPj7KHQ7 hISPj7KHQ7) {
        super(oooO0Oo);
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
            C8252OooO0OO.OooOo00(th);
        } else {
            this.downstream.onError(th);
        }
    }
}
