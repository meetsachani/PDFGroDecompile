package io.reactivex.rxjava3.internal.operators.single;

import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.oO0o000O.C8083OooO0oO;
import oOOO0O0O.oO0o000O.C8084OooO0oo;
import oOOO0O0O.ooOOoOoo.C9997Wja3o2vx62;

final class SingleDelayWithSingle$OtherObserver<T, U> extends AtomicReference<C9997Wja3o2vx62> implements C8083OooO0oO, C9997Wja3o2vx62 {
    private static final long serialVersionUID = -8565274649390031272L;
    final C8083OooO0oO downstream;
    final C8084OooO0oo source;

    public SingleDelayWithSingle$OtherObserver(C8083OooO0oO oooO0oO, C8084OooO0oo oooO0oo) {
        this.downstream = oooO0oO;
    }

    public void dispose() {
        DisposableHelper.dispose(this);
    }

    public boolean isDisposed() {
        return DisposableHelper.isDisposed((C9997Wja3o2vx62) get());
    }

    public void onError(Throwable th) {
        this.downstream.onError(th);
    }

    public void onSubscribe(C9997Wja3o2vx62 wja3o2vx62) {
        if (DisposableHelper.setOnce(this, wja3o2vx62)) {
            this.downstream.onSubscribe(this);
        }
    }

    public void onSuccess(U u) {
        throw null;
    }
}
