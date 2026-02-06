package io.reactivex.rxjava3.internal.observers;

import io.reactivex.rxjava3.exceptions.CompositeException;
import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.oO0o000O.C8083OooO0oO;
import oOOO0O0O.oO0o0O0.C8089HISPj7KHQ7;
import oOOO0O0O.oO0o0O00.C8095cWbN6pumKk;
import oOOO0O0O.oO0oOO0O.C8252OooO0OO;
import oOOO0O0O.ooOOoOoo.C9997Wja3o2vx62;

public final class ConsumerSingleObserver<T> extends AtomicReference<C9997Wja3o2vx62> implements C8083OooO0oO, C9997Wja3o2vx62 {
    private static final long serialVersionUID = -7012088219455310787L;
    final C8095cWbN6pumKk onError;
    final C8095cWbN6pumKk onSuccess;

    public ConsumerSingleObserver(C8095cWbN6pumKk cwbn6pumkk, C8095cWbN6pumKk cwbn6pumkk2) {
        this.onSuccess = cwbn6pumkk;
        this.onError = cwbn6pumkk2;
    }

    public void dispose() {
        DisposableHelper.dispose(this);
    }

    public boolean hasCustomOnError() {
        return this.onError != C8089HISPj7KHQ7.Wja3o2vx62;
    }

    public boolean isDisposed() {
        return get() == DisposableHelper.DISPOSED;
    }

    public void onError(Throwable th) {
        lazySet(DisposableHelper.DISPOSED);
        try {
            this.onError.accept(th);
        } catch (Throwable th2) {
            C3607eyd3OXAZgV.Oooo0OO(th2);
            C8252OooO0OO.OooOo00(new CompositeException(th, th2));
        }
    }

    public void onSubscribe(C9997Wja3o2vx62 wja3o2vx62) {
        DisposableHelper.setOnce(this, wja3o2vx62);
    }

    public void onSuccess(T t) {
        lazySet(DisposableHelper.DISPOSED);
        try {
            this.onSuccess.accept(t);
        } catch (Throwable th) {
            C3607eyd3OXAZgV.Oooo0OO(th);
            C8252OooO0OO.OooOo00(th);
        }
    }
}
