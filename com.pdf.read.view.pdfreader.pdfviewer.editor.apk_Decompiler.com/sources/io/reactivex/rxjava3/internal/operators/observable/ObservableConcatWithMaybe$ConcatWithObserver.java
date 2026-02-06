package io.reactivex.rxjava3.internal.operators.observable;

import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.oO0o000O.C8081OooO0Oo;
import oOOO0O0O.oO0o000O.SJowARcXwM;
import oOOO0O0O.oO0o000O.cWbN6pumKk;
import oOOO0O0O.ooOOoOoo.C9997Wja3o2vx62;

final class ObservableConcatWithMaybe$ConcatWithObserver<T> extends AtomicReference<C9997Wja3o2vx62> implements C8081OooO0Oo, cWbN6pumKk, C9997Wja3o2vx62 {
    private static final long serialVersionUID = -1953724749712440952L;
    final C8081OooO0Oo downstream;
    boolean inMaybe;
    SJowARcXwM other;

    public ObservableConcatWithMaybe$ConcatWithObserver(C8081OooO0Oo oooO0Oo, SJowARcXwM sJowARcXwM) {
        this.downstream = oooO0Oo;
    }

    public void dispose() {
        DisposableHelper.dispose(this);
    }

    public boolean isDisposed() {
        return DisposableHelper.isDisposed((C9997Wja3o2vx62) get());
    }

    public void onComplete() {
        if (this.inMaybe) {
            this.downstream.onComplete();
            return;
        }
        this.inMaybe = true;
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
        if (DisposableHelper.setOnce(this, wja3o2vx62) && !this.inMaybe) {
            this.downstream.onSubscribe(this);
        }
    }

    public void onSuccess(T t) {
        this.downstream.onNext(t);
        this.downstream.onComplete();
    }
}
