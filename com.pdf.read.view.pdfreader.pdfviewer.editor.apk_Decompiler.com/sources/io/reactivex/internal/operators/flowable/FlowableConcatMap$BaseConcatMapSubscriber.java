package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import java.util.concurrent.atomic.AtomicInteger;
import oOOO0O0O.oO0OOO0.C7800SJowARcXwM;
import oOOO0O0O.oO0OOo0.C7867SJowARcXwM;
import oOOO0O0O.oO0Oo00.C7895DxDJysLV5r;
import oOOO0O0O.oO0Oo00.cWbN6pumKk;
import oOOO0O0O.oO0Oo0o0.R7N8DF4OVS;
import oOOO0O0O.oOOOOOoo.DxDJysLV5r;

abstract class FlowableConcatMap$BaseConcatMapSubscriber<T, R> extends AtomicInteger implements C7800SJowARcXwM, R7N8DF4OVS, DxDJysLV5r {
    private static final long serialVersionUID = -3511336836796789179L;
    volatile boolean active;
    volatile boolean cancelled;
    int consumed;
    volatile boolean done;
    final AtomicThrowable errors = new AtomicThrowable();
    final FlowableConcatMap$ConcatMapInner<R> inner = new FlowableConcatMap$ConcatMapInner<>(this);
    final int limit;
    final C7867SJowARcXwM mapper;
    final int prefetch;
    cWbN6pumKk queue;
    int sourceMode;
    DxDJysLV5r upstream;

    public FlowableConcatMap$BaseConcatMapSubscriber(C7867SJowARcXwM sJowARcXwM, int i) {
        this.mapper = sJowARcXwM;
        this.prefetch = i;
        this.limit = i - (i >> 2);
    }

    public abstract /* synthetic */ void cancel();

    public abstract void drain();

    public final void innerComplete() {
        this.active = false;
        drain();
    }

    public abstract /* synthetic */ void innerError(Throwable th);

    public abstract /* synthetic */ void innerNext(Object obj);

    public final void onComplete() {
        this.done = true;
        drain();
    }

    public abstract /* synthetic */ void onError(Throwable th);

    public final void onNext(T t) {
        if (this.sourceMode == 2 || this.queue.offer(t)) {
            drain();
            return;
        }
        this.upstream.cancel();
        onError(new IllegalStateException("Queue full?!"));
    }

    public final void onSubscribe(DxDJysLV5r dxDJysLV5r) {
        if (SubscriptionHelper.validate(this.upstream, dxDJysLV5r)) {
            this.upstream = dxDJysLV5r;
            if (dxDJysLV5r instanceof C7895DxDJysLV5r) {
                C7895DxDJysLV5r dxDJysLV5r2 = (C7895DxDJysLV5r) dxDJysLV5r;
                int requestFusion = dxDJysLV5r2.requestFusion(7);
                if (requestFusion == 1) {
                    this.sourceMode = requestFusion;
                    this.queue = dxDJysLV5r2;
                    this.done = true;
                    subscribeActual();
                    drain();
                    return;
                } else if (requestFusion == 2) {
                    this.sourceMode = requestFusion;
                    this.queue = dxDJysLV5r2;
                    subscribeActual();
                    dxDJysLV5r.request((long) this.prefetch);
                    return;
                }
            }
            this.queue = new SpscArrayQueue(this.prefetch);
            subscribeActual();
            dxDJysLV5r.request((long) this.prefetch);
        }
    }

    public abstract /* synthetic */ void request(long j);

    public abstract void subscribeActual();
}
