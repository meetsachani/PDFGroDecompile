package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.util.AtomicThrowable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicReferenceArray;
import oOOO0O0O.o0000O0.DxDJysLV5r;
import oOOO0O0O.o0ooO00o.C6676OooO0o;
import oOOO0O0O.oO0OOO0.C7781OooO;
import oOOO0O0O.oO0OOO0.C7789OooO0oo;
import oOOO0O0O.oO0OOOO0.Wja3o2vx62;
import oOOO0O0O.oO0OOo0.C7867SJowARcXwM;
import oOOO0O0O.oO0OOoO.C7880Wja3o2vx62;

final class ObservableWithLatestFromMany$WithLatestFromObserver<T, R> extends AtomicInteger implements C7781OooO, Wja3o2vx62 {
    private static final long serialVersionUID = 1577321883966341961L;
    final C7867SJowARcXwM combiner;
    volatile boolean done;
    final C7781OooO downstream;
    final AtomicThrowable error;
    final ObservableWithLatestFromMany$WithLatestInnerObserver[] observers;
    final AtomicReference<Wja3o2vx62> upstream;
    final AtomicReferenceArray<Object> values;

    public ObservableWithLatestFromMany$WithLatestFromObserver(C7781OooO oooO, C7867SJowARcXwM sJowARcXwM, int i) {
        this.downstream = oooO;
        this.combiner = sJowARcXwM;
        ObservableWithLatestFromMany$WithLatestInnerObserver[] observableWithLatestFromMany$WithLatestInnerObserverArr = new ObservableWithLatestFromMany$WithLatestInnerObserver[i];
        for (int i2 = 0; i2 < i; i2++) {
            observableWithLatestFromMany$WithLatestInnerObserverArr[i2] = new ObservableWithLatestFromMany$WithLatestInnerObserver(this, i2);
        }
        this.observers = observableWithLatestFromMany$WithLatestInnerObserverArr;
        this.values = new AtomicReferenceArray<>(i);
        this.upstream = new AtomicReference<>();
        this.error = new AtomicThrowable();
    }

    public void cancelAllBut(int i) {
        ObservableWithLatestFromMany$WithLatestInnerObserver[] observableWithLatestFromMany$WithLatestInnerObserverArr = this.observers;
        for (int i2 = 0; i2 < observableWithLatestFromMany$WithLatestInnerObserverArr.length; i2++) {
            if (i2 != i) {
                observableWithLatestFromMany$WithLatestInnerObserverArr[i2].dispose();
            }
        }
    }

    public void dispose() {
        DisposableHelper.dispose(this.upstream);
        for (ObservableWithLatestFromMany$WithLatestInnerObserver dispose : this.observers) {
            dispose.dispose();
        }
    }

    public void innerComplete(int i, boolean z) {
        if (!z) {
            this.done = true;
            cancelAllBut(i);
            C6676OooO0o.o000OOo(this.downstream, this, this.error);
        }
    }

    public void innerError(int i, Throwable th) {
        this.done = true;
        DisposableHelper.dispose(this.upstream);
        cancelAllBut(i);
        C6676OooO0o.o000000O(this.downstream, th, this, this.error);
    }

    public void innerNext(int i, Object obj) {
        this.values.set(i, obj);
    }

    public boolean isDisposed() {
        return DisposableHelper.isDisposed(this.upstream.get());
    }

    public void onComplete() {
        if (!this.done) {
            this.done = true;
            cancelAllBut(-1);
            C6676OooO0o.o000OOo(this.downstream, this, this.error);
        }
    }

    public void onError(Throwable th) {
        if (this.done) {
            DxDJysLV5r.OooOOo(th);
            return;
        }
        this.done = true;
        cancelAllBut(-1);
        C6676OooO0o.o000000O(this.downstream, th, this, this.error);
    }

    public void onNext(T t) {
        if (!this.done) {
            AtomicReferenceArray<Object> atomicReferenceArray = this.values;
            int length = atomicReferenceArray.length();
            Object[] objArr = new Object[(length + 1)];
            int i = 0;
            objArr[0] = t;
            while (i < length) {
                Object obj = atomicReferenceArray.get(i);
                if (obj != null) {
                    i++;
                    objArr[i] = obj;
                } else {
                    return;
                }
            }
            try {
                Object apply = this.combiner.apply(objArr);
                C7880Wja3o2vx62.Wja3o2vx62(apply, "combiner returned a null value");
                C6676OooO0o.o00000(this.downstream, apply, this, this.error);
            } catch (Throwable th) {
                DxDJysLV5r.OooOoo0(th);
                dispose();
                onError(th);
            }
        }
    }

    public void onSubscribe(Wja3o2vx62 wja3o2vx62) {
        DisposableHelper.setOnce(this.upstream, wja3o2vx62);
    }

    public void subscribe(C7789OooO0oo[] oooO0ooArr, int i) {
        ObservableWithLatestFromMany$WithLatestInnerObserver[] observableWithLatestFromMany$WithLatestInnerObserverArr = this.observers;
        AtomicReference<Wja3o2vx62> atomicReference = this.upstream;
        for (int i2 = 0; i2 < i && !DisposableHelper.isDisposed(atomicReference.get()) && !this.done; i2++) {
            oooO0ooArr[i2].subscribe(observableWithLatestFromMany$WithLatestInnerObserverArr[i2]);
        }
    }
}
