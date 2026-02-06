package io.reactivex.rxjava3.internal.operators.flowable;

import io.reactivex.rxjava3.internal.util.AtomicThrowable;
import io.reactivex.rxjava3.internal.util.HISPj7KHQ7;
import java.util.concurrent.atomic.AtomicInteger;
import oOOO0O0O.oO0o000O.BsUTWEAMAI;
import oOOO0O0O.oO0o000O.eyd3OXAZgV;
import oOOO0O0O.oO0o0O00.C8093R7N8DF4OVS;
import oOOO0O0O.oO0o0o0.C8135BsUTWEAMAI;
import oOOO0O0O.oO0o0o0.C8140cWbN6pumKk;
import oOOO0O0O.oO0oOO0O.C8252OooO0OO;
import oOOO0O0O.ooOOoOoo.C9997Wja3o2vx62;

final class FlowableCreate$SerializedEmitter<T> extends AtomicInteger implements BsUTWEAMAI {
    private static final long serialVersionUID = 4883307006032401862L;
    volatile boolean done;
    final FlowableCreate$BaseEmitter<T> emitter;
    final AtomicThrowable errors = new AtomicThrowable();
    final C8135BsUTWEAMAI queue = new C8140cWbN6pumKk(16);

    public FlowableCreate$SerializedEmitter(FlowableCreate$BaseEmitter<T> flowableCreate$BaseEmitter) {
        this.emitter = flowableCreate$BaseEmitter;
    }

    public void drain() {
        if (getAndIncrement() == 0) {
            drainLoop();
        }
    }

    public void drainLoop() {
        FlowableCreate$BaseEmitter<T> flowableCreate$BaseEmitter = this.emitter;
        C8135BsUTWEAMAI bsUTWEAMAI = this.queue;
        AtomicThrowable atomicThrowable = this.errors;
        int i = 1;
        while (!flowableCreate$BaseEmitter.isCancelled()) {
            if (atomicThrowable.get() != null) {
                bsUTWEAMAI.clear();
                atomicThrowable.tryTerminateConsumer((eyd3OXAZgV) flowableCreate$BaseEmitter);
                return;
            }
            boolean z = this.done;
            Object poll = bsUTWEAMAI.poll();
            boolean z2 = poll == null;
            if (z && z2) {
                flowableCreate$BaseEmitter.onComplete();
                return;
            } else if (z2) {
                i = addAndGet(-i);
                if (i == 0) {
                    return;
                }
            } else {
                flowableCreate$BaseEmitter.onNext(poll);
            }
        }
        bsUTWEAMAI.clear();
    }

    public boolean isCancelled() {
        return this.emitter.isCancelled();
    }

    public void onComplete() {
        if (!this.emitter.isCancelled() && !this.done) {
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
        if (!this.emitter.isCancelled() && !this.done) {
            if (t == null) {
                onError(HISPj7KHQ7.Wja3o2vx62("onNext called with a null value."));
                return;
            }
            if (get() != 0 || !compareAndSet(0, 1)) {
                C8135BsUTWEAMAI bsUTWEAMAI = this.queue;
                synchronized (bsUTWEAMAI) {
                    bsUTWEAMAI.offer(t);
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

    public long requested() {
        return this.emitter.requested();
    }

    public BsUTWEAMAI serialize() {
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
        if (!this.emitter.isCancelled() && !this.done) {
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
