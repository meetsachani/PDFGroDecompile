package io.reactivex.rxjava3.internal.operators.flowable;

import io.reactivex.rxjava3.exceptions.MissingBackpressureException;
import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import io.reactivex.rxjava3.operators.SpscArrayQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.oO0o000O.R7N8DF4OVS;
import oOOO0O0O.oO0o0o0.C8136DxDJysLV5r;
import oOOO0O0O.oO0o0o0.C8138R7N8DF4OVS;
import oOOO0O0O.oO0oOO0O.C8252OooO0OO;
import oOOO0O0O.oOOOOOoo.DxDJysLV5r;
import oOOO0O0O.ooOOoOoo.C9997Wja3o2vx62;

final class FlowablePublish$PublishConnection<T> extends AtomicInteger implements R7N8DF4OVS, C9997Wja3o2vx62 {
    static final FlowablePublish$InnerSubscription[] EMPTY = new FlowablePublish$InnerSubscription[0];
    static final FlowablePublish$InnerSubscription[] TERMINATED = new FlowablePublish$InnerSubscription[0];
    private static final long serialVersionUID = -1672047311619175801L;
    final int bufferSize;
    final AtomicBoolean connect = new AtomicBoolean();
    int consumed;
    final AtomicReference<FlowablePublish$PublishConnection<T>> current;
    volatile boolean done;
    Throwable error;
    volatile C8138R7N8DF4OVS queue;
    int sourceMode;
    final AtomicReference<FlowablePublish$InnerSubscription<T>[]> subscribers;
    final AtomicReference<DxDJysLV5r> upstream = new AtomicReference<>();

    public FlowablePublish$PublishConnection(AtomicReference<FlowablePublish$PublishConnection<T>> atomicReference, int i) {
        this.current = atomicReference;
        this.bufferSize = i;
        this.subscribers = new AtomicReference<>(EMPTY);
    }

    public boolean add(FlowablePublish$InnerSubscription<T> flowablePublish$InnerSubscription) {
        while (true) {
            FlowablePublish$InnerSubscription<T>[] flowablePublish$InnerSubscriptionArr = (FlowablePublish$InnerSubscription[]) this.subscribers.get();
            if (flowablePublish$InnerSubscriptionArr == TERMINATED) {
                return false;
            }
            int length = flowablePublish$InnerSubscriptionArr.length;
            FlowablePublish$InnerSubscription[] flowablePublish$InnerSubscriptionArr2 = new FlowablePublish$InnerSubscription[(length + 1)];
            System.arraycopy(flowablePublish$InnerSubscriptionArr, 0, flowablePublish$InnerSubscriptionArr2, 0, length);
            flowablePublish$InnerSubscriptionArr2[length] = flowablePublish$InnerSubscription;
            AtomicReference<FlowablePublish$InnerSubscription<T>[]> atomicReference = this.subscribers;
            while (true) {
                if (atomicReference.compareAndSet(flowablePublish$InnerSubscriptionArr, flowablePublish$InnerSubscriptionArr2)) {
                    return true;
                }
                if (atomicReference.get() != flowablePublish$InnerSubscriptionArr) {
                }
            }
        }
    }

    public boolean checkTerminated(boolean z, boolean z2) {
        if (!z || !z2) {
            return false;
        }
        Throwable th = this.error;
        if (th != null) {
            signalError(th);
            return true;
        }
        for (FlowablePublish$InnerSubscription flowablePublish$InnerSubscription : (FlowablePublish$InnerSubscription[]) this.subscribers.getAndSet(TERMINATED)) {
            if (!flowablePublish$InnerSubscription.isCancelled()) {
                flowablePublish$InnerSubscription.downstream.onComplete();
            }
        }
        return true;
    }

