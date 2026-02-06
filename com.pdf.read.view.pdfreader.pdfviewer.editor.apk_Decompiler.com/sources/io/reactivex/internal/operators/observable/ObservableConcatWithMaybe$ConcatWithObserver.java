package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.oO0OOO0.C7781OooO;
import oOOO0O0O.oO0OOO0.C7783OooO0O0;
import oOOO0O0O.oO0OOO0.C7784OooO0OO;
import oOOO0O0O.oO0OOO0.C7798OyIbF7L6XB;
import oOOO0O0O.oO0OOOO0.Wja3o2vx62;

final class ObservableConcatWithMaybe$ConcatWithObserver<T> extends AtomicReference<Wja3o2vx62> implements C7781OooO, C7783OooO0O0, Wja3o2vx62 {
    private static final long serialVersionUID = -1953724749712440952L;
    final C7781OooO downstream;
    boolean inMaybe;
    C7784OooO0OO other;

    public ObservableConcatWithMaybe$ConcatWithObserver(C7781OooO oooO, C7784OooO0OO oooO0OO) {
        this.downstream = oooO;
        this.other = oooO0OO;
    }

    public void dispose() {
        DisposableHelper.dispose(this);
    }

    public boolean isDisposed() {
        return DisposableHelper.isDisposed((Wja3o2vx62) get());
    }

    public void onComplete() {
        if (this.inMaybe) {
            this.downstream.onComplete();
            return;
        }
        this.inMaybe = true;
        DisposableHelper.replace(this, (Wja3o2vx62) null);
        C7784OooO0OO oooO0OO = this.other;
        this.other = null;
        ((C7798OyIbF7L6XB) oooO0OO).Wja3o2vx62(this);
    }

    public void onError(Throwable th) {
        this.downstream.onError(th);
    }

    public void onNext(T t) {
        this.downstream.onNext(t);
    }

    public void onSubscribe(Wja3o2vx62 wja3o2vx62) {
        if (DisposableHelper.setOnce(this, wja3o2vx62) && !this.inMaybe) {
            this.downstream.onSubscribe(this);
        }
    }

    public void onSuccess(T t) {
        this.downstream.onNext(t);
        this.downstream.onComplete();
    }
}
