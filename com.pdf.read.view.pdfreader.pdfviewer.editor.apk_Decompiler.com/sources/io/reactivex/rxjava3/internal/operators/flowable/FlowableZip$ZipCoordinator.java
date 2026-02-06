package io.reactivex.rxjava3.internal.operators.flowable;

import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import io.reactivex.rxjava3.internal.util.AtomicThrowable;
import java.util.Arrays;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import oOOO0O0O.o0O000oo.C3595DxDJysLV5r;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.oO0o0O00.SJowARcXwM;
import oOOO0O0O.oO0o0o0.C8138R7N8DF4OVS;
import oOOO0O0O.oOOOOOoo.DxDJysLV5r;
import oOOO0O0O.oOOOOOoo.Wja3o2vx62;
import oOOO0O0O.oOOOOOoo.eyd3OXAZgV;

final class FlowableZip$ZipCoordinator<T, R> extends AtomicInteger implements DxDJysLV5r {
    private static final long serialVersionUID = -2434867452883857743L;
    volatile boolean cancelled;
    final Object[] current;
    final boolean delayErrors;
    final eyd3OXAZgV downstream;
    final AtomicThrowable errors;
    final AtomicLong requested;
    final FlowableZip$ZipSubscriber<T, R>[] subscribers;
    final SJowARcXwM zipper;

    public FlowableZip$ZipCoordinator(eyd3OXAZgV eyd3oxazgv, SJowARcXwM sJowARcXwM, int i, int i2, boolean z) {
        this.downstream = eyd3oxazgv;
        this.zipper = sJowARcXwM;
        this.delayErrors = z;
        FlowableZip$ZipSubscriber<T, R>[] flowableZip$ZipSubscriberArr = new FlowableZip$ZipSubscriber[i];
        for (int i3 = 0; i3 < i; i3++) {
            flowableZip$ZipSubscriberArr[i3] = new FlowableZip$ZipSubscriber<>(this, i2);
        }
        this.current = new Object[i];
        this.subscribers = flowableZip$ZipSubscriberArr;
        this.requested = new AtomicLong();
        this.errors = new AtomicThrowable();
    }

    public void cancel() {
        if (!this.cancelled) {
            this.cancelled = true;
            cancelAll();
        }
    }

    public void cancelAll() {
        for (FlowableZip$ZipSubscriber<T, R> cancel : this.subscribers) {
            cancel.cancel();
        }
    }

