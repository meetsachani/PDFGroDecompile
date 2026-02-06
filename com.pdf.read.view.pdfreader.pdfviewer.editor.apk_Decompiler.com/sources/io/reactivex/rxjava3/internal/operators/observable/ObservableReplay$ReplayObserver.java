package io.reactivex.rxjava3.internal.operators.observable;

import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.oO0o000O.C8081OooO0Oo;
import oOOO0O0O.oO0oOO0O.C8252OooO0OO;
import oOOO0O0O.ooOOoOoo.C9997Wja3o2vx62;

final class ObservableReplay$ReplayObserver<T> extends AtomicReference<C9997Wja3o2vx62> implements C8081OooO0Oo, C9997Wja3o2vx62 {
    static final ObservableReplay$InnerDisposable[] EMPTY = new ObservableReplay$InnerDisposable[0];
    static final ObservableReplay$InnerDisposable[] TERMINATED = new ObservableReplay$InnerDisposable[0];
    private static final long serialVersionUID = -533785617179540163L;
    final eyd3OXAZgV buffer;
    final AtomicReference<ObservableReplay$ReplayObserver<T>> current;
    boolean done;
    final AtomicReference<ObservableReplay$InnerDisposable[]> observers = new AtomicReference<>(EMPTY);
    final AtomicBoolean shouldConnect = new AtomicBoolean();

    public ObservableReplay$ReplayObserver(eyd3OXAZgV eyd3oxazgv, AtomicReference<ObservableReplay$ReplayObserver<T>> atomicReference) {
        this.buffer = eyd3oxazgv;
        this.current = atomicReference;
    }

    public boolean add(ObservableReplay$InnerDisposable<T> observableReplay$InnerDisposable) {
        while (true) {
            ObservableReplay$InnerDisposable[] observableReplay$InnerDisposableArr = this.observers.get();
            if (observableReplay$InnerDisposableArr == TERMINATED) {
                return false;
            }
            int length = observableReplay$InnerDisposableArr.length;
            ObservableReplay$InnerDisposable[] observableReplay$InnerDisposableArr2 = new ObservableReplay$InnerDisposable[(length + 1)];
            System.arraycopy(observableReplay$InnerDisposableArr, 0, observableReplay$InnerDisposableArr2, 0, length);
            observableReplay$InnerDisposableArr2[length] = observableReplay$InnerDisposable;
            AtomicReference<ObservableReplay$InnerDisposable[]> atomicReference = this.observers;
            while (true) {
                if (atomicReference.compareAndSet(observableReplay$InnerDisposableArr, observableReplay$InnerDisposableArr2)) {
                    return true;
                }
                if (atomicReference.get() != observableReplay$InnerDisposableArr) {
                }
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:1:0x0009 A[LOOP:0: B:1:0x0009->B:4:0x0015, LOOP_START] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void dispose() {
        /*
            r2 = this;
            java.util.concurrent.atomic.AtomicReference<io.reactivex.rxjava3.internal.operators.observable.ObservableReplay$InnerDisposable[]> r0 = r2.observers
            io.reactivex.rxjava3.internal.operators.observable.ObservableReplay$InnerDisposable[] r1 = TERMINATED
            r0.set(r1)
            java.util.concurrent.atomic.AtomicReference<io.reactivex.rxjava3.internal.operators.observable.ObservableReplay$ReplayObserver<T>> r0 = r2.current
        L_0x0009:
            r1 = 0
            boolean r1 = r0.compareAndSet(r2, r1)
            if (r1 == 0) goto L_0x0011
            goto L_0x0017
        L_0x0011:
            java.lang.Object r1 = r0.get()
            if (r1 == r2) goto L_0x0009
        L_0x0017:
            io.reactivex.rxjava3.internal.disposables.DisposableHelper.dispose(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.rxjava3.internal.operators.observable.ObservableReplay$ReplayObserver.dispose():void");
    }

    public boolean isDisposed() {
        return this.observers.get() == TERMINATED;
    }

    public void onComplete() {
        if (!this.done) {
            this.done = true;
            this.buffer.complete();
            replayFinal();
        }
    }

    public void onError(Throwable th) {
        if (!this.done) {
            this.done = true;
            this.buffer.error(th);
            replayFinal();
            return;
        }
        C8252OooO0OO.OooOo00(th);
    }

    public void onNext(T t) {
        if (!this.done) {
            this.buffer.next(t);
            replay();
        }
    }

    public void onSubscribe(C9997Wja3o2vx62 wja3o2vx62) {
        if (DisposableHelper.setOnce(this, wja3o2vx62)) {
            replay();
        }
    }

    public void remove(ObservableReplay$InnerDisposable<T> observableReplay$InnerDisposable) {
        ObservableReplay$InnerDisposable[] observableReplay$InnerDisposableArr;
        while (true) {
            ObservableReplay$InnerDisposable[] observableReplay$InnerDisposableArr2 = this.observers.get();
            int length = observableReplay$InnerDisposableArr2.length;
            if (length != 0) {
                int i = 0;
                while (true) {
                    if (i >= length) {
                        i = -1;
                        break;
                    } else if (observableReplay$InnerDisposableArr2[i].equals(observableReplay$InnerDisposable)) {
                        break;
                    } else {
                        i++;
                    }
                }
                if (i >= 0) {
                    if (length == 1) {
                        observableReplay$InnerDisposableArr = EMPTY;
                    } else {
                        ObservableReplay$InnerDisposable[] observableReplay$InnerDisposableArr3 = new ObservableReplay$InnerDisposable[(length - 1)];
                        System.arraycopy(observableReplay$InnerDisposableArr2, 0, observableReplay$InnerDisposableArr3, 0, i);
                        System.arraycopy(observableReplay$InnerDisposableArr2, i + 1, observableReplay$InnerDisposableArr3, i, (length - i) - 1);
                        observableReplay$InnerDisposableArr = observableReplay$InnerDisposableArr3;
                    }
                    AtomicReference<ObservableReplay$InnerDisposable[]> atomicReference = this.observers;
                    while (true) {
                        if (!atomicReference.compareAndSet(observableReplay$InnerDisposableArr2, observableReplay$InnerDisposableArr)) {
                            if (atomicReference.get() != observableReplay$InnerDisposableArr2) {
                            }
                        } else {
                            return;
                        }
                    }
                } else {
                    return;
                }
            } else {
                return;
            }
        }
    }

    public void replay() {
        for (ObservableReplay$InnerDisposable replay : this.observers.get()) {
            this.buffer.replay(replay);
        }
    }

    public void replayFinal() {
        for (ObservableReplay$InnerDisposable replay : this.observers.getAndSet(TERMINATED)) {
            this.buffer.replay(replay);
        }
    }
}