    /* JADX WARNING: Removed duplicated region for block: B:1:0x0009 A[LOOP:0: B:1:0x0009->B:4:0x0015, LOOP_START] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void dispose() {
        /*
            r2 = this;
            java.util.concurrent.atomic.AtomicReference<io.reactivex.rxjava3.internal.operators.flowable.FlowablePublish$InnerSubscription<T>[]> r0 = r2.subscribers
            io.reactivex.rxjava3.internal.operators.flowable.FlowablePublish$InnerSubscription[] r1 = TERMINATED
            r0.getAndSet(r1)
            java.util.concurrent.atomic.AtomicReference<io.reactivex.rxjava3.internal.operators.flowable.FlowablePublish$PublishConnection<T>> r0 = r2.current
        L_0x0009:
            r1 = 0
            boolean r1 = r0.compareAndSet(r2, r1)
            if (r1 == 0) goto L_0x0011
            goto L_0x0017
        L_0x0011:
            java.lang.Object r1 = r0.get()
            if (r1 == r2) goto L_0x0009
        L_0x0017:
            java.util.concurrent.atomic.AtomicReference<oOOO0O0O.oOOOOOoo.DxDJysLV5r> r0 = r2.upstream
            io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper.cancel(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.rxjava3.internal.operators.flowable.FlowablePublish$PublishConnection.dispose():void");
    }

    public void drain() {
        if (getAndIncrement() == 0) {
            C8138R7N8DF4OVS r7n8df4ovs = this.queue;
            int i = this.consumed;
            int i2 = this.bufferSize;
            int i3 = i2 - (i2 >> 2);
            boolean z = this.sourceMode != 1;
            int i4 = 1;
            int i5 = i;
            C8138R7N8DF4OVS r7n8df4ovs2 = r7n8df4ovs;
            int i6 = i5;
            while (true) {
                if (r7n8df4ovs2 != null) {
                    FlowablePublish$InnerSubscription<T>[] flowablePublish$InnerSubscriptionArr = (FlowablePublish$InnerSubscription[]) this.subscribers.get();
                    long j = Long.MAX_VALUE;
                    boolean z2 = false;
                    for (FlowablePublish$InnerSubscription<T> flowablePublish$InnerSubscription : flowablePublish$InnerSubscriptionArr) {
                        long j2 = flowablePublish$InnerSubscription.get();
                        if (j2 != Long.MIN_VALUE) {
                            j = Math.min(j2 - flowablePublish$InnerSubscription.emitted, j);
                            z2 = true;
                        }
                    }
                    long j3 = 0;
                    if (!z2) {
                        j = 0;
                    }
                    while (true) {
                        if (j == j3) {
                            break;
                        }
                        boolean z3 = this.done;
                        try {
                            Object poll = r7n8df4ovs2.poll();
                            boolean z4 = poll == null;
                            if (!checkTerminated(z3, z4)) {
                                if (z4) {
                                    break;
                                }
                                for (FlowablePublish$InnerSubscription<T> flowablePublish$InnerSubscription2 : flowablePublish$InnerSubscriptionArr) {
                                    if (!flowablePublish$InnerSubscription2.isCancelled()) {
                                        flowablePublish$InnerSubscription2.downstream.onNext(poll);
                                        flowablePublish$InnerSubscription2.emitted++;
                                    }
                                }
                                if (z && (i6 = i6 + 1) == i3) {
                                    this.upstream.get().request((long) i3);
                                    i6 = 0;
                                }
                                j--;
                                if (flowablePublish$InnerSubscriptionArr != this.subscribers.get()) {
                                    break;
                                }
                                j3 = 0;
                            } else {
                                return;
                            }
                        } catch (Throwable th) {
                            Throwable th2 = th;
                            C3607eyd3OXAZgV.Oooo0OO(th2);
                            this.upstream.get().cancel();
                            r7n8df4ovs2.clear();
                            this.done = true;
                            signalError(th2);
                            return;
                        }
                    }
                    if (checkTerminated(this.done, r7n8df4ovs2.isEmpty())) {
                        return;
                    }
                }
                this.consumed = i6;
                i4 = addAndGet(-i4);
                if (i4 != 0) {
                    if (r7n8df4ovs2 == null) {
                        r7n8df4ovs2 = this.queue;
                    }
                } else {
                    return;
                }
            }
        }
    }

    public boolean isDisposed() {
        return this.subscribers.get() == TERMINATED;
    }

    public void onComplete() {
        this.done = true;
        drain();
    }

    public void onError(Throwable th) {
        if (this.done) {
            C8252OooO0OO.OooOo00(th);
            return;
        }
        this.error = th;
        this.done = true;
        drain();
    }

    public void onNext(T t) {
        if (this.sourceMode != 0 || this.queue.offer(t)) {
            drain();
        } else {
            onError(new MissingBackpressureException("Prefetch queue is full?!"));
        }
    }

    public void onSubscribe(DxDJysLV5r dxDJysLV5r) {
        if (SubscriptionHelper.setOnce(this.upstream, dxDJysLV5r)) {
            if (dxDJysLV5r instanceof C8136DxDJysLV5r) {
                C8136DxDJysLV5r dxDJysLV5r2 = (C8136DxDJysLV5r) dxDJysLV5r;
                int requestFusion = dxDJysLV5r2.requestFusion(7);
                if (requestFusion == 1) {
                    this.sourceMode = requestFusion;
                    this.queue = dxDJysLV5r2;
                    this.done = true;
                    drain();
                    return;
                } else if (requestFusion == 2) {
                    this.sourceMode = requestFusion;
                    this.queue = dxDJysLV5r2;
                    dxDJysLV5r.request((long) this.bufferSize);
                    return;
                }
            }
            this.queue = new SpscArrayQueue(this.bufferSize);
            dxDJysLV5r.request((long) this.bufferSize);
        }
    }

    public void remove(FlowablePublish$InnerSubscription<T> flowablePublish$InnerSubscription) {
        FlowablePublish$InnerSubscription[] flowablePublish$InnerSubscriptionArr;
        while (true) {
            FlowablePublish$InnerSubscription<T>[] flowablePublish$InnerSubscriptionArr2 = (FlowablePublish$InnerSubscription[]) this.subscribers.get();
            int length = flowablePublish$InnerSubscriptionArr2.length;
            if (length != 0) {
                int i = 0;
                while (true) {
                    if (i >= length) {
                        i = -1;
                        break;
                    } else if (flowablePublish$InnerSubscriptionArr2[i] == flowablePublish$InnerSubscription) {
                        break;
                    } else {
                        i++;
                    }
                }
                if (i >= 0) {
                    if (length == 1) {
                        flowablePublish$InnerSubscriptionArr = EMPTY;
                    } else {
                        FlowablePublish$InnerSubscription[] flowablePublish$InnerSubscriptionArr3 = new FlowablePublish$InnerSubscription[(length - 1)];
                        System.arraycopy(flowablePublish$InnerSubscriptionArr2, 0, flowablePublish$InnerSubscriptionArr3, 0, i);
                        System.arraycopy(flowablePublish$InnerSubscriptionArr2, i + 1, flowablePublish$InnerSubscriptionArr3, i, (length - i) - 1);
                        flowablePublish$InnerSubscriptionArr = flowablePublish$InnerSubscriptionArr3;
                    }
                    AtomicReference<FlowablePublish$InnerSubscription<T>[]> atomicReference = this.subscribers;
                    while (true) {
                        if (!atomicReference.compareAndSet(flowablePublish$InnerSubscriptionArr2, flowablePublish$InnerSubscriptionArr)) {
                            if (atomicReference.get() != flowablePublish$InnerSubscriptionArr2) {
                            }
                        } else {
                            return;
                        }
                    }
                } else {
                    return;
                }
            } else {
                return;
            }
        }
    }

    public void signalError(Throwable th) {
        for (FlowablePublish$InnerSubscription flowablePublish$InnerSubscription : (FlowablePublish$InnerSubscription[]) this.subscribers.getAndSet(TERMINATED)) {
            if (!flowablePublish$InnerSubscription.isCancelled()) {
                flowablePublish$InnerSubscription.downstream.onError(th);
            }
        }
    }
}
