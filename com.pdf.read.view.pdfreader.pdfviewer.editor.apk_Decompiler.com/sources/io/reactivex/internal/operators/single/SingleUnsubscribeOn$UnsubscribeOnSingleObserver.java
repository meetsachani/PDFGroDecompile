package io.reactivex.internal.operators.single;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.oO0OOO0.C7793OooOOO;
import oOOO0O0O.oO0OOO0.C7796OooOOOo;
import oOOO0O0O.oO0OOOO0.Wja3o2vx62;

final class SingleUnsubscribeOn$UnsubscribeOnSingleObserver<T> extends AtomicReference<Wja3o2vx62> implements C7796OooOOOo, Wja3o2vx62, Runnable {
    private static final long serialVersionUID = 3256698449646456986L;
    final C7796OooOOOo downstream;
    Wja3o2vx62 ds;
    final C7793OooOOO scheduler;

    public SingleUnsubscribeOn$UnsubscribeOnSingleObserver(C7796OooOOOo oooOOOo, C7793OooOOO oooOOO) {
        this.downstream = oooOOOo;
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
