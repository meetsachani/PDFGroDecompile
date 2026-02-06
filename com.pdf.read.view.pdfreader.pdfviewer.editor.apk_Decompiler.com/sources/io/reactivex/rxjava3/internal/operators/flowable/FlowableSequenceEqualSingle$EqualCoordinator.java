package io.reactivex.rxjava3.internal.operators.flowable;

import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import io.reactivex.rxjava3.internal.util.AtomicThrowable;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.oO0o000O.C8083OooO0oO;
import oOOO0O0O.oO0o0O0.C8089HISPj7KHQ7;
import oOOO0O0O.oO0o0O00.C8091DxDJysLV5r;
import oOOO0O0O.oO0o0OO0.C8112SJowARcXwM;
import oOOO0O0O.oO0o0o0.C8138R7N8DF4OVS;
import oOOO0O0O.oOOOOOoo.Wja3o2vx62;
import oOOO0O0O.ooOOoOoo.C9997Wja3o2vx62;

final class FlowableSequenceEqualSingle$EqualCoordinator<T> extends AtomicInteger implements C9997Wja3o2vx62, C8112SJowARcXwM {
    private static final long serialVersionUID = -6178010334400373240L;
    final C8091DxDJysLV5r comparer;
    final C8083OooO0oO downstream;
    final AtomicThrowable errors = new AtomicThrowable();
    final FlowableSequenceEqual$EqualSubscriber<T> first;
    final FlowableSequenceEqual$EqualSubscriber<T> second;
    T v1;
    T v2;

    public FlowableSequenceEqualSingle$EqualCoordinator(C8083OooO0oO oooO0oO, int i, C8091DxDJysLV5r dxDJysLV5r) {
        this.downstream = oooO0oO;
        this.first = new FlowableSequenceEqual$EqualSubscriber<>(this, i);
        this.second = new FlowableSequenceEqual$EqualSubscriber<>(this, i);
    }

    public void cancelAndClear() {
        this.first.cancel();
        this.first.clear();
        this.second.cancel();
        this.second.clear();
    }

    public void dispose() {
        this.first.cancel();
        this.second.cancel();
        this.errors.tryTerminateAndReport();
        if (getAndIncrement() == 0) {
            this.first.clear();
            this.second.clear();
        }
    }

    public void drain() {
        if (getAndIncrement() == 0) {
            int i = 1;
            do {
                C8138R7N8DF4OVS r7n8df4ovs = this.first.queue;
                C8138R7N8DF4OVS r7n8df4ovs2 = this.second.queue;
                if (r7n8df4ovs != null && r7n8df4ovs2 != null) {
                    while (!isDisposed()) {
                        if (((Throwable) this.errors.get()) != null) {
                            cancelAndClear();
                            this.errors.tryTerminateConsumer(this.downstream);
                            return;
                        }
                        boolean z = this.first.done;
                        T t = this.v1;
                        if (t == null) {
                            try {
                                t = r7n8df4ovs.poll();
                                this.v1 = t;
                            } catch (Throwable th) {
                                C3607eyd3OXAZgV.Oooo0OO(th);
                                cancelAndClear();
                                this.errors.tryAddThrowableOrReport(th);
                                this.errors.tryTerminateConsumer(this.downstream);
                                return;
                            }
                        }
                        boolean z2 = false;
                        boolean z3 = t == null;
                        boolean z4 = this.second.done;
                        T t2 = this.v2;
                        if (t2 == null) {
                            try {
                                t2 = r7n8df4ovs2.poll();
                                this.v2 = t2;
                            } catch (Throwable th2) {
                                C3607eyd3OXAZgV.Oooo0OO(th2);
                                cancelAndClear();
                                this.errors.tryAddThrowableOrReport(th2);
                                this.errors.tryTerminateConsumer(this.downstream);
                                return;
                            }
                        }
                        if (t2 == null) {
                            z2 = true;
                        }
                        if (z && z4 && z3 && z2) {
                            this.downstream.onSuccess(Boolean.TRUE);
                            return;
                        } else if (z && z4 && z3 != z2) {
                            cancelAndClear();
                            this.downstream.onSuccess(Boolean.FALSE);
                            return;
                        } else if (!z3 && !z2) {
                            try {
                                ((C8089HISPj7KHQ7) this.comparer).getClass();
                                if (!Objects.equals(t, t2)) {
                                    cancelAndClear();
                                    this.downstream.onSuccess(Boolean.FALSE);
                                    return;
                                }
                                this.v1 = null;
                                this.v2 = null;
                                this.first.request();
                                this.second.request();
                            } catch (Throwable th3) {
                                C3607eyd3OXAZgV.Oooo0OO(th3);
                                cancelAndClear();
                                this.errors.tryAddThrowableOrReport(th3);
                                this.errors.tryTerminateConsumer(this.downstream);
                                return;
                            }
                        }
                    }
                    this.first.clear();
                    this.second.clear();
                    return;
                } else if (isDisposed()) {
                    this.first.clear();
                    this.second.clear();
                    return;
                } else if (((Throwable) this.errors.get()) != null) {
                    cancelAndClear();
                    this.errors.tryTerminateConsumer(this.downstream);
                    return;
                }
                i = addAndGet(-i);
            } while (i != 0);
        }
    }

    public void innerError(Throwable th) {
        if (this.errors.tryAddThrowableOrReport(th)) {
            drain();
        }
    }

    public boolean isDisposed() {
        return this.first.get() == SubscriptionHelper.CANCELLED;
    }

    public void subscribe(Wja3o2vx62 wja3o2vx62, Wja3o2vx62 wja3o2vx622) {
        wja3o2vx62.subscribe(this.first);
        wja3o2vx622.subscribe(this.second);
    }
}
