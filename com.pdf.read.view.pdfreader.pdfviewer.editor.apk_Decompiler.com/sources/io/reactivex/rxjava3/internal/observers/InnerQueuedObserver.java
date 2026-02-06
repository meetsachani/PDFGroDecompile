package io.reactivex.rxjava3.internal.observers;

import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import io.reactivex.rxjava3.operators.SpscArrayQueue;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.oO0o000O.C8081OooO0Oo;
import oOOO0O0O.oO0o0O0o.C8098HISPj7KHQ7;
import oOOO0O0O.oO0o0o0.C8138R7N8DF4OVS;
import oOOO0O0O.oO0o0o0.C8139Wja3o2vx62;
import oOOO0O0O.oO0o0o0.C8140cWbN6pumKk;
import oOOO0O0O.ooOOoOoo.C9997Wja3o2vx62;

public final class InnerQueuedObserver<T> extends AtomicReference<C9997Wja3o2vx62> implements C8081OooO0Oo, C9997Wja3o2vx62 {
    private static final long serialVersionUID = -5417183359794346637L;
    volatile boolean done;
    int fusionMode;
    final C8098HISPj7KHQ7 parent;
    final int prefetch;
    C8138R7N8DF4OVS queue;

    public InnerQueuedObserver(C8098HISPj7KHQ7 hISPj7KHQ7, int i) {
        this.parent = hISPj7KHQ7;
        this.prefetch = i;
    }

    public void dispose() {
        DisposableHelper.dispose(this);
    }

    public boolean isDisposed() {
        return DisposableHelper.isDisposed((C9997Wja3o2vx62) get());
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

    public void onSubscribe(C9997Wja3o2vx62 wja3o2vx62) {
        if (DisposableHelper.setOnce(this, wja3o2vx62)) {
            if (wja3o2vx62 instanceof C8139Wja3o2vx62) {
                C8139Wja3o2vx62 wja3o2vx622 = (C8139Wja3o2vx62) wja3o2vx62;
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
            this.queue = i < 0 ? new C8140cWbN6pumKk(-i) : new SpscArrayQueue(i);
        }
    }

    public C8138R7N8DF4OVS queue() {
        return this.queue;
    }

    public void setDone() {
        this.done = true;
    }
}