    public void drain() {
        int i;
        Object obj;
        Object obj2;
        if (getAndIncrement() == 0) {
            eyd3OXAZgV eyd3oxazgv = this.downstream;
            FlowableZip$ZipSubscriber<T, R>[] flowableZip$ZipSubscriberArr = this.subscribers;
            int length = flowableZip$ZipSubscriberArr.length;
            Object[] objArr = this.current;
            int i2 = 1;
            do {
                long j = this.requested.get();
                long j2 = 0;
                while (true) {
                    i = (j > j2 ? 1 : (j == j2 ? 0 : -1));
                    if (i == 0) {
                        break;
                    } else if (!this.cancelled) {
                        if (this.delayErrors || this.errors.get() == null) {
                            boolean z = false;
                            for (int i3 = 0; i3 < length; i3++) {
                                FlowableZip$ZipSubscriber<T, R> flowableZip$ZipSubscriber = flowableZip$ZipSubscriberArr[i3];
                                if (objArr[i3] == null) {
                                    boolean z2 = flowableZip$ZipSubscriber.done;
                                    C8138R7N8DF4OVS r7n8df4ovs = flowableZip$ZipSubscriber.queue;
                                    if (r7n8df4ovs != null) {
                                        try {
                                            obj2 = r7n8df4ovs.poll();
                                        } catch (Throwable th) {
                                            Throwable th2 = th;
                                            C3607eyd3OXAZgV.Oooo0OO(th2);
                                            this.errors.tryAddThrowableOrReport(th2);
                                            if (!this.delayErrors) {
                                                cancelAll();
                                                this.errors.tryTerminateConsumer(eyd3oxazgv);
                                                return;
                                            }
                                            obj2 = null;
                                            z2 = true;
                                        }
                                    } else {
                                        obj2 = null;
                                    }
                                    boolean z3 = obj2 == null;
                                    if (z2 && z3) {
                                        cancelAll();
                                        this.errors.tryTerminateConsumer(eyd3oxazgv);
                                        return;
                                    } else if (!z3) {
                                        objArr[i3] = obj2;
                                    } else {
                                        z = true;
                                    }
                                }
                            }
                            if (z) {
                                break;
                            }
                            try {
                                Object apply = this.zipper.apply(objArr.clone());
                                Objects.requireNonNull(apply, "The zipper returned a null value");
                                eyd3oxazgv.onNext(apply);
                                j2++;
                                Arrays.fill(objArr, (Object) null);
                            } catch (Throwable th3) {
                                C3607eyd3OXAZgV.Oooo0OO(th3);
                                cancelAll();
                                this.errors.tryAddThrowableOrReport(th3);
                                this.errors.tryTerminateConsumer(eyd3oxazgv);
                                return;
                            }
                        } else {
                            cancelAll();
                            this.errors.tryTerminateConsumer(eyd3oxazgv);
                            return;
                        }
                    } else {
                        return;
                    }
                }
                if (i == 0) {
                    if (!this.cancelled) {
                        if (this.delayErrors || this.errors.get() == null) {
                            for (int i4 = 0; i4 < length; i4++) {
                                FlowableZip$ZipSubscriber<T, R> flowableZip$ZipSubscriber2 = flowableZip$ZipSubscriberArr[i4];
                                if (objArr[i4] == null) {
                                    boolean z4 = flowableZip$ZipSubscriber2.done;
                                    C8138R7N8DF4OVS r7n8df4ovs2 = flowableZip$ZipSubscriber2.queue;
                                    if (r7n8df4ovs2 != null) {
                                        try {
                                            obj = r7n8df4ovs2.poll();
                                        } catch (Throwable th4) {
                                            Throwable th5 = th4;
                                            C3607eyd3OXAZgV.Oooo0OO(th5);
                                            this.errors.tryAddThrowableOrReport(th5);
                                            if (!this.delayErrors) {
                                                cancelAll();
                                                this.errors.tryTerminateConsumer(eyd3oxazgv);
                                                return;
                                            }
                                            obj = null;
                                            z4 = true;
                                        }
                                    } else {
                                        obj = null;
                                    }
                                    boolean z5 = obj == null;
                                    if (z4 && z5) {
                                        cancelAll();
                                        this.errors.tryTerminateConsumer(eyd3oxazgv);
                                        return;
                                    } else if (!z5) {
                                        objArr[i4] = obj;
                                    }
                                }
                            }
                        } else {
                            cancelAll();
                            this.errors.tryTerminateConsumer(eyd3oxazgv);
                            return;
                        }
                    } else {
                        return;
                    }
                }
                if (j2 != 0) {
                    for (FlowableZip$ZipSubscriber<T, R> request : flowableZip$ZipSubscriberArr) {
                        request.request(j2);
                    }
                    if (j != Long.MAX_VALUE) {
                        this.requested.addAndGet(-j2);
                    }
                }
                i2 = addAndGet(-i2);
            } while (i2 != 0);
        }
    }

    public void error(FlowableZip$ZipSubscriber<T, R> flowableZip$ZipSubscriber, Throwable th) {
        if (this.errors.tryAddThrowableOrReport(th)) {
            flowableZip$ZipSubscriber.done = true;
            drain();
        }
    }

    public void request(long j) {
        if (SubscriptionHelper.validate(j)) {
            C3595DxDJysLV5r.OooO0OO(this.requested, j);
            drain();
        }
    }

    public void subscribe(Wja3o2vx62[] wja3o2vx62Arr, int i) {
        FlowableZip$ZipSubscriber<T, R>[] flowableZip$ZipSubscriberArr = this.subscribers;
        int i2 = 0;
        while (i2 < i && !this.cancelled) {
            if (this.delayErrors || this.errors.get() == null) {
                wja3o2vx62Arr[i2].subscribe(flowableZip$ZipSubscriberArr[i2]);
                i2++;
            } else {
                return;
            }
        }
    }
}
