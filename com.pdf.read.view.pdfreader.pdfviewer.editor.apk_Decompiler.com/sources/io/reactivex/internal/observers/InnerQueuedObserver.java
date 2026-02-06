package io.reactivex.internal.observers;

import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.queue.SpscArrayQueue;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.oO0OOO0.C7781OooO;
import oOOO0O0O.oO0OOOO0.Wja3o2vx62;
import oOOO0O0O.oO0Oo0.HISPj7KHQ7;
import oOOO0O0O.oO0Oo00.C7898Wja3o2vx62;
import oOOO0O0O.oO0Oo00.cWbN6pumKk;
import oOOO0O0O.oO0OoOO.C7960HISPj7KHQ7;

public final class InnerQueuedObserver<T> extends AtomicReference<Wja3o2vx62> implements C7781OooO, Wja3o2vx62 {
    private static final long serialVersionUID = -5417183359794346637L;
    volatile boolean done;
    int fusionMode;
    final HISPj7KHQ7 parent;
    final int prefetch;
    cWbN6pumKk queue;

    public InnerQueuedObserver(HISPj7KHQ7 hISPj7KHQ7, int i) {
        this.parent = hISPj7KHQ7;
        this.prefetch = i;
    }

    public void dispose() {
        DisposableHelper.dispose(this);
    }

    public int fusionMode() {
        return this.fusionMode;
    }

    public boolean isDisposed() {
        return DisposableHelper.isDisposed((Wja3o2vx62) get());
    }

    public boolean isDone() {
        return this.done;
    }

    public void onComplete() {
        this.parent.innerComplete(this);
    }

    public void onError(Throwable th) {
        this.parent.innerError(this, th);
    }

    public void onNext(T t) {
        if (this.fusionMode == 0) {
            this.parent.innerNext(this, t);
        } else {
            this.parent.drain();
        }
    }

    public void onSubscribe(Wja3o2vx62 wja3o2vx62) {
        if (DisposableHelper.setOnce(this, wja3o2vx62)) {
            if (wja3o2vx62 instanceof C7898Wja3o2vx62) {
                C7898Wja3o2vx62 wja3o2vx622 = (C7898Wja3o2vx62) wja3o2vx62;
                int requestFusion = wja3o2vx622.requestFusion(3);
                if (requestFusion == 1) {
                    this.fusionMode = requestFusion;
                    this.queue = wja3o2vx622;
                    this.done = true;
                    this.parent.innerComplete(this);
                    return;
                } else if (requestFusion == 2) {
                    this.fusionMode = requestFusion;
                    this.queue = wja3o2vx622;
                    return;
                }
            }
            int i = -this.prefetch;
            this.queue = i < 0 ? new C7960HISPj7KHQ7(-i) : new SpscArrayQueue(i);
        }
    }

    public cWbN6pumKk queue() {
        return this.queue;
    }

    public void setDone() {
        this.done = true;
    }
}
