package io.reactivex.rxjava3.internal.operators.observable;

import io.reactivex.rxjava3.internal.util.AtomicThrowable;
import io.reactivex.rxjava3.internal.util.HISPj7KHQ7;
import java.util.concurrent.atomic.AtomicInteger;
import oOOO0O0O.oO0o000O.OooO0O0;
import oOOO0O0O.oO0o000O.eyd3OXAZgV;
import oOOO0O0O.oO0o0O00.C8093R7N8DF4OVS;
import oOOO0O0O.oO0o0o0.C8140cWbN6pumKk;
import oOOO0O0O.oO0oOO0O.C8252OooO0OO;
import oOOO0O0O.ooOOoOoo.C9997Wja3o2vx62;

final class ObservableCreate$SerializedEmitter<T> extends AtomicInteger implements OooO0O0 {
    private static final long serialVersionUID = 4883307006032401862L;
    volatile boolean done;
    final OooO0O0 emitter;
    final AtomicThrowable errors = new AtomicThrowable();
    final C8140cWbN6pumKk queue = new C8140cWbN6pumKk(16);

    public ObservableCreate$SerializedEmitter(OooO0O0 oooO0O0) {
        this.emitter = oooO0O0;
    }

    public void drain() {
        if (getAndIncrement() == 0) {
            drainLoop();
        }
    }

    public void drainLoop() {
        OooO0O0 oooO0O0 = this.emitter;
        C8140cWbN6pumKk cwbn6pumkk = this.queue;
        AtomicThrowable atomicThrowable = this.errors;
        int i = 1;
        while (!oooO0O0.isDisposed()) {
            if (atomicThrowable.get() != null) {
                cwbn6pumkk.clear();
                atomicThrowable.tryTerminateConsumer((eyd3OXAZgV) oooO0O0);
                return;
            }
            boolean z = this.done;
            Object poll = cwbn6pumkk.poll();
            boolean z2 = poll == null;
            if (z && z2) {
                oooO0O0.onComplete();
                return;
            } else if (z2) {
                i = addAndGet(-i);
                if (i == 0) {
                    return;
                }
            } else {
                oooO0O0.onNext(poll);
            }
        }
        cwbn6pumkk.clear();
    }

    public boolean isDisposed() {
        return this.emitter.isDisposed();
    }

    public void onComplete() {
        if (!this.done && !this.emitter.isDisposed()) {
            this.done = true;
            drain();
        }
    }

    public void onError(Throwable th) {
        if (!tryOnError(th)) {
            C8252OooO0OO.OooOo00(th);
        }
    }

    public void onNext(T t) {
        if (!this.done && !this.emitter.isDisposed()) {
            if (t == null) {
                onError(HISPj7KHQ7.Wja3o2vx62("onNext called with a null value."));
                return;
            }
            if (get() != 0 || !compareAndSet(0, 1)) {
                C8140cWbN6pumKk cwbn6pumkk = this.queue;
                synchronized (cwbn6pumkk) {
                    cwbn6pumkk.offer(t);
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

    public OooO0O0 serialize() {
        return this;
    }

    public void setCancellable(C8093R7N8DF4OVS r7n8df4ovs) {
        this.emitter.setCancellable(r7n8df4ovs);
    }

    public void setDisposable(C9997Wja3o2vx62 wja3o2vx62) {
        this.emitter.setDisposable(wja3o2vx62);
    }

    public String toString() {
        return this.emitter.toString();
    }

    public boolean tryOnError(Throwable th) {
        if (!this.done && !this.emitter.isDisposed()) {
            if (th == null) {
                th = HISPj7KHQ7.Wja3o2vx62("onError called with a null Throwable.");
            }
            if (this.errors.tryAddThrowable(th)) {
                this.done = true;
                drain();
                return true;
            }
        }
        return false;
    }
}
