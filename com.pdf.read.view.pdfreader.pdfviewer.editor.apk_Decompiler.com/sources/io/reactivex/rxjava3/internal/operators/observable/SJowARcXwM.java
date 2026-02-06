package io.reactivex.rxjava3.internal.operators.observable;

import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import io.reactivex.rxjava3.subjects.HISPj7KHQ7;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.oO0o000O.C8081OooO0Oo;
import oOOO0O0O.oO0o000O.OooO00o;
import oOOO0O0O.oO0oOO0O.C8252OooO0OO;
import oOOO0O0O.ooOOoOoo.C9997Wja3o2vx62;

public final class SJowARcXwM extends OooO00o implements C8081OooO0Oo, C9997Wja3o2vx62 {
    public final HISPj7KHQ7 o0000OO;
    public final ObservableWindowBoundarySelector$WindowBoundaryMainObserver o0000OO0;
    public final AtomicReference o0000OOO = new AtomicReference();
    public final AtomicBoolean o0000OOo = new AtomicBoolean();

    public SJowARcXwM(ObservableWindowBoundarySelector$WindowBoundaryMainObserver observableWindowBoundarySelector$WindowBoundaryMainObserver, HISPj7KHQ7 hISPj7KHQ7) {
        this.o0000OO0 = observableWindowBoundarySelector$WindowBoundaryMainObserver;
        this.o0000OO = hISPj7KHQ7;
    }

    public final void HISPj7KHQ7(C8081OooO0Oo oooO0Oo) {
        this.o0000OO.subscribe(oooO0Oo);
        this.o0000OOo.set(true);
    }

    public final void dispose() {
        DisposableHelper.dispose(this.o0000OOO);
    }

    public final boolean isDisposed() {
        return this.o0000OOO.get() == DisposableHelper.DISPOSED;
    }

    public final void onComplete() {
        this.o0000OO0.close(this);
    }

    public final void onError(Throwable th) {
        if (isDisposed()) {
            C8252OooO0OO.OooOo00(th);
        } else {
            this.o0000OO0.closeError(th);
        }
    }

    public final void onNext(Object obj) {
        if (DisposableHelper.dispose(this.o0000OOO)) {
            this.o0000OO0.close(this);
        }
    }

    public final void onSubscribe(C9997Wja3o2vx62 wja3o2vx62) {
        DisposableHelper.setOnce(this.o0000OOO, wja3o2vx62);
    }
}
