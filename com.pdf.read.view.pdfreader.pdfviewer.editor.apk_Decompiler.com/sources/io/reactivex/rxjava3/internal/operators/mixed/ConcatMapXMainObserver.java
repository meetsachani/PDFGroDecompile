package io.reactivex.rxjava3.internal.operators.mixed;

import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import io.reactivex.rxjava3.internal.util.AtomicThrowable;
import io.reactivex.rxjava3.internal.util.ErrorMode;
import java.util.concurrent.atomic.AtomicInteger;
import oOOO0O0O.oO0o000O.C8081OooO0Oo;
import oOOO0O0O.oO0o0o0.C8138R7N8DF4OVS;
import oOOO0O0O.oO0o0o0.C8139Wja3o2vx62;
import oOOO0O0O.oO0o0o0.C8140cWbN6pumKk;
import oOOO0O0O.ooOOoOoo.C9997Wja3o2vx62;

public abstract class ConcatMapXMainObserver<T> extends AtomicInteger implements C8081OooO0Oo, C9997Wja3o2vx62 {
    private static final long serialVersionUID = -3214213361171757852L;
    volatile boolean disposed;
    volatile boolean done;
    final ErrorMode errorMode;
    final AtomicThrowable errors = new AtomicThrowable();
    final int prefetch;
    C8138R7N8DF4OVS queue;
    C9997Wja3o2vx62 upstream;

    public ConcatMapXMainObserver(int i, ErrorMode errorMode2) {
        this.errorMode = errorMode2;
        this.prefetch = i;
    }

    public void clearValue() {
    }

    public final void dispose() {
        this.disposed = true;
        this.upstream.dispose();
        disposeInner();
        this.errors.tryTerminateAndReport();
        if (getAndIncrement() == 0) {
            this.queue.clear();
            clearValue();
        }
    }

    public abstract void disposeInner();

    public abstract void drain();

    public final boolean isDisposed() {
        return this.disposed;
    }

    public final void onComplete() {
        this.done = true;
        drain();
    }

    public final void onError(Throwable th) {
        if (this.errors.tryAddThrowableOrReport(th)) {
            if (this.errorMode == ErrorMode.IMMEDIATE) {
                disposeInner();
            }
            this.done = true;
            drain();
        }
    }

    public final void onNext(T t) {
        if (t != null) {
            this.queue.offer(t);
        }
        drain();
    }

    public final void onSubscribe(C9997Wja3o2vx62 wja3o2vx62) {
        if (DisposableHelper.validate(this.upstream, wja3o2vx62)) {
            this.upstream = wja3o2vx62;
            if (wja3o2vx62 instanceof C8139Wja3o2vx62) {
                C8139Wja3o2vx62 wja3o2vx622 = (C8139Wja3o2vx62) wja3o2vx62;
                int requestFusion = wja3o2vx622.requestFusion(7);
                if (requestFusion == 1) {
                    this.queue = wja3o2vx622;
                    this.done = true;
                    onSubscribeDownstream();
                    drain();
                    return;
                } else if (requestFusion == 2) {
                    this.queue = wja3o2vx622;
                    onSubscribeDownstream();
                    return;
                }
            }
            this.queue = new C8140cWbN6pumKk(this.prefetch);
            onSubscribeDownstream();
        }
    }

    public abstract void onSubscribeDownstream();
}
