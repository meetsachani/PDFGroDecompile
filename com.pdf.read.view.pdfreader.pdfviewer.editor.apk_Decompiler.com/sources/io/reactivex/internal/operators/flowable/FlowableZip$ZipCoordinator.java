package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62;
import oOOO0O0O.oO0OOo0.C7867SJowARcXwM;
import oOOO0O0O.oO0OOoO.C7880Wja3o2vx62;
import oOOO0O0O.oO0Oo00.cWbN6pumKk;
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
    final C7867SJowARcXwM zipper;

    public FlowableZip$ZipCoordinator(eyd3OXAZgV eyd3oxazgv, C7867SJowARcXwM sJowARcXwM, int i, int i2, boolean z) {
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
                                    try {
                                        boolean z2 = flowableZip$ZipSubscriber.done;
                                        cWbN6pumKk cwbn6pumkk = flowableZip$ZipSubscriber.queue;
                                        Object poll = cwbn6pumkk != null ? cwbn6pumkk.poll() : null;
                                        boolean z3 = poll == null;
                                        if (!z2 || !z3) {
                                            if (!z3) {
                                                objArr[i3] = poll;
                                            }
                                            z = true;
                                        } else {
                                            cancelAll();
                                            if (((Throwable) this.errors.get()) != null) {
                                                eyd3oxazgv.onError(this.errors.terminate());
                                                return;
                                            } else {
                                                eyd3oxazgv.onComplete();
                                                return;
                                            }
                                        }
                                    } catch (Throwable th) {
                                        oOOO0O0O.o0000O0.DxDJysLV5r.OooOoo0(th);
                                        this.errors.addThrowable(th);
                                        if (!this.delayErrors) {
                                            cancelAll();
                                            eyd3oxazgv.onError(this.errors.terminate());
                                            return;
                                        }
                                    }
                                }
                            }
                            if (z) {
                                break;
                            }
                            try {
                                Object apply = this.zipper.apply(objArr.clone());
                                C7880Wja3o2vx62.Wja3o2vx62(apply, "The zipper returned a null value");
                                eyd3oxazgv.onNext(apply);
                                j2++;
                                Arrays.fill(objArr, (Object) null);
                            } catch (Throwable th2) {
                                oOOO0O0O.o0000O0.DxDJysLV5r.OooOoo0(th2);
                                cancelAll();
                                this.errors.addThrowable(th2);
                                eyd3oxazgv.onError(this.errors.terminate());
                                return;
                            }
                        } else {
                            cancelAll();
                            eyd3oxazgv.onError(this.errors.terminate());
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
                                    try {
                                        boolean z4 = flowableZip$ZipSubscriber2.done;
                                        cWbN6pumKk cwbn6pumkk2 = flowableZip$ZipSubscriber2.queue;
                                        Object poll2 = cwbn6pumkk2 != null ? cwbn6pumkk2.poll() : null;
                                        boolean z5 = poll2 == null;
                                        if (z4 && z5) {
                                            cancelAll();
                                            if (((Throwable) this.errors.get()) != null) {
                                                eyd3oxazgv.onError(this.errors.terminate());
                                                return;
                                            } else {
                                                eyd3oxazgv.onComplete();
                                                return;
                                            }
                                        } else if (!z5) {
                                            objArr[i4] = poll2;
                                        }
                                    } catch (Throwable th3) {
                                        oOOO0O0O.o0000O0.DxDJysLV5r.OooOoo0(th3);
                                        this.errors.addThrowable(th3);
                                        if (!this.delayErrors) {
                                            cancelAll();
                                            eyd3oxazgv.onError(this.errors.terminate());
                                            return;
                                        }
                                    }
                                }
                            }
                        } else {
                            cancelAll();
                            eyd3oxazgv.onError(this.errors.terminate());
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
        if (this.errors.addThrowable(th)) {
            flowableZip$ZipSubscriber.done = true;
            drain();
            return;
        }
        oOOO0O0O.o0000O0.DxDJysLV5r.OooOOo(th);
    }

    public void request(long j) {
        if (SubscriptionHelper.validate(j)) {
            C4651Wja3o2vx62.SJowARcXwM(this.requested, j);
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
