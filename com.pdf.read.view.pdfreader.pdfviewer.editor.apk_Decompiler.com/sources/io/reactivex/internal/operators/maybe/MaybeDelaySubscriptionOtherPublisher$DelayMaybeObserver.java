package io.reactivex.internal.operators.maybe;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.oO0OOO0.C7783OooO0O0;
import oOOO0O0O.oO0OOOO0.Wja3o2vx62;

final class MaybeDelaySubscriptionOtherPublisher$DelayMaybeObserver<T> extends AtomicReference<Wja3o2vx62> implements C7783OooO0O0 {
    private static final long serialVersionUID = 706635022205076709L;
    final C7783OooO0O0 downstream;

    public MaybeDelaySubscriptionOtherPublisher$DelayMaybeObserver(C7783OooO0O0 oooO0O0) {
        this.downstream = oooO0O0;
    }

    public void onComplete() {
        this.downstream.onComplete();
    }

    public void onError(Throwable th) {
        this.downstream.onError(th);
    }

    public void onSubscribe(Wja3o2vx62 wja3o2vx62) {
        DisposableHelper.setOnce(this, wja3o2vx62);
    }

    public void onSuccess(T t) {
        this.downstream.onSuccess(t);
    }
}
