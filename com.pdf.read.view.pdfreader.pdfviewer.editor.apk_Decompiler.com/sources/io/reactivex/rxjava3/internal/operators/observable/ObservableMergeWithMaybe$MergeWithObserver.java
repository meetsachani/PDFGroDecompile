package io.reactivex.rxjava3.internal.operators.observable;

import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import io.reactivex.rxjava3.internal.util.AtomicThrowable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.oO0o000O.C8081OooO0Oo;
import oOOO0O0O.oO0o000O.DxDJysLV5r;
import oOOO0O0O.oO0o000O.cWbN6pumKk;
import oOOO0O0O.oO0o0o0.C8135BsUTWEAMAI;
import oOOO0O0O.oO0o0o0.C8140cWbN6pumKk;
import oOOO0O0O.ooOOoOoo.C9997Wja3o2vx62;

final class ObservableMergeWithMaybe$MergeWithObserver<T> extends AtomicInteger implements C8081OooO0Oo, C9997Wja3o2vx62 {
    static final int OTHER_STATE_CONSUMED_OR_EMPTY = 2;
    static final int OTHER_STATE_HAS_VALUE = 1;
    private static final long serialVersionUID = -4592979584110982903L;
    volatile boolean disposed;
    final C8081OooO0Oo downstream;
    final AtomicThrowable errors = new AtomicThrowable();
    final AtomicReference<C9997Wja3o2vx62> mainDisposable = new AtomicReference<>();
    volatile boolean mainDone;
    final OtherObserver<T> otherObserver = new OtherObserver<>(this);
    volatile int otherState;
    volatile C8135BsUTWEAMAI queue;
    T singleItem;

    public static final class OtherObserver<T> extends AtomicReference<C9997Wja3o2vx62> implements cWbN6pumKk {
        private static final long serialVersionUID = -2935427570954647017L;
        final ObservableMergeWithMaybe$MergeWithObserver<T> parent;

        public OtherObserver(ObservableMergeWithMaybe$MergeWithObserver<T> observableMergeWithMaybe$MergeWithObserver) {
            this.parent = observableMergeWithMaybe$MergeWithObserver;
        }

        public void onComplete() {
            this.parent.otherComplete();
        }

        public void onError(Throwable th) {
            this.parent.otherError(th);
        }

        public void onSubscribe(C9997Wja3o2vx62 wja3o2vx62) {
            DisposableHelper.setOnce(this, wja3o2vx62);
        }

        public void onSuccess(T t) {
            this.parent.otherSuccess(t);
        }
    }

    public ObservableMergeWithMaybe$MergeWithObserver(C8081OooO0Oo oooO0Oo) {
        this.downstream = oooO0Oo;
    }

    public void dispose() {
        this.disposed = true;
        DisposableHelper.dispose(this.mainDisposable);
        DisposableHelper.dispose(this.otherObserver);
        this.errors.tryTerminateAndReport();
        if (getAndIncrement() == 0) {
            this.queue = null;
            this.singleItem = null;
        }
    }

    public void drain() {
        if (getAndIncrement() == 0) {
            drainLoop();
        }
    }

    public void drainLoop() {
        C8081OooO0Oo oooO0Oo = this.downstream;
        int i = 1;
        while (!this.disposed) {
            if (this.errors.get() != null) {
                this.singleItem = null;
                this.queue = null;
                this.errors.tryTerminateConsumer(oooO0Oo);
                return;
            }
            int i2 = this.otherState;
            if (i2 == 1) {
                T t = this.singleItem;
                this.singleItem = null;
                this.otherState = 2;
                oooO0Oo.onNext(t);
                i2 = 2;
            }
            boolean z = this.mainDone;
            C8135BsUTWEAMAI bsUTWEAMAI = this.queue;
            Object poll = bsUTWEAMAI != null ? bsUTWEAMAI.poll() : null;
            boolean z2 = poll == null;
            if (z && z2 && i2 == 2) {
                this.queue = null;
                oooO0Oo.onComplete();
                return;
            } else if (z2) {
                i = addAndGet(-i);
                if (i == 0) {
                    return;
                }
            } else {
                oooO0Oo.onNext(poll);
            }
        }
        this.singleItem = null;
        this.queue = null;
    }

    public C8135BsUTWEAMAI getOrCreateQueue() {
        C8135BsUTWEAMAI bsUTWEAMAI = this.queue;
        if (bsUTWEAMAI != null) {
            return bsUTWEAMAI;
        }
        C8140cWbN6pumKk cwbn6pumkk = new C8140cWbN6pumKk(DxDJysLV5r.o0000OO0);
        this.queue = cwbn6pumkk;
        return cwbn6pumkk;
    }

    public boolean isDisposed() {
        return DisposableHelper.isDisposed(this.mainDisposable.get());
    }

    public void onComplete() {
        this.mainDone = true;
        drain();
    }

    public void onError(Throwable th) {
        if (this.errors.tryAddThrowableOrReport(th)) {
            DisposableHelper.dispose(this.otherObserver);
            drain();
        }
    }

    public void onNext(T t) {
        if (compareAndSet(0, 1)) {
            this.downstream.onNext(t);
            if (decrementAndGet() == 0) {
                return;
            }
        } else {
            getOrCreateQueue().offer(t);
            if (getAndIncrement() != 0) {
                return;
            }
        }
        drainLoop();
    }

    public void onSubscribe(C9997Wja3o2vx62 wja3o2vx62) {
        DisposableHelper.setOnce(this.mainDisposable, wja3o2vx62);
    }

    public void otherComplete() {
        this.otherState = 2;
        drain();
    }

    public void otherError(Throwable th) {
        if (this.errors.tryAddThrowableOrReport(th)) {
            DisposableHelper.dispose(this.mainDisposable);
            drain();
        }
    }

    public void otherSuccess(T t) {
        if (compareAndSet(0, 1)) {
            this.downstream.onNext(t);
            this.otherState = 2;
        } else {
            this.singleItem = t;
            this.otherState = 1;
            if (getAndIncrement() != 0) {
                return;
            }
        }
        drainLoop();
    }
}
