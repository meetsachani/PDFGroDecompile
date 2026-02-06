package io.reactivex.rxjava3.internal.operators.observable;

import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.oO0o000O.C8081OooO0Oo;
import oOOO0O0O.oO0o000O.C8083OooO0oO;
import oOOO0O0O.oO0o000O.C8084OooO0oo;
import oOOO0O0O.ooOOoOoo.C9997Wja3o2vx62;

final class ObservableConcatWithSingle$ConcatWithObserver<T> extends AtomicReference<C9997Wja3o2vx62> implements C8081OooO0Oo, C8083OooO0oO, C9997Wja3o2vx62 {
    private static final long serialVersionUID = -1953724749712440952L;
    final C8081OooO0Oo downstream;
    boolean inSingle;
    C8084OooO0oo other;

    public ObservableConcatWithSingle$ConcatWithObserver(C8081OooO0Oo oooO0Oo, C8084OooO0oo oooO0oo) {
        this.downstream = oooO0Oo;
    }

    public void dispose() {
        DisposableHelper.dispose(this);
    }

    public boolean isDisposed() {
        return DisposableHelper.isDisposed((C9997Wja3o2vx62) get());
    }

    public void onComplete() {
        this.inSingle = true;
        DisposableHelper.replace(this, (C9997Wja3o2vx62) null);
        throw null;
    }

    public void onError(Throwable th) {
        this.downstream.onError(th);
    }

    public void onNext(T t) {
        this.downstream.onNext(t);
    }

    public void onSubscribe(C9997Wja3o2vx62 wja3o2vx62) {
        if (DisposableHelper.setOnce(this, wja3o2vx62) && !this.inSingle) {
            this.downstream.onSubscribe(this);
        }
    }

    public void onSuccess(T t) {
        this.downstream.onNext(t);
        this.downstream.onComplete();
    }
}
