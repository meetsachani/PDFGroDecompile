package io.reactivex.rxjava3.internal.operators.single;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.oO0o000O.C8083OooO0oO;
import oOOO0O0O.oO0o0O00.SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8252OooO0OO;
import oOOO0O0O.ooOOoOoo.C9997Wja3o2vx62;

final class SingleZipArray$ZipCoordinator<T, R> extends AtomicInteger implements C9997Wja3o2vx62 {
    private static final long serialVersionUID = -5556924161382950569L;
    final C8083OooO0oO downstream;
    final SingleZipArray$ZipSingleObserver<T>[] observers;
    Object[] values;
    final SJowARcXwM zipper;

    public SingleZipArray$ZipCoordinator(C8083OooO0oO oooO0oO, int i, SJowARcXwM sJowARcXwM) {
        super(i);
        this.downstream = oooO0oO;
        this.zipper = sJowARcXwM;
        SingleZipArray$ZipSingleObserver<T>[] singleZipArray$ZipSingleObserverArr = new SingleZipArray$ZipSingleObserver[i];
        for (int i2 = 0; i2 < i; i2++) {
            singleZipArray$ZipSingleObserverArr[i2] = new SingleZipArray$ZipSingleObserver<>(this, i2);
        }
        this.observers = singleZipArray$ZipSingleObserverArr;
        this.values = new Object[i];
    }

    public void dispose() {
        if (getAndSet(0) > 0) {
            for (SingleZipArray$ZipSingleObserver<T> dispose : this.observers) {
                dispose.dispose();
            }
            this.values = null;
        }
    }

    public void disposeExcept(int i) {
        SingleZipArray$ZipSingleObserver<T>[] singleZipArray$ZipSingleObserverArr = this.observers;
        int length = singleZipArray$ZipSingleObserverArr.length;
        for (int i2 = 0; i2 < i; i2++) {
            singleZipArray$ZipSingleObserverArr[i2].dispose();
        }
        while (true) {
            i++;
            if (i < length) {
                singleZipArray$ZipSingleObserverArr[i].dispose();
            } else {
                return;
            }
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
