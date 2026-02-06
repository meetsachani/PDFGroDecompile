package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.util.AtomicThrowable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.o0000O0.DxDJysLV5r;
import oOOO0O0O.oO0OOO0.C7778BsUTWEAMAI;
import oOOO0O0O.oO0OOO0.C7781OooO;
import oOOO0O0O.oO0OOO0.C7783OooO0O0;
import oOOO0O0O.oO0OOOO0.Wja3o2vx62;
import oOOO0O0O.oO0Oo00.C7897R7N8DF4OVS;
import oOOO0O0O.oO0OoOO.C7960HISPj7KHQ7;

final class ObservableMergeWithMaybe$MergeWithObserver<T> extends AtomicInteger implements C7781OooO, Wja3o2vx62 {
    static final int OTHER_STATE_CONSUMED_OR_EMPTY = 2;
    static final int OTHER_STATE_HAS_VALUE = 1;
    private static final long serialVersionUID = -4592979584110982903L;
    volatile boolean disposed;
    final C7781OooO downstream;
    final AtomicThrowable error = new AtomicThrowable();
    final AtomicReference<Wja3o2vx62> mainDisposable = new AtomicReference<>();
    volatile boolean mainDone;
    final OtherObserver<T> otherObserver = new OtherObserver<>(this);
    volatile int otherState;
    volatile C7897R7N8DF4OVS queue;
    T singleItem;

    public static final class OtherObserver<T> extends AtomicReference<Wja3o2vx62> implements C7783OooO0O0 {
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

        public void onSubscribe(Wja3o2vx62 wja3o2vx62) {
            DisposableHelper.setOnce(this, wja3o2vx62);
        }

        public void onSuccess(T t) {
            this.parent.otherSuccess(t);
        }
    }

    public ObservableMergeWithMaybe$MergeWithObserver(C7781OooO oooO) {
        this.downstream = oooO;
    }

    public void dispose() {
        this.disposed = true;
        DisposableHelper.dispose(this.mainDisposable);
        DisposableHelper.dispose(this.otherObserver);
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
        C7781OooO oooO = this.downstream;
        int i = 1;
        while (!this.disposed) {
            if (this.error.get() != null) {
                this.singleItem = null;
                this.queue = null;
                oooO.onError(this.error.terminate());
                return;
            }
            int i2 = this.otherState;
            if (i2 == 1) {
                T t = this.singleItem;
                this.singleItem = null;
                this.otherState = 2;
                oooO.onNext(t);
                i2 = 2;
            }
            boolean z = this.mainDone;
            C7897R7N8DF4OVS r7n8df4ovs = this.queue;
            Object poll = r7n8df4ovs != null ? r7n8df4ovs.poll() : null;
            boolean z2 = poll == null;
            if (z && z2 && i2 == 2) {
                this.queue = null;
                oooO.onComplete();
                return;
            } else if (z2) {
                i = addAndGet(-i);
                if (i == 0) {
                    return;
                }
            } else {
                oooO.onNext(poll);
            }
        }
        this.singleItem = null;
        this.queue = null;
    }

    public C7897R7N8DF4OVS getOrCreateQueue() {
        C7897R7N8DF4OVS r7n8df4ovs = this.queue;
        if (r7n8df4ovs != null) {
            return r7n8df4ovs;
        }
        C7960HISPj7KHQ7 hISPj7KHQ7 = new C7960HISPj7KHQ7(C7778BsUTWEAMAI.o0000OO0);
        this.queue = hISPj7KHQ7;
        return hISPj7KHQ7;
    }

    public boolean isDisposed() {
        return DisposableHelper.isDisposed(this.mainDisposable.get());
    }

    public void onComplete() {
        this.mainDone = true;
        drain();
    }

    public void onError(Throwable th) {
        if (this.error.addThrowable(th)) {
            DisposableHelper.dispose(this.otherObserver);
            drain();
            return;
        }
        DxDJysLV5r.OooOOo(th);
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

    public void onSubscribe(Wja3o2vx62 wja3o2vx62) {
        DisposableHelper.setOnce(this.mainDisposable, wja3o2vx62);
    }

    public void otherComplete() {
        this.otherState = 2;
        drain();
    }

    public void otherError(Throwable th) {
        if (this.error.addThrowable(th)) {
            DisposableHelper.dispose(this.mainDisposable);
            drain();
            return;
        }
        DxDJysLV5r.OooOOo(th);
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
