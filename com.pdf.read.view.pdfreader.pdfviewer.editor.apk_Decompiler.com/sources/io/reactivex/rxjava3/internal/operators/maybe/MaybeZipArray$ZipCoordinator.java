package io.reactivex.rxjava3.internal.operators.maybe;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.oO0o000O.cWbN6pumKk;
import oOOO0O0O.oO0o0O00.SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8252OooO0OO;
import oOOO0O0O.ooOOoOoo.C9997Wja3o2vx62;

final class MaybeZipArray$ZipCoordinator<T, R> extends AtomicInteger implements C9997Wja3o2vx62 {
    private static final long serialVersionUID = -5556924161382950569L;
    final cWbN6pumKk downstream;
    final MaybeZipArray$ZipMaybeObserver<T>[] observers;
    Object[] values;
    final SJowARcXwM zipper;

    public MaybeZipArray$ZipCoordinator(cWbN6pumKk cwbn6pumkk, int i, SJowARcXwM sJowARcXwM) {
        super(i);
        this.downstream = cwbn6pumkk;
        this.zipper = sJowARcXwM;
        MaybeZipArray$ZipMaybeObserver<T>[] maybeZipArray$ZipMaybeObserverArr = new MaybeZipArray$ZipMaybeObserver[i];
        for (int i2 = 0; i2 < i; i2++) {
            maybeZipArray$ZipMaybeObserverArr[i2] = new MaybeZipArray$ZipMaybeObserver<>(this, i2);
        }
        this.observers = maybeZipArray$ZipMaybeObserverArr;
        this.values = new Object[i];
    }

    public void dispose() {
        if (getAndSet(0) > 0) {
            for (MaybeZipArray$ZipMaybeObserver<T> dispose : this.observers) {
                dispose.dispose();
            }
            this.values = null;
        }
    }

    public void disposeExcept(int i) {
        MaybeZipArray$ZipMaybeObserver<T>[] maybeZipArray$ZipMaybeObserverArr = this.observers;
        int length = maybeZipArray$ZipMaybeObserverArr.length;
        for (int i2 = 0; i2 < i; i2++) {
            maybeZipArray$ZipMaybeObserverArr[i2].dispose();
        }
        while (true) {
            i++;
            if (i < length) {
                maybeZipArray$ZipMaybeObserverArr[i].dispose();
            } else {
                return;
            }
        }
    }

    public void innerComplete(int i) {
        if (getAndSet(0) > 0) {
            disposeExcept(i);
            this.values = null;
            this.downstream.onComplete();
        }
    }

    public void innerError(Throwable th, int i) {
        if (getAndSet(0) > 0) {
            disposeExcept(i);
            this.values = null;
            this.downstream.onError(th);
            return;
        }
        C8252OooO0OO.OooOo00(th);
    }

    public void innerSuccess(T t, int i) {
        Object[] objArr = this.values;
        if (objArr != null) {
            objArr[i] = t;
        }
        if (decrementAndGet() == 0) {
            try {
                Object apply = this.zipper.apply(objArr);
                Objects.requireNonNull(apply, "The zipper returned a null value");
                this.values = null;
                this.downstream.onSuccess(apply);
            } catch (Throwable th) {
                C3607eyd3OXAZgV.Oooo0OO(th);
                this.values = null;
                this.downstream.onError(th);
            }
        }
    }

    public boolean isDisposed() {
        return get() <= 0;
    }
}
