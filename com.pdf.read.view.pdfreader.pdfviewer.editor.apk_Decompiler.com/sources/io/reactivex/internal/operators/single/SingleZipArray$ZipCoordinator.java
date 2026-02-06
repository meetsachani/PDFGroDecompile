package io.reactivex.internal.operators.single;

import java.util.concurrent.atomic.AtomicInteger;
import oOOO0O0O.o0000O0.DxDJysLV5r;
import oOOO0O0O.oO0OOO0.C7796OooOOOo;
import oOOO0O0O.oO0OOOO0.Wja3o2vx62;
import oOOO0O0O.oO0OOo0.C7867SJowARcXwM;
import oOOO0O0O.oO0OOoO.C7880Wja3o2vx62;

final class SingleZipArray$ZipCoordinator<T, R> extends AtomicInteger implements Wja3o2vx62 {
    private static final long serialVersionUID = -5556924161382950569L;
    final C7796OooOOOo downstream;
    final SingleZipArray$ZipSingleObserver<T>[] observers;
    final Object[] values;
    final C7867SJowARcXwM zipper;

    public SingleZipArray$ZipCoordinator(C7796OooOOOo oooOOOo, int i, C7867SJowARcXwM sJowARcXwM) {
        super(i);
        this.downstream = oooOOOo;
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
            this.downstream.onError(th);
            return;
        }
        DxDJysLV5r.OooOOo(th);
    }

    public void innerSuccess(T t, int i) {
        this.values[i] = t;
        if (decrementAndGet() == 0) {
            try {
                Object apply = this.zipper.apply(this.values);
                C7880Wja3o2vx62.Wja3o2vx62(apply, "The zipper returned a null value");
                this.downstream.onSuccess(apply);
            } catch (Throwable th) {
                DxDJysLV5r.OooOoo0(th);
                this.downstream.onError(th);
            }
        }
    }

    public boolean isDisposed() {
        return get() <= 0;
    }
}
