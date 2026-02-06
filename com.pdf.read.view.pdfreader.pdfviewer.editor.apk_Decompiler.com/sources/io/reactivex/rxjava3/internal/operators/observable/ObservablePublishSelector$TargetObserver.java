package io.reactivex.rxjava3.internal.operators.observable;

import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.oO0o000O.C8081OooO0Oo;
import oOOO0O0O.ooOOoOoo.C9997Wja3o2vx62;

final class ObservablePublishSelector$TargetObserver<R> extends AtomicReference<C9997Wja3o2vx62> implements C8081OooO0Oo, C9997Wja3o2vx62 {
    private static final long serialVersionUID = 854110278590336484L;
    final C8081OooO0Oo downstream;
    C9997Wja3o2vx62 upstream;

    public ObservablePublishSelector$TargetObserver(C8081OooO0Oo oooO0Oo) {
        this.downstream = oooO0Oo;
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

    public void onSubscribe(C9997Wja3o2vx62 wja3o2vx62) {
        if (DisposableHelper.validate(this.upstream, wja3o2vx62)) {
            this.upstream = wja3o2vx62;
            this.downstream.onSubscribe(this);
        }
    }
}
