package io.reactivex.rxjava3.internal.operators.observable;

import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.oO0o000O.C8081OooO0Oo;
import oOOO0O0O.oO0o0OOo.C8120HISPj7KHQ7;
import oOOO0O0O.ooOOoOoo.C9997Wja3o2vx62;

final class ObservableAmb$AmbInnerObserver<T> extends AtomicReference<C9997Wja3o2vx62> implements C8081OooO0Oo {
    private static final long serialVersionUID = -1185974347409665484L;
    final C8081OooO0Oo downstream;
    final int index;
    final C8120HISPj7KHQ7 parent;
    boolean won;

    public ObservableAmb$AmbInnerObserver(C8120HISPj7KHQ7 hISPj7KHQ7, int i, C8081OooO0Oo oooO0Oo) {
        this.index = i;
        this.downstream = oooO0Oo;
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

    public void onSubscribe(C9997Wja3o2vx62 wja3o2vx62) {
        DisposableHelper.setOnce(this, wja3o2vx62);
    }
}
