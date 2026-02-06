package io.reactivex.rxjava3.internal.operators.observable;

import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62;
import oOOO0O0O.oO0o000O.C8081OooO0Oo;
import oOOO0O0O.oO0oOO0O.C8252OooO0OO;
import oOOO0O0O.ooOOoOoo.C9997Wja3o2vx62;

public final class cWbN6pumKk implements C8081OooO0Oo, C9997Wja3o2vx62 {
    public final ObservableWindowBoundary$WindowBoundaryMainObserver o0000OO;
    public final AtomicReference o0000OO0 = new AtomicReference();
    public boolean o0000OOO;

    public cWbN6pumKk(ObservableWindowBoundary$WindowBoundaryMainObserver observableWindowBoundary$WindowBoundaryMainObserver) {
        this.o0000OO = observableWindowBoundary$WindowBoundaryMainObserver;
    }

    public final void dispose() {
        DisposableHelper.dispose(this.o0000OO0);
    }

    public final boolean isDisposed() {
        return this.o0000OO0.get() == DisposableHelper.DISPOSED;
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

    public final void onSubscribe(C9997Wja3o2vx62 wja3o2vx62) {
        AtomicReference atomicReference = this.o0000OO0;
        Objects.requireNonNull(wja3o2vx62, "next is null");
        while (!atomicReference.compareAndSet((Object) null, wja3o2vx62)) {
            if (atomicReference.get() != null) {
                wja3o2vx62.dispose();
                if (atomicReference.get() != DisposableHelper.DISPOSED) {
                    C4651Wja3o2vx62.o000oOoO(cWbN6pumKk.class);
                    return;
                }
                return;
            }
        }
    }
}
