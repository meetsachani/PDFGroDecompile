package io.reactivex.rxjava3.internal.operators.observable;

import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.oO0o000O.C8081OooO0Oo;
import oOOO0O0O.ooOOoOoo.C9997Wja3o2vx62;

public final class ObserverResourceWrapper<T> extends AtomicReference<C9997Wja3o2vx62> implements C8081OooO0Oo, C9997Wja3o2vx62 {
    private static final long serialVersionUID = -8612022020200669122L;
    final C8081OooO0Oo downstream;
    final AtomicReference<C9997Wja3o2vx62> upstream = new AtomicReference<>();

    public ObserverResourceWrapper(C8081OooO0Oo oooO0Oo) {
        this.downstream = oooO0Oo;
    }

    public void dispose() {
        DisposableHelper.dispose(this.upstream);
        DisposableHelper.dispose(this);
    }

    public boolean isDisposed() {
        return this.upstream.get() == DisposableHelper.DISPOSED;
    }

    public void onComplete() {
        dispose();
        this.downstream.onComplete();
    }

    public void onError(Throwable th) {
        dispose();
        this.downstream.onError(th);
    }

    public void onNext(T t) {
        this.downstream.onNext(t);
    }

    public void onSubscribe(C9997Wja3o2vx62 wja3o2vx62) {
        if (DisposableHelper.setOnce(this.upstream, wja3o2vx62)) {
            this.downstream.onSubscribe(this);
        }
    }

    public void setResource(C9997Wja3o2vx62 wja3o2vx62) {
        DisposableHelper.set(this, wja3o2vx62);
    }
}
