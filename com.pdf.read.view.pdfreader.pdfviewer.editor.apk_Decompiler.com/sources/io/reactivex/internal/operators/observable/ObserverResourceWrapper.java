package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.oO0OOO0.C7781OooO;
import oOOO0O0O.oO0OOOO0.Wja3o2vx62;

public final class ObserverResourceWrapper<T> extends AtomicReference<Wja3o2vx62> implements C7781OooO, Wja3o2vx62 {
    private static final long serialVersionUID = -8612022020200669122L;
    final C7781OooO downstream;
    final AtomicReference<Wja3o2vx62> upstream = new AtomicReference<>();

    public ObserverResourceWrapper(C7781OooO oooO) {
        this.downstream = oooO;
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

    public void onSubscribe(Wja3o2vx62 wja3o2vx62) {
        if (DisposableHelper.setOnce(this.upstream, wja3o2vx62)) {
            this.downstream.onSubscribe(this);
        }
    }

    public void setResource(Wja3o2vx62 wja3o2vx62) {
        DisposableHelper.set(this, wja3o2vx62);
    }
}
