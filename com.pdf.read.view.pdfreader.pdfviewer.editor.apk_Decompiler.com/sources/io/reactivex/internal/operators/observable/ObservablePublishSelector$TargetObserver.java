package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.oO0OOO0.C7781OooO;
import oOOO0O0O.oO0OOOO0.Wja3o2vx62;

final class ObservablePublishSelector$TargetObserver<T, R> extends AtomicReference<Wja3o2vx62> implements C7781OooO, Wja3o2vx62 {
    private static final long serialVersionUID = 854110278590336484L;
    final C7781OooO downstream;
    Wja3o2vx62 upstream;

    public ObservablePublishSelector$TargetObserver(C7781OooO oooO) {
        this.downstream = oooO;
    }

    public void dispose() {
        this.upstream.dispose();
        DisposableHelper.dispose(this);
    }

    public boolean isDisposed() {
        return this.upstream.isDisposed();
    }

    public void onComplete() {
        DisposableHelper.dispose(this);
        this.downstream.onComplete();
    }

    public void onError(Throwable th) {
        DisposableHelper.dispose(this);
        this.downstream.onError(th);
    }

    public void onNext(R r) {
        this.downstream.onNext(r);
    }

    public void onSubscribe(Wja3o2vx62 wja3o2vx62) {
        if (DisposableHelper.validate(this.upstream, wja3o2vx62)) {
            this.upstream = wja3o2vx62;
            this.downstream.onSubscribe(this);
        }
    }
}
