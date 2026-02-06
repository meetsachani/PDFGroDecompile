package io.reactivex.rxjava3.internal.operators.observable;

import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.oO0o000O.C8081OooO0Oo;
import oOOO0O0O.oO0oOO0O.C8252OooO0OO;
import oOOO0O0O.ooOOoOoo.C9997Wja3o2vx62;

final class ObservablePublish$PublishConnection<T> extends AtomicReference<ObservablePublish$InnerDisposable<T>[]> implements C8081OooO0Oo, C9997Wja3o2vx62 {
    static final ObservablePublish$InnerDisposable[] EMPTY = new ObservablePublish$InnerDisposable[0];
    static final ObservablePublish$InnerDisposable[] TERMINATED = new ObservablePublish$InnerDisposable[0];
    private static final long serialVersionUID = -3251430252873581268L;
    final AtomicBoolean connect = new AtomicBoolean();
    final AtomicReference<ObservablePublish$PublishConnection<T>> current;
    Throwable error;
    final AtomicReference<C9997Wja3o2vx62> upstream;

    public ObservablePublish$PublishConnection(AtomicReference<ObservablePublish$PublishConnection<T>> atomicReference) {
        this.current = atomicReference;
        this.upstream = new AtomicReference<>();
        lazySet(EMPTY);
    }

    public boolean add(ObservablePublish$InnerDisposable<T> observablePublish$InnerDisposable) {
        ObservablePublish$InnerDisposable[] observablePublish$InnerDisposableArr;
        ObservablePublish$InnerDisposable[] observablePublish$InnerDisposableArr2;
        do {
            observablePublish$InnerDisposableArr = (ObservablePublish$InnerDisposable[]) get();
            if (observablePublish$InnerDisposableArr == TERMINATED) {
                return false;
            }
            int length = observablePublish$InnerDisposableArr.length;
            observablePublish$InnerDisposableArr2 = new ObservablePublish$InnerDisposable[(length + 1)];
            System.arraycopy(observablePublish$InnerDisposableArr, 0, observablePublish$InnerDisposableArr2, 0, length);
            observablePublish$InnerDisposableArr2[length] = observablePublish$InnerDisposable;
        } while (!compareAndSet(observablePublish$InnerDisposableArr, observablePublish$InnerDisposableArr2));
        return true;
    }

    /* JADX WARNING: Removed duplicated region for block: B:1:0x0007 A[LOOP:0: B:1:0x0007->B:4:0x0013, LOOP_START] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void dispose() {
        /*
            r2 = this;
            io.reactivex.rxjava3.internal.operators.observable.ObservablePublish$InnerDisposable[] r0 = TERMINATED
            r2.getAndSet(r0)
            java.util.concurrent.atomic.AtomicReference<io.reactivex.rxjava3.internal.operators.observable.ObservablePublish$PublishConnection<T>> r0 = r2.current
        L_0x0007:
            r1 = 0
            boolean r1 = r0.compareAndSet(r2, r1)
            if (r1 == 0) goto L_0x000f
            goto L_0x0015
        L_0x000f:
            java.lang.Object r1 = r0.get()
            if (r1 == r2) goto L_0x0007
        L_0x0015:
            java.util.concurrent.atomic.AtomicReference<oOOO0O0O.ooOOoOoo.Wja3o2vx62> r0 = r2.upstream
            io.reactivex.rxjava3.internal.disposables.DisposableHelper.dispose(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.rxjava3.internal.operators.observable.ObservablePublish$PublishConnection.dispose():void");
    }

    public boolean isDisposed() {
        return get() == TERMINATED;
    }

    public void onComplete() {
        this.upstream.lazySet(DisposableHelper.DISPOSED);
        for (ObservablePublish$InnerDisposable observablePublish$InnerDisposable : (ObservablePublish$InnerDisposable[]) getAndSet(TERMINATED)) {
            observablePublish$InnerDisposable.downstream.onComplete();
        }
    }

    public void onError(Throwable th) {
        C9997Wja3o2vx62 wja3o2vx62 = this.upstream.get();
        DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
        if (wja3o2vx62 != disposableHelper) {
            this.error = th;
            this.upstream.lazySet(disposableHelper);
            for (ObservablePublish$InnerDisposable observablePublish$InnerDisposable : (ObservablePublish$InnerDisposable[]) getAndSet(TERMINATED)) {
                observablePublish$InnerDisposable.downstream.onError(th);
            }
            return;
        }
        C8252OooO0OO.OooOo00(th);
    }

    public void onNext(T t) {
        for (ObservablePublish$InnerDisposable observablePublish$InnerDisposable : (ObservablePublish$InnerDisposable[]) get()) {
            observablePublish$InnerDisposable.downstream.onNext(t);
        }
    }

    public void onSubscribe(C9997Wja3o2vx62 wja3o2vx62) {
        DisposableHelper.setOnce(this.upstream, wja3o2vx62);
    }

    public void remove(ObservablePublish$InnerDisposable<T> observablePublish$InnerDisposable) {
        ObservablePublish$InnerDisposable<T>[] observablePublish$InnerDisposableArr;
        ObservablePublish$InnerDisposable[] observablePublish$InnerDisposableArr2;
        do {
            observablePublish$InnerDisposableArr = (ObservablePublish$InnerDisposable[]) get();
            int length = observablePublish$InnerDisposableArr.length;
            if (length != 0) {
                int i = 0;
                while (true) {
                    if (i >= length) {
                        i = -1;
                        break;
                    } else if (observablePublish$InnerDisposableArr[i] == observablePublish$InnerDisposable) {
                        break;
                    } else {
                        i++;
                    }
                }
                if (i >= 0) {
                    observablePublish$InnerDisposableArr2 = EMPTY;
                    if (length != 1) {
                        observablePublish$InnerDisposableArr2 = new ObservablePublish$InnerDisposable[(length - 1)];
                        System.arraycopy(observablePublish$InnerDisposableArr, 0, observablePublish$InnerDisposableArr2, 0, i);
                        System.arraycopy(observablePublish$InnerDisposableArr, i + 1, observablePublish$InnerDisposableArr2, i, (length - i) - 1);
                    }
                } else {
                    return;
                }
            } else {
                return;
            }
        } while (!compareAndSet(observablePublish$InnerDisposableArr, observablePublish$InnerDisposableArr2));
    }
}
