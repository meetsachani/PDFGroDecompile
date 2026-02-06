package io.reactivex.rxjava3.internal.operators.parallel;

import io.reactivex.rxjava3.exceptions.MissingBackpressureException;
import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import io.reactivex.rxjava3.operators.SpscArrayQueue;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLongArray;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.oO0o000O.R7N8DF4OVS;
import oOOO0O0O.oO0o0o0.C8136DxDJysLV5r;
import oOOO0O0O.oO0o0o0.C8138R7N8DF4OVS;
import oOOO0O0O.oOOOOOoo.DxDJysLV5r;
import oOOO0O0O.oOOOOOoo.eyd3OXAZgV;

final class ParallelFromPublisher$ParallelDispatcher<T> extends AtomicInteger implements R7N8DF4OVS {
    private static final long serialVersionUID = -4470634016609963609L;
    volatile boolean cancelled;
    volatile boolean done;
    final long[] emissions;
    Throwable error;
    int index;
    final int limit;
    final int prefetch;
    int produced;
    C8138R7N8DF4OVS queue;
    final AtomicLongArray requests;
    int sourceMode;
    final AtomicInteger subscriberCount = new AtomicInteger();
    final eyd3OXAZgV[] subscribers;
    DxDJysLV5r upstream;

    public ParallelFromPublisher$ParallelDispatcher(eyd3OXAZgV[] eyd3oxazgvArr, int i) {
        this.subscribers = eyd3oxazgvArr;
        this.prefetch = i;
        this.limit = i - (i >> 2);
        int length = eyd3oxazgvArr.length;
        int i2 = length + length;
        AtomicLongArray atomicLongArray = new AtomicLongArray(i2 + 1);
        this.requests = atomicLongArray;
        atomicLongArray.lazySet(i2, (long) length);
        this.emissions = new long[length];
    }

    public void cancel(int i) {
        if (this.requests.decrementAndGet(i) == 0) {
            this.cancelled = true;
            this.upstream.cancel();
            if (getAndIncrement() == 0) {
                this.queue.clear();
            }
        }
    }

    public void drain() {
        if (getAndIncrement() == 0) {
            if (this.sourceMode == 1) {
                drainSync();
            } else {
                drainAsync();
            }
        }
    }

    public void drainAsync() {
        Throwable th;
        C8138R7N8DF4OVS r7n8df4ovs = this.queue;
        eyd3OXAZgV[] eyd3oxazgvArr = this.subscribers;
        AtomicLongArray atomicLongArray = this.requests;
        long[] jArr = this.emissions;
        int length = jArr.length;
        int i = this.index;
        int i2 = this.produced;
        int i3 = 1;
        while (true) {
            int i4 = 0;
            int i5 = 0;
            while (!this.cancelled) {
                boolean z = this.done;
                if (!z || (th = this.error) == null) {
                    boolean isEmpty = r7n8df4ovs.isEmpty();
                    if (!z || !isEmpty) {
                        if (!isEmpty) {
                            long j = atomicLongArray.get(i);
                            long j2 = jArr[i];
                            if (j == j2 || atomicLongArray.get(length + i) != 0) {
                                i5++;
                            } else {
                                try {
                                    Object poll = r7n8df4ovs.poll();
                                    if (poll != null) {
                                        eyd3oxazgvArr[i].onNext(poll);
                                        jArr[i] = j2 + 1;
                                        i2++;
                                        if (i2 == this.limit) {
                                            this.upstream.request((long) i2);
                                            i2 = 0;
                                        }
                                        i5 = 0;
                                    }
                                } catch (Throwable th2) {
                                    Throwable th3 = th2;
                                    C3607eyd3OXAZgV.Oooo0OO(th3);
                                    this.upstream.cancel();
                                    int length2 = eyd3oxazgvArr.length;
                                    while (i4 < length2) {
                                        eyd3oxazgvArr[i4].onError(th3);
                                        i4++;
                                    }
                                    return;
                                }
                            }
                            i++;
                            if (i == length) {
                                i = 0;
                                continue;
                            }
                            if (i5 == length) {
                            }
                        }
                        int i6 = get();
                        if (i6 == i3) {
                            this.index = i;
                            this.produced = i2;
                            i3 = addAndGet(-i3);
                            if (i3 == 0) {
                                return;
                            }
                        } else {
                            i3 = i6;
                        }
                    } else {
                        int length3 = eyd3oxazgvArr.length;
                        while (i4 < length3) {
                            eyd3oxazgvArr[i4].onComplete();
                            i4++;
                        }
                        return;
                    }
                } else {
                    r7n8df4ovs.clear();
                    int length4 = eyd3oxazgvArr.length;
                    while (i4 < length4) {
                        eyd3oxazgvArr[i4].onError(th);
                        i4++;
                    }
                    return;
                }
            }
            r7n8df4ovs.clear();
            return;
        }
    }

