package io.reactivex.rxjava3.internal.operators.maybe;

import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.oO0o000O.OooO0o;
import oOOO0O0O.oO0o000O.cWbN6pumKk;
import oOOO0O0O.ooOOoOoo.C9997Wja3o2vx62;

final class MaybeUnsubscribeOn$UnsubscribeOnMaybeObserver<T> extends AtomicReference<C9997Wja3o2vx62> implements cWbN6pumKk, C9997Wja3o2vx62, Runnable {
    private static final long serialVersionUID = 3256698449646456986L;
    final cWbN6pumKk downstream;
    C9997Wja3o2vx62 ds;
    final OooO0o scheduler;

    public MaybeUnsubscribeOn$UnsubscribeOnMaybeObserver(cWbN6pumKk cwbn6pumkk, OooO0o oooO0o) {
        this.downstream = cwbn6pumkk;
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

    public void onComplete() {
        this.downstream.onComplete();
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
