package io.reactivex.rxjava3.internal.operators.mixed;

import io.reactivex.rxjava3.exceptions.MissingBackpressureException;
import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import io.reactivex.rxjava3.internal.util.AtomicThrowable;
import io.reactivex.rxjava3.internal.util.ErrorMode;
import io.reactivex.rxjava3.operators.SpscArrayQueue;
import java.util.concurrent.atomic.AtomicInteger;
import oOOO0O0O.oO0o000O.R7N8DF4OVS;
import oOOO0O0O.oO0o0o0.C8136DxDJysLV5r;
import oOOO0O0O.oO0o0o0.C8138R7N8DF4OVS;
import oOOO0O0O.oOOOOOoo.DxDJysLV5r;

public abstract class ConcatMapXMainSubscriber<T> extends AtomicInteger implements R7N8DF4OVS {
    private static final long serialVersionUID = -3214213361171757852L;
    volatile boolean cancelled;
    volatile boolean done;
    final ErrorMode errorMode;
    final AtomicThrowable errors = new AtomicThrowable();
    final int prefetch;
    C8138R7N8DF4OVS queue;
    boolean syncFused;
    DxDJysLV5r upstream;

    public ConcatMapXMainSubscriber(int i, ErrorMode errorMode2) {
        this.errorMode = errorMode2;
        this.prefetch = i;
    }

    public void clearValue() {
    }

    public abstract void disposeInner();

    public abstract void drain();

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
        if (t == null || this.queue.offer(t)) {
            drain();
            return;
        }
        this.upstream.cancel();
        onError(new MissingBackpressureException("queue full?!"));
    }

    public final void onSubscribe(DxDJysLV5r dxDJysLV5r) {
        if (SubscriptionHelper.validate(this.upstream, dxDJysLV5r)) {
            this.upstream = dxDJysLV5r;
            if (dxDJysLV5r instanceof C8136DxDJysLV5r) {
                C8136DxDJysLV5r dxDJysLV5r2 = (C8136DxDJysLV5r) dxDJysLV5r;
                int requestFusion = dxDJysLV5r2.requestFusion(7);
                if (requestFusion == 1) {
                    this.queue = dxDJysLV5r2;
                    this.syncFused = true;
                    this.done = true;
                    onSubscribeDownstream();
                    drain();
                    return;
                } else if (requestFusion == 2) {
                    this.queue = dxDJysLV5r2;
                    onSubscribeDownstream();
                    this.upstream.request((long) this.prefetch);
                    return;
                }
            }
            this.queue = new SpscArrayQueue(this.prefetch);
            onSubscribeDownstream();
            this.upstream.request((long) this.prefetch);
        }
    }

    public abstract void onSubscribeDownstream();

    public final void stop() {
        this.cancelled = true;
        this.upstream.cancel();
        disposeInner();
        this.errors.tryTerminateAndReport();
        if (getAndIncrement() == 0) {
            this.queue.clear();
            clearValue();
        }
    }
}
