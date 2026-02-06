package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.subscriptions.BasicIntQueueSubscription;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62;
import oOOO0O0O.oO0OoOO.C7960HISPj7KHQ7;
import oOOO0O0O.oOOOOOoo.Wja3o2vx62;
import oOOO0O0O.oOOOOOoo.eyd3OXAZgV;

final class FlowableGroupBy$State<T, K> extends BasicIntQueueSubscription<T> implements Wja3o2vx62 {
    private static final long serialVersionUID = -3852313036005250360L;
    final AtomicReference<eyd3OXAZgV> actual = new AtomicReference<>();
    final AtomicBoolean cancelled = new AtomicBoolean();
    final boolean delayError;
    volatile boolean done;
    Throwable error;
    final K key;
    final AtomicBoolean once = new AtomicBoolean();
    boolean outputFused;
    final FlowableGroupBy$GroupBySubscriber<?, K, T> parent;
    int produced;
    final C7960HISPj7KHQ7 queue;
    final AtomicLong requested = new AtomicLong();

    public FlowableGroupBy$State(int i, FlowableGroupBy$GroupBySubscriber<?, K, T> flowableGroupBy$GroupBySubscriber, K k, boolean z) {
        this.queue = new C7960HISPj7KHQ7(i);
        this.parent = flowableGroupBy$GroupBySubscriber;
        this.key = k;
        this.delayError = z;
    }

    public void cancel() {
        if (this.cancelled.compareAndSet(false, true)) {
            this.parent.cancel(this.key);
            drain();
        }
    }

    public boolean checkTerminated(boolean z, boolean z2, eyd3OXAZgV eyd3oxazgv, boolean z3, long j) {
        if (this.cancelled.get()) {
            while (this.queue.poll() != null) {
                j++;
            }
            if (j != 0) {
                this.parent.upstream.request(j);
            }
            return true;
        } else if (!z) {
            return false;
        } else {
            if (!z3) {
                Throwable th = this.error;
                if (th != null) {
                    this.queue.clear();
                    eyd3oxazgv.onError(th);
                    return true;
                } else if (!z2) {
                    return false;
                } else {
                    eyd3oxazgv.onComplete();
                    return true;
                }
            } else if (!z2) {
                return false;
            } else {
                Throwable th2 = this.error;
                if (th2 != null) {
                    eyd3oxazgv.onError(th2);
                } else {
                    eyd3oxazgv.onComplete();
                }
                return true;
            }
        }
    }

    public void clear() {
        C7960HISPj7KHQ7 hISPj7KHQ7 = this.queue;
        while (hISPj7KHQ7.poll() != null) {
            this.produced++;
        }
        tryReplenish();
    }

    public void drain() {
        if (getAndIncrement() == 0) {
            if (this.outputFused) {
                drainFused();
            } else {
                drainNormal();
            }
        }
    }

    public void drainFused() {
        Throwable th;
        C7960HISPj7KHQ7 hISPj7KHQ7 = this.queue;
        eyd3OXAZgV eyd3oxazgv = this.actual.get();
        int i = 1;
        while (true) {
            if (eyd3oxazgv != null) {
                if (!this.cancelled.get()) {
                    boolean z = this.done;
                    if (!z || this.delayError || (th = this.error) == null) {
                        eyd3oxazgv.onNext((Object) null);
                        if (z) {
                            Throwable th2 = this.error;
                            if (th2 != null) {
                                eyd3oxazgv.onError(th2);
                                return;
                            } else {
                                eyd3oxazgv.onComplete();
                                return;
                            }
                        }
                    } else {
                        hISPj7KHQ7.clear();
                        eyd3oxazgv.onError(th);
                        return;
                    }
                } else {
                    return;
                }
            }
            i = addAndGet(-i);
            if (i != 0) {
                if (eyd3oxazgv == null) {
                    eyd3oxazgv = this.actual.get();
                }
            } else {
                return;
            }
        }
    }

    public void drainNormal() {
        int i;
        C7960HISPj7KHQ7 hISPj7KHQ7 = this.queue;
        boolean z = this.delayError;
        eyd3OXAZgV eyd3oxazgv = this.actual.get();
        int i2 = 1;
        while (true) {
            if (eyd3oxazgv != null) {
                long j = this.requested.get();
                long j2 = 0;
                while (true) {
                    i = (j2 > j ? 1 : (j2 == j ? 0 : -1));
                    if (i == 0) {
                        break;
                    }
                    boolean z2 = this.done;
                    Object poll = hISPj7KHQ7.poll();
                    boolean z3 = poll == null;
                    Object obj = poll;
                    long j3 = j2;
                    if (!checkTerminated(z2, z3, eyd3oxazgv, z, j2)) {
                        if (z3) {
                            j2 = j3;
                            break;
                        } else {
                            eyd3oxazgv.onNext(obj);
                            j2 = j3 + 1;
                        }
                    } else {
                        return;
                    }
                }
                if (i == 0) {
                    long j4 = j2;
                    if (!checkTerminated(this.done, hISPj7KHQ7.isEmpty(), eyd3oxazgv, z, j2)) {
                        j2 = j4;
                    } else {
                        return;
                    }
                }
                if (j2 != 0) {
                    if (j != Long.MAX_VALUE) {
                        this.requested.addAndGet(-j2);
                    }
                    this.parent.upstream.request(j2);
                }
            }
            i2 = addAndGet(-i2);
            if (i2 != 0) {
                if (eyd3oxazgv == null) {
                    eyd3oxazgv = this.actual.get();
                }
            } else {
                return;
            }
        }
    }

    public boolean isEmpty() {
        if (!this.queue.isEmpty()) {
            return false;
        }
        tryReplenish();
        return true;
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
        this.queue.offer(t);
        drain();
    }

    public T poll() {
        T poll = this.queue.poll();
        if (poll != null) {
            this.produced++;
            return poll;
        }
        tryReplenish();
        return null;
    }

    public void request(long j) {
        if (SubscriptionHelper.validate(j)) {
            C4651Wja3o2vx62.SJowARcXwM(this.requested, j);
            drain();
        }
    }

    public int requestFusion(int i) {
        if ((i & 2) == 0) {
            return 0;
        }
        this.outputFused = true;
        return 2;
    }

    public void subscribe(eyd3OXAZgV eyd3oxazgv) {
        if (this.once.compareAndSet(false, true)) {
            eyd3oxazgv.onSubscribe(this);
            this.actual.lazySet(eyd3oxazgv);
            drain();
            return;
        }
        EmptySubscription.error(new IllegalStateException("Only one Subscriber allowed!"), eyd3oxazgv);
    }

    public void tryReplenish() {
        int i = this.produced;
        if (i != 0) {
            this.produced = 0;
            this.parent.upstream.request((long) i);
        }
    }
}
