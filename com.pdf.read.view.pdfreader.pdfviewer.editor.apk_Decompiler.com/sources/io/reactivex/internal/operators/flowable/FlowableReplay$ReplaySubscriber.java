package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.oO0OOO0.C7800SJowARcXwM;
import oOOO0O0O.oO0OOOO0.Wja3o2vx62;
import oOOO0O0O.oOOOOOoo.DxDJysLV5r;

final class FlowableReplay$ReplaySubscriber<T> extends AtomicReference<DxDJysLV5r> implements C7800SJowARcXwM, Wja3o2vx62 {
    static final FlowableReplay$InnerSubscription[] EMPTY = new FlowableReplay$InnerSubscription[0];
    static final FlowableReplay$InnerSubscription[] TERMINATED = new FlowableReplay$InnerSubscription[0];
    private static final long serialVersionUID = 7224554242710036740L;
    final C7018OooO0oO buffer;
    boolean done;
    final AtomicInteger management = new AtomicInteger();
    long maxChildRequested;
    long maxUpstreamRequested;
    final AtomicBoolean shouldConnect = new AtomicBoolean();
    final AtomicReference<FlowableReplay$InnerSubscription<T>[]> subscribers = new AtomicReference<>(EMPTY);

    public FlowableReplay$ReplaySubscriber(C7018OooO0oO oooO0oO) {
        this.buffer = oooO0oO;
    }

    public boolean add(FlowableReplay$InnerSubscription<T> flowableReplay$InnerSubscription) {
        flowableReplay$InnerSubscription.getClass();
        while (true) {
            FlowableReplay$InnerSubscription<T>[] flowableReplay$InnerSubscriptionArr = (FlowableReplay$InnerSubscription[]) this.subscribers.get();
            if (flowableReplay$InnerSubscriptionArr == TERMINATED) {
                return false;
            }
            int length = flowableReplay$InnerSubscriptionArr.length;
            FlowableReplay$InnerSubscription[] flowableReplay$InnerSubscriptionArr2 = new FlowableReplay$InnerSubscription[(length + 1)];
            System.arraycopy(flowableReplay$InnerSubscriptionArr, 0, flowableReplay$InnerSubscriptionArr2, 0, length);
            flowableReplay$InnerSubscriptionArr2[length] = flowableReplay$InnerSubscription;
            AtomicReference<FlowableReplay$InnerSubscription<T>[]> atomicReference = this.subscribers;
            while (true) {
                if (atomicReference.compareAndSet(flowableReplay$InnerSubscriptionArr, flowableReplay$InnerSubscriptionArr2)) {
                    return true;
                }
                if (atomicReference.get() != flowableReplay$InnerSubscriptionArr) {
                }
            }
        }
    }

    public void dispose() {
        this.subscribers.set(TERMINATED);
        SubscriptionHelper.cancel(this);
    }

    public boolean isDisposed() {
        return this.subscribers.get() == TERMINATED;
    }

    public void manageRequests() {
        if (this.management.getAndIncrement() == 0) {
            int i = 1;
            while (!isDisposed()) {
                FlowableReplay$InnerSubscription[] flowableReplay$InnerSubscriptionArr = (FlowableReplay$InnerSubscription[]) this.subscribers.get();
                long j = this.maxChildRequested;
                long j2 = j;
                for (FlowableReplay$InnerSubscription flowableReplay$InnerSubscription : flowableReplay$InnerSubscriptionArr) {
                    j2 = Math.max(j2, flowableReplay$InnerSubscription.totalRequested.get());
                }
                long j3 = this.maxUpstreamRequested;
                DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) get();
                long j4 = j2 - j;
                if (j4 != 0) {
                    this.maxChildRequested = j2;
                    if (dxDJysLV5r == null) {
                        long j5 = j3 + j4;
                        if (j5 < 0) {
                            j5 = Long.MAX_VALUE;
                        }
                        this.maxUpstreamRequested = j5;
                    } else if (j3 != 0) {
                        this.maxUpstreamRequested = 0;
                        dxDJysLV5r.request(j3 + j4);
                    } else {
                        dxDJysLV5r.request(j4);
                    }
                } else if (!(j3 == 0 || dxDJysLV5r == null)) {
                    this.maxUpstreamRequested = 0;
                    dxDJysLV5r.request(j3);
                }
                i = this.management.addAndGet(-i);
                if (i == 0) {
                    return;
                }
            }
        }
    }

    public void onComplete() {
        if (!this.done) {
            this.done = true;
            this.buffer.complete();
            for (FlowableReplay$InnerSubscription replay : (FlowableReplay$InnerSubscription[]) this.subscribers.getAndSet(TERMINATED)) {
                this.buffer.replay(replay);
            }
        }
    }

    public void onError(Throwable th) {
        if (!this.done) {
            this.done = true;
            this.buffer.error(th);
            for (FlowableReplay$InnerSubscription replay : (FlowableReplay$InnerSubscription[]) this.subscribers.getAndSet(TERMINATED)) {
                this.buffer.replay(replay);
            }
            return;
        }
        oOOO0O0O.o0000O0.DxDJysLV5r.OooOOo(th);
    }

    public void onNext(T t) {
        if (!this.done) {
            this.buffer.next(t);
            for (FlowableReplay$InnerSubscription replay : (FlowableReplay$InnerSubscription[]) this.subscribers.get()) {
                this.buffer.replay(replay);
            }
        }
    }

    public void onSubscribe(DxDJysLV5r dxDJysLV5r) {
        if (SubscriptionHelper.setOnce(this, dxDJysLV5r)) {
            manageRequests();
            for (FlowableReplay$InnerSubscription replay : (FlowableReplay$InnerSubscription[]) this.subscribers.get()) {
                this.buffer.replay(replay);
            }
        }
    }

    public void remove(FlowableReplay$InnerSubscription<T> flowableReplay$InnerSubscription) {
        FlowableReplay$InnerSubscription[] flowableReplay$InnerSubscriptionArr;
        while (true) {
            FlowableReplay$InnerSubscription<T>[] flowableReplay$InnerSubscriptionArr2 = (FlowableReplay$InnerSubscription[]) this.subscribers.get();
            int length = flowableReplay$InnerSubscriptionArr2.length;
            if (length != 0) {
                int i = 0;
                while (true) {
                    if (i >= length) {
                        i = -1;
                        break;
                    } else if (flowableReplay$InnerSubscriptionArr2[i].equals(flowableReplay$InnerSubscription)) {
                        break;
                    } else {
                        i++;
                    }
                }
                if (i >= 0) {
                    if (length == 1) {
                        flowableReplay$InnerSubscriptionArr = EMPTY;
                    } else {
                        FlowableReplay$InnerSubscription[] flowableReplay$InnerSubscriptionArr3 = new FlowableReplay$InnerSubscription[(length - 1)];
                        System.arraycopy(flowableReplay$InnerSubscriptionArr2, 0, flowableReplay$InnerSubscriptionArr3, 0, i);
                        System.arraycopy(flowableReplay$InnerSubscriptionArr2, i + 1, flowableReplay$InnerSubscriptionArr3, i, (length - i) - 1);
                        flowableReplay$InnerSubscriptionArr = flowableReplay$InnerSubscriptionArr3;
                    }
                    AtomicReference<FlowableReplay$InnerSubscription<T>[]> atomicReference = this.subscribers;
                    while (true) {
                        if (!atomicReference.compareAndSet(flowableReplay$InnerSubscriptionArr2, flowableReplay$InnerSubscriptionArr)) {
                            if (atomicReference.get() != flowableReplay$InnerSubscriptionArr2) {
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
}
