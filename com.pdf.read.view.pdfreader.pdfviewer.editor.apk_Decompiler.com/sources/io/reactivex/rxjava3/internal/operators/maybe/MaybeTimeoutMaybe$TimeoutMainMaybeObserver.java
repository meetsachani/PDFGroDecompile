package io.reactivex.rxjava3.internal.operators.maybe;

import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.oO0o000O.SJowARcXwM;
import oOOO0O0O.oO0o000O.cWbN6pumKk;
import oOOO0O0O.oO0oOO0O.C8252OooO0OO;
import oOOO0O0O.ooOOoOoo.C9997Wja3o2vx62;

final class MaybeTimeoutMaybe$TimeoutMainMaybeObserver<T, U> extends AtomicReference<C9997Wja3o2vx62> implements cWbN6pumKk, C9997Wja3o2vx62 {
    private static final long serialVersionUID = -5955289211445418871L;
    final cWbN6pumKk downstream;
    final SJowARcXwM fallback;
    final MaybeTimeoutMaybe$TimeoutOtherMaybeObserver<T, U> other = new MaybeTimeoutMaybe$TimeoutOtherMaybeObserver<>(this);
    final MaybeTimeoutMaybe$TimeoutFallbackMaybeObserver<T> otherObserver;

    public MaybeTimeoutMaybe$TimeoutMainMaybeObserver(cWbN6pumKk cwbn6pumkk, SJowARcXwM sJowARcXwM) {
        this.downstream = cwbn6pumkk;
        this.otherObserver = sJowARcXwM != null ? new MaybeTimeoutMaybe$TimeoutFallbackMaybeObserver<>(cwbn6pumkk) : null;
    }

    public void dispose() {
        DisposableHelper.dispose(this);
        DisposableHelper.dispose(this.other);
        MaybeTimeoutMaybe$TimeoutFallbackMaybeObserver<T> maybeTimeoutMaybe$TimeoutFallbackMaybeObserver = this.otherObserver;
        if (maybeTimeoutMaybe$TimeoutFallbackMaybeObserver != null) {
            DisposableHelper.dispose(maybeTimeoutMaybe$TimeoutFallbackMaybeObserver);
        }
    }

    public boolean isDisposed() {
        return DisposableHelper.isDisposed((C9997Wja3o2vx62) get());
    }

    public void onComplete() {
        DisposableHelper.dispose(this.other);
        DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
        if (getAndSet(disposableHelper) != disposableHelper) {
            this.downstream.onComplete();
        }
    }

    public void onError(Throwable th) {
        DisposableHelper.dispose(this.other);
        DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
        if (getAndSet(disposableHelper) != disposableHelper) {
            this.downstream.onError(th);
        } else {
            C8252OooO0OO.OooOo00(th);
        }
    }

    public void onSubscribe(C9997Wja3o2vx62 wja3o2vx62) {
        DisposableHelper.setOnce(this, wja3o2vx62);
    }

    public void onSuccess(T t) {
        DisposableHelper.dispose(this.other);
        DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
        if (getAndSet(disposableHelper) != disposableHelper) {
            this.downstream.onSuccess(t);
        }
    }

    public void otherComplete() {
        if (DisposableHelper.dispose(this)) {
            this.downstream.onError(new TimeoutException());
        }
    }

    public void otherError(Throwable th) {
        if (DisposableHelper.dispose(this)) {
            this.downstream.onError(th);
        } else {
            C8252OooO0OO.OooOo00(th);
        }
    }
}
