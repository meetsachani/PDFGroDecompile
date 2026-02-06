package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.oO0OOO0.C7781OooO;
import oOOO0O0O.oO0OOOO0.Wja3o2vx62;
import oOOO0O0O.oO0OoO0.C7956Wja3o2vx62;

final class ObservableAmb$AmbInnerObserver<T> extends AtomicReference<Wja3o2vx62> implements C7781OooO {
    private static final long serialVersionUID = -1185974347409665484L;
    final C7781OooO downstream;
    final int index;
    final C7956Wja3o2vx62 parent;
    boolean won;

    public ObservableAmb$AmbInnerObserver(C7956Wja3o2vx62 wja3o2vx62, int i, C7781OooO oooO) {
        this.index = i;
        this.downstream = oooO;
    }

    public void dispose() {
        DisposableHelper.dispose(this);
    }

    public void onComplete() {
        if (this.won) {
            this.downstream.onComplete();
            return;
        }
        throw null;
    }

    public void onError(Throwable th) {
        if (this.won) {
            this.downstream.onError(th);
            return;
        }
        throw null;
    }

    public void onNext(T t) {
        if (this.won) {
            this.downstream.onNext(t);
            return;
        }
        throw null;
    }

    public void onSubscribe(Wja3o2vx62 wja3o2vx62) {
        DisposableHelper.setOnce(this, wja3o2vx62);
    }
}
