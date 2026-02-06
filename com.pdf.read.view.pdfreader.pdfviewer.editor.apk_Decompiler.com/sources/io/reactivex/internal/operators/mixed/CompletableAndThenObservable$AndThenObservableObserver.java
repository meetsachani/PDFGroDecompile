package io.reactivex.internal.operators.mixed;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.oO0OOO0.C7781OooO;
import oOOO0O0O.oO0OOO0.C7789OooO0oo;
import oOOO0O0O.oO0OOO0.C7801Wja3o2vx62;
import oOOO0O0O.oO0OOOO0.Wja3o2vx62;

final class CompletableAndThenObservable$AndThenObservableObserver<R> extends AtomicReference<Wja3o2vx62> implements C7781OooO, C7801Wja3o2vx62, Wja3o2vx62 {
    private static final long serialVersionUID = -8948264376121066672L;
    final C7781OooO downstream;
    C7789OooO0oo other;

    public CompletableAndThenObservable$AndThenObservableObserver(C7781OooO oooO, C7789OooO0oo oooO0oo) {
        this.other = oooO0oo;
        this.downstream = oooO;
    }

    public void dispose() {
        DisposableHelper.dispose(this);
    }

    public boolean isDisposed() {
        return DisposableHelper.isDisposed((Wja3o2vx62) get());
    }

    public void onComplete() {
        C7789OooO0oo oooO0oo = this.other;
        if (oooO0oo == null) {
            this.downstream.onComplete();
            return;
        }
        this.other = null;
        oooO0oo.subscribe(this);
    }

    public void onError(Throwable th) {
        this.downstream.onError(th);
    }

    public void onNext(R r) {
        this.downstream.onNext(r);
    }

    public void onSubscribe(Wja3o2vx62 wja3o2vx62) {
        DisposableHelper.replace(this, wja3o2vx62);
    }
}
