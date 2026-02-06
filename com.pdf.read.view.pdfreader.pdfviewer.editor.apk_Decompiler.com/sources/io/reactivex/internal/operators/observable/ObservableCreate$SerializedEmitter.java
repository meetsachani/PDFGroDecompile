package io.reactivex.internal.operators.observable;

import io.reactivex.internal.util.AtomicThrowable;
import java.util.concurrent.atomic.AtomicInteger;
import oOOO0O0O.o0000O0.DxDJysLV5r;
import oOOO0O0O.oO0OOO0.C7788OooO0oO;
import oOOO0O0O.oO0OOOO0.Wja3o2vx62;
import oOOO0O0O.oO0OOo0.C7866R7N8DF4OVS;
import oOOO0O0O.oO0OoOO.C7960HISPj7KHQ7;

final class ObservableCreate$SerializedEmitter<T> extends AtomicInteger implements C7788OooO0oO {
    private static final long serialVersionUID = 4883307006032401862L;
    volatile boolean done;
    final C7788OooO0oO emitter;
    final AtomicThrowable error = new AtomicThrowable();
    final C7960HISPj7KHQ7 queue = new C7960HISPj7KHQ7(16);

    public ObservableCreate$SerializedEmitter(C7788OooO0oO oooO0oO) {
        this.emitter = oooO0oO;
    }

    public void drain() {
        if (getAndIncrement() == 0) {
            drainLoop();
        }
    }

    public void drainLoop() {
        C7788OooO0oO oooO0oO = this.emitter;
        C7960HISPj7KHQ7 hISPj7KHQ7 = this.queue;
        AtomicThrowable atomicThrowable = this.error;
        int i = 1;
        while (!oooO0oO.isDisposed()) {
            if (atomicThrowable.get() != null) {
                hISPj7KHQ7.clear();
                oooO0oO.onError(atomicThrowable.terminate());
                return;
            }
            boolean z = this.done;
            Object poll = hISPj7KHQ7.poll();
            boolean z2 = poll == null;
            if (z && z2) {
                oooO0oO.onComplete();
                return;
            } else if (z2) {
                i = addAndGet(-i);
                if (i == 0) {
                    return;
                }
            } else {
                oooO0oO.onNext(poll);
            }
        }
        hISPj7KHQ7.clear();
    }

    public boolean isDisposed() {
        return this.emitter.isDisposed();
    }

    public void onComplete() {
        if (!this.emitter.isDisposed() && !this.done) {
            this.done = true;
            drain();
        }
    }

    public void onError(Throwable th) {
        if (!tryOnError(th)) {
            DxDJysLV5r.OooOOo(th);
        }
    }

    public void onNext(T t) {
        if (!this.emitter.isDisposed() && !this.done) {
            if (t == null) {
                onError(new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources."));
                return;
            }
            if (get() != 0 || !compareAndSet(0, 1)) {
                C7960HISPj7KHQ7 hISPj7KHQ7 = this.queue;
                synchronized (hISPj7KHQ7) {
                    hISPj7KHQ7.offer(t);
                }
                if (getAndIncrement() != 0) {
                    return;
                }
            } else {
                this.emitter.onNext(t);
                if (decrementAndGet() == 0) {
                    return;
                }
            }
            drainLoop();
        }
    }

    public C7788OooO0oO serialize() {
        return this;
    }

    public void setCancellable(C7866R7N8DF4OVS r7n8df4ovs) {
        this.emitter.setCancellable(r7n8df4ovs);
    }

    public void setDisposable(Wja3o2vx62 wja3o2vx62) {
        this.emitter.setDisposable(wja3o2vx62);
    }

    public String toString() {
        return this.emitter.toString();
    }

    public boolean tryOnError(Throwable th) {
        if (!this.emitter.isDisposed() && !this.done) {
            if (th == null) {
                th = new NullPointerException("onError called with null. Null values are generally not allowed in 2.x operators and sources.");
            }
            if (this.error.addThrowable(th)) {
                this.done = true;
                drain();
                return true;
            }
        }
        return false;
    }
}
