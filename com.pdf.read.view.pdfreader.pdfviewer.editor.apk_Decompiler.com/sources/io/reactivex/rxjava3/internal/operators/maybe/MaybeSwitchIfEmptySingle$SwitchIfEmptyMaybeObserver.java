package io.reactivex.rxjava3.internal.operators.maybe;

import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.oO0o000O.C8083OooO0oO;
import oOOO0O0O.oO0o000O.C8084OooO0oo;
import oOOO0O0O.oO0o000O.cWbN6pumKk;
import oOOO0O0O.ooOOoOoo.C9997Wja3o2vx62;

final class MaybeSwitchIfEmptySingle$SwitchIfEmptyMaybeObserver<T> extends AtomicReference<C9997Wja3o2vx62> implements cWbN6pumKk, C9997Wja3o2vx62 {
    private static final long serialVersionUID = 4603919676453758899L;
    final C8083OooO0oO downstream;
    final C8084OooO0oo other;

    public MaybeSwitchIfEmptySingle$SwitchIfEmptyMaybeObserver(C8083OooO0oO oooO0oO, C8084OooO0oo oooO0oo) {
        this.downstream = oooO0oO;
    }

    public void dispose() {
        DisposableHelper.dispose(this);
    }

    public boolean isDisposed() {
        return DisposableHelper.isDisposed((C9997Wja3o2vx62) get());
    }

    public void onComplete() {
        C9997Wja3o2vx62 wja3o2vx62 = (C9997Wja3o2vx62) get();
        if (wja3o2vx62 != DisposableHelper.DISPOSED && compareAndSet(wja3o2vx62, (Object) null)) {
            throw null;
        }
    }

    public void onError(Throwable th) {
        this.downstream.onError(th);
    }

    public void onSubscribe(C9997Wja3o2vx62 wja3o2vx62) {
        if (DisposableHelper.setOnce(this, wja3o2vx62)) {
            this.downstream.onSubscribe(this);
        }
    }

    public void onSuccess(T t) {
        this.downstream.onSuccess(t);
    }
}
