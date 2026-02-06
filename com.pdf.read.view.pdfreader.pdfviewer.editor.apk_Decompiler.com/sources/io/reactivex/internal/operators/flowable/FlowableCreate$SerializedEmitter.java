package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.util.AtomicThrowable;
import java.util.concurrent.atomic.AtomicInteger;
import oOOO0O0O.o0000O0.DxDJysLV5r;
import oOOO0O0O.oO0OOO0.C7799R7N8DF4OVS;
import oOOO0O0O.oO0OOOO0.Wja3o2vx62;
import oOOO0O0O.oO0OOo0.C7866R7N8DF4OVS;
import oOOO0O0O.oO0Oo00.C7897R7N8DF4OVS;
import oOOO0O0O.oO0OoOO.C7960HISPj7KHQ7;

final class FlowableCreate$SerializedEmitter<T> extends AtomicInteger implements C7799R7N8DF4OVS {
    private static final long serialVersionUID = 4883307006032401862L;
    volatile boolean done;
    final FlowableCreate$BaseEmitter<T> emitter;
    final AtomicThrowable error = new AtomicThrowable();
    final C7897R7N8DF4OVS queue = new C7960HISPj7KHQ7(16);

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
        C7897R7N8DF4OVS r7n8df4ovs = this.queue;
        AtomicThrowable atomicThrowable = this.error;
        int i = 1;
        while (!flowableCreate$BaseEmitter.isCancelled()) {
            if (atomicThrowable.get() != null) {
                r7n8df4ovs.clear();
                flowableCreate$BaseEmitter.onError(atomicThrowable.terminate());
                return;
            }
            boolean z = this.done;
            Object poll = r7n8df4ovs.poll();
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
        r7n8df4ovs.clear();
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
            DxDJysLV5r.OooOOo(th);
        }
    }

    public void onNext(T t) {
        if (!this.emitter.isCancelled() && !this.done) {
            if (t == null) {
                onError(new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources."));
                return;
            }
            if (get() != 0 || !compareAndSet(0, 1)) {
                C7897R7N8DF4OVS r7n8df4ovs = this.queue;
                synchronized (r7n8df4ovs) {
                    r7n8df4ovs.offer(t);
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

    public C7799R7N8DF4OVS serialize() {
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
        if (!this.emitter.isCancelled() && !this.done) {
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
