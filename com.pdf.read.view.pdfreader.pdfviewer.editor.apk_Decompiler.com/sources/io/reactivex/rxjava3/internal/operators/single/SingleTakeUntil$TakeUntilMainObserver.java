package io.reactivex.rxjava3.internal.operators.single;

import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.oO0o000O.C8083OooO0oO;
import oOOO0O0O.oO0oOO0O.C8252OooO0OO;
import oOOO0O0O.ooOOoOoo.C9997Wja3o2vx62;

final class SingleTakeUntil$TakeUntilMainObserver<T> extends AtomicReference<C9997Wja3o2vx62> implements C8083OooO0oO, C9997Wja3o2vx62 {
    private static final long serialVersionUID = -622603812305745221L;
    final C8083OooO0oO downstream;
    final SingleTakeUntil$TakeUntilOtherSubscriber other = new SingleTakeUntil$TakeUntilOtherSubscriber(this);

    public SingleTakeUntil$TakeUntilMainObserver(C8083OooO0oO oooO0oO) {
        this.downstream = oooO0oO;
    }

    public void dispose() {
        DisposableHelper.dispose(this);
        this.other.dispose();
    }

    public boolean isDisposed() {
        return DisposableHelper.isDisposed((C9997Wja3o2vx62) get());
    }

    public void onError(Throwable th) {
        this.other.dispose();
        C9997Wja3o2vx62 wja3o2vx62 = (C9997Wja3o2vx62) get();
        DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
        if (wja3o2vx62 == disposableHelper || ((C9997Wja3o2vx62) getAndSet(disposableHelper)) == disposableHelper) {
            C8252OooO0OO.OooOo00(th);
        } else {
            this.downstream.onError(th);
        }
    }

    public void onSubscribe(C9997Wja3o2vx62 wja3o2vx62) {
        DisposableHelper.setOnce(this, wja3o2vx62);
    }

    public void onSuccess(T t) {
        this.other.dispose();
        DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
        if (((C9997Wja3o2vx62) getAndSet(disposableHelper)) != disposableHelper) {
            this.downstream.onSuccess(t);
        }
    }

    public void otherError(Throwable th) {
        C9997Wja3o2vx62 wja3o2vx62;
        C9997Wja3o2vx62 wja3o2vx622 = (C9997Wja3o2vx62) get();
        DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
        if (wja3o2vx622 == disposableHelper || (wja3o2vx62 = (C9997Wja3o2vx62) getAndSet(disposableHelper)) == disposableHelper) {
            C8252OooO0OO.OooOo00(th);
            return;
        }
        if (wja3o2vx62 != null) {
            wja3o2vx62.dispose();
        }
        this.downstream.onError(th);
    }
}