    public void drainSync() {
        C8138R7N8DF4OVS r7n8df4ovs = this.queue;
        eyd3OXAZgV[] eyd3oxazgvArr = this.subscribers;
        AtomicLongArray atomicLongArray = this.requests;
        long[] jArr = this.emissions;
        int length = jArr.length;
        int i = this.index;
        int i2 = 1;
        while (true) {
            int i3 = 0;
            int i4 = 0;
            while (!this.cancelled) {
                if (r7n8df4ovs.isEmpty()) {
                    int length2 = eyd3oxazgvArr.length;
                    while (i3 < length2) {
                        eyd3oxazgvArr[i3].onComplete();
                        i3++;
                    }
                    return;
                }
                long j = atomicLongArray.get(i);
                long j2 = jArr[i];
                if (j == j2 || atomicLongArray.get(length + i) != 0) {
                    i4++;
                } else {
                    try {
                        Object poll = r7n8df4ovs.poll();
                        if (poll == null) {
                            int length3 = eyd3oxazgvArr.length;
                            while (i3 < length3) {
                                eyd3oxazgvArr[i3].onComplete();
                                i3++;
                            }
                            return;
                        }
                        eyd3oxazgvArr[i].onNext(poll);
                        jArr[i] = j2 + 1;
                        i4 = 0;
                    } catch (Throwable th) {
                        Throwable th2 = th;
                        C3607eyd3OXAZgV.Oooo0OO(th2);
                        this.upstream.cancel();
                        int length4 = eyd3oxazgvArr.length;
                        while (i3 < length4) {
                            eyd3oxazgvArr[i3].onError(th2);
                            i3++;
                        }
                        return;
                    }
                }
                i++;
                if (i == length) {
                    i = 0;
                    continue;
                }
                if (i4 == length) {
                    int i5 = get();
                    if (i5 == i2) {
                        this.index = i;
                        i2 = addAndGet(-i2);
                        if (i2 == 0) {
                            return;
                        }
                    } else {
                        i2 = i5;
                    }
                }
            }
            r7n8df4ovs.clear();
            return;
        }
    }

    public void onComplete() {
        this.done = true;
        drain();
    }

    public void onError(Throwable th) {
        this.error = th;
        this.done = true;
        drain();
    }

    public void onNext(T t) {
        if (this.sourceMode != 0 || this.queue.offer(t)) {
            drain();
            return;
        }
        this.upstream.cancel();
        onError(new MissingBackpressureException("Queue is full?"));
    }

    public void onSubscribe(DxDJysLV5r dxDJysLV5r) {
        if (SubscriptionHelper.validate(this.upstream, dxDJysLV5r)) {
            this.upstream = dxDJysLV5r;
            if (dxDJysLV5r instanceof C8136DxDJysLV5r) {
                C8136DxDJysLV5r dxDJysLV5r2 = (C8136DxDJysLV5r) dxDJysLV5r;
                int requestFusion = dxDJysLV5r2.requestFusion(7);
                if (requestFusion == 1) {
                    this.sourceMode = requestFusion;
                    this.queue = dxDJysLV5r2;
                    this.done = true;
                    setupSubscribers();
                    drain();
                    return;
                } else if (requestFusion == 2) {
                    this.sourceMode = requestFusion;
                    this.queue = dxDJysLV5r2;
                    setupSubscribers();
                    dxDJysLV5r.request((long) this.prefetch);
                    return;
                }
            }
            this.queue = new SpscArrayQueue(this.prefetch);
            setupSubscribers();
            dxDJysLV5r.request((long) this.prefetch);
        }
    }

    public void setupSubscribers() {
        eyd3OXAZgV[] eyd3oxazgvArr = this.subscribers;
        int length = eyd3oxazgvArr.length;
        int i = 0;
        while (i < length) {
            int i2 = i + 1;
            this.subscriberCount.lazySet(i2);
            eyd3oxazgvArr[i].onSubscribe(new HISPj7KHQ7(this, i, length));
            i = i2;
        }
    }
}
