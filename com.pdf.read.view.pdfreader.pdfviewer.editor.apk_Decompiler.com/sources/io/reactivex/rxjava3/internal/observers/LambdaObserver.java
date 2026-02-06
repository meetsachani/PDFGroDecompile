package io.reactivex.rxjava3.internal.observers;

import io.reactivex.rxjava3.exceptions.CompositeException;
import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.oO0o000O.C8081OooO0Oo;
import oOOO0O0O.oO0o0O0.C8089HISPj7KHQ7;
import oOOO0O0O.oO0o0O00.C8092HISPj7KHQ7;
import oOOO0O0O.oO0o0O00.C8095cWbN6pumKk;
import oOOO0O0O.oO0oOO0O.C8252OooO0OO;
import oOOO0O0O.ooOOoOoo.C9997Wja3o2vx62;

public final class LambdaObserver<T> extends AtomicReference<C9997Wja3o2vx62> implements C8081OooO0Oo, C9997Wja3o2vx62 {
    private static final long serialVersionUID = -7251123623727029452L;
    final C8092HISPj7KHQ7 onComplete;
    final C8095cWbN6pumKk onError;
    final C8095cWbN6pumKk onNext;
    final C8095cWbN6pumKk onSubscribe;

    public LambdaObserver(C8095cWbN6pumKk cwbn6pumkk, C8095cWbN6pumKk cwbn6pumkk2, C8092HISPj7KHQ7 hISPj7KHQ7, C8095cWbN6pumKk cwbn6pumkk3) {
        this.onNext = cwbn6pumkk;
        this.onError = cwbn6pumkk2;
        this.onSubscribe = cwbn6pumkk3;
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

    public void onComplete() {
        if (!isDisposed()) {
            lazySet(DisposableHelper.DISPOSED);
            try {
                this.onComplete.getClass();
            } catch (Throwable th) {
                C3607eyd3OXAZgV.Oooo0OO(th);
                C8252OooO0OO.OooOo00(th);
            }
        }
    }

    public void onError(Throwable th) {
        if (!isDisposed()) {
            lazySet(DisposableHelper.DISPOSED);
            try {
                this.onError.accept(th);
            } catch (Throwable th2) {
                C3607eyd3OXAZgV.Oooo0OO(th2);
                C8252OooO0OO.OooOo00(new CompositeException(th, th2));
            }
        } else {
            C8252OooO0OO.OooOo00(th);
        }
    }

    public void onNext(T t) {
        if (!isDisposed()) {
            try {
                this.onNext.accept(t);
            } catch (Throwable th) {
                C3607eyd3OXAZgV.Oooo0OO(th);
                ((C9997Wja3o2vx62) get()).dispose();
                onError(th);
            }
        }
    }

    public void onSubscribe(C9997Wja3o2vx62 wja3o2vx62) {
        if (DisposableHelper.setOnce(this, wja3o2vx62)) {
            try {
                this.onSubscribe.accept(this);
            } catch (Throwable th) {
                C3607eyd3OXAZgV.Oooo0OO(th);
                wja3o2vx62.dispose();
                onError(th);
            }
        }
    }
}
