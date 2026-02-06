package io.reactivex.rxjava3.internal.operators.single;

import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.oO0o000O.C8083OooO0oO;
import oOOO0O0O.oO0o000O.OooO0o;
import oOOO0O0O.ooOOoOoo.C9997Wja3o2vx62;

final class SingleUnsubscribeOn$UnsubscribeOnSingleObserver<T> extends AtomicReference<C9997Wja3o2vx62> implements C8083OooO0oO, C9997Wja3o2vx62, Runnable {
    private static final long serialVersionUID = 3256698449646456986L;
    final C8083OooO0oO downstream;
    C9997Wja3o2vx62 ds;
    final OooO0o scheduler;

    public SingleUnsubscribeOn$UnsubscribeOnSingleObserver(C8083OooO0oO oooO0oO, OooO0o oooO0o) {
        this.downstream = oooO0oO;
    }

    public void dispose() {
        DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
        C9997Wja3o2vx62 wja3o2vx62 = (C9997Wja3o2vx62) getAndSet(disposableHelper);
        if (wja3o2vx62 != disposableHelper) {
            this.ds = wja3o2vx62;
            throw null;
        }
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

    public void onSuccess(T t) {
        this.downstream.onSuccess(t);
    }

    public void run() {
        this.ds.dispose();
    }
}
