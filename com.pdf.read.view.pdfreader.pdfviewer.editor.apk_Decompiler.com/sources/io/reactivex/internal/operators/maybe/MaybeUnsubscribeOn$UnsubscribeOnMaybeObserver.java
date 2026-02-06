package io.reactivex.internal.operators.maybe;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.oO0OOO0.C7783OooO0O0;
import oOOO0O0O.oO0OOO0.C7793OooOOO;
import oOOO0O0O.oO0OOOO0.Wja3o2vx62;

final class MaybeUnsubscribeOn$UnsubscribeOnMaybeObserver<T> extends AtomicReference<Wja3o2vx62> implements C7783OooO0O0, Wja3o2vx62, Runnable {
    private static final long serialVersionUID = 3256698449646456986L;
    final C7783OooO0O0 downstream;
    Wja3o2vx62 ds;
    final C7793OooOOO scheduler;

    public MaybeUnsubscribeOn$UnsubscribeOnMaybeObserver(C7783OooO0O0 oooO0O0, C7793OooOOO oooOOO) {
        this.downstream = oooO0O0;
        this.scheduler = oooOOO;
    }

    public void dispose() {
        DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
        Wja3o2vx62 wja3o2vx62 = (Wja3o2vx62) getAndSet(disposableHelper);
        if (wja3o2vx62 != disposableHelper) {
            this.ds = wja3o2vx62;
            this.scheduler.eyd3OXAZgV(this);
        }
    }

    public boolean isDisposed() {
        return DisposableHelper.isDisposed((Wja3o2vx62) get());
    }

    public void onComplete() {
        this.downstream.onComplete();
    }

    public void onError(Throwable th) {
        this.downstream.onError(th);
    }

    public void onSubscribe(Wja3o2vx62 wja3o2vx62) {
        if (DisposableHelper.setOnce(this, wja3o2vx62)) {
            this.downstream.onSubscribe(this);
        }
    }

    public void onSuccess(T t) {
        this.downstream.onSuccess(t);
    }

    public void run() {
        this.ds.dispose();
    }
}
