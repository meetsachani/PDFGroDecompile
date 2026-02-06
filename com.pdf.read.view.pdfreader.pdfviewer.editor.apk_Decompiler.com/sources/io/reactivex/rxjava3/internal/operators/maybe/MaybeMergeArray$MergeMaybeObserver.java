package io.reactivex.rxjava3.internal.operators.maybe;

import io.reactivex.rxjava3.internal.subscriptions.BasicIntQueueSubscription;
import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import io.reactivex.rxjava3.internal.util.AtomicThrowable;
import io.reactivex.rxjava3.internal.util.NotificationLite;
import java.util.concurrent.atomic.AtomicLong;
import oOOO0O0O.o0O000oo.C3595DxDJysLV5r;
import oOOO0O0O.oO0o000O.cWbN6pumKk;
import oOOO0O0O.oO0o0OO.C8100Wja3o2vx62;
import oOOO0O0O.oOOOOOoo.eyd3OXAZgV;
import oOOO0O0O.ooOOoOoo.C9996HISPj7KHQ7;
import oOOO0O0O.ooOOoOoo.C9997Wja3o2vx62;

final class MaybeMergeArray$MergeMaybeObserver<T> extends BasicIntQueueSubscription<T> implements cWbN6pumKk {
    private static final long serialVersionUID = -660395290758764731L;
    volatile boolean cancelled;
    long consumed;
    final eyd3OXAZgV downstream;
    final AtomicThrowable errors = new AtomicThrowable();
    boolean outputFused;
    final C8100Wja3o2vx62 queue;
    final AtomicLong requested = new AtomicLong();
    final C9996HISPj7KHQ7 set = new Object();
    final int sourceCount;

    /* JADX WARNING: type inference failed for: r1v1, types: [java.lang.Object, oOOO0O0O.ooOOoOoo.HISPj7KHQ7] */
    public MaybeMergeArray$MergeMaybeObserver(eyd3OXAZgV eyd3oxazgv, int i, C8100Wja3o2vx62 wja3o2vx62) {
        this.downstream = eyd3oxazgv;
        this.sourceCount = i;
        this.queue = wja3o2vx62;
    }

    public void cancel() {
        if (!this.cancelled) {
            this.cancelled = true;
            this.set.dispose();
            if (getAndIncrement() == 0) {
                this.queue.clear();
            }
        }
    }

    public void clear() {
        this.queue.clear();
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
        eyd3OXAZgV eyd3oxazgv = this.downstream;
        C8100Wja3o2vx62 wja3o2vx62 = this.queue;
        int i = 1;
        while (!this.cancelled) {
            Throwable th = (Throwable) this.errors.get();
            if (th != null) {
                wja3o2vx62.clear();
                eyd3oxazgv.onError(th);
                return;
            }
            boolean z = wja3o2vx62.producerIndex() == this.sourceCount;
            if (!wja3o2vx62.isEmpty()) {
                eyd3oxazgv.onNext((Object) null);
            }
            if (z) {
                eyd3oxazgv.onComplete();
                return;
            }
            i = addAndGet(-i);
            if (i == 0) {
                return;
            }
        }
        wja3o2vx62.clear();
    }

    public void drainNormal() {
        int i;
        eyd3OXAZgV eyd3oxazgv = this.downstream;
        C8100Wja3o2vx62 wja3o2vx62 = this.queue;
        long j = this.consumed;
        int i2 = 1;
        do {
            long j2 = this.requested.get();
            while (true) {
                i = (j > j2 ? 1 : (j == j2 ? 0 : -1));
                if (i == 0) {
                    break;
                } else if (this.cancelled) {
                    wja3o2vx62.clear();
                    return;
                } else if (((Throwable) this.errors.get()) != null) {
                    wja3o2vx62.clear();
                    this.errors.tryTerminateConsumer(this.downstream);
                    return;
                } else if (wja3o2vx62.consumerIndex() == this.sourceCount) {
                    eyd3oxazgv.onComplete();
                    return;
                } else {
                    Object poll = wja3o2vx62.poll();
                    if (poll == null) {
                        break;
                    } else if (poll != NotificationLite.COMPLETE) {
                        eyd3oxazgv.onNext(poll);
                        j++;
                    }
                }
            }
            if (i == 0) {
                if (((Throwable) this.errors.get()) != null) {
                    wja3o2vx62.clear();
                    this.errors.tryTerminateConsumer(this.downstream);
                    return;
                }
                while (wja3o2vx62.peek() == NotificationLite.COMPLETE) {
                    wja3o2vx62.drop();
                }
                if (wja3o2vx62.consumerIndex() == this.sourceCount) {
                    eyd3oxazgv.onComplete();
                    return;
                }
            }
            this.consumed = j;
            i2 = addAndGet(-i2);
        } while (i2 != 0);
    }

    public boolean isCancelled() {
        return this.cancelled;
    }

    public boolean isEmpty() {
        return this.queue.isEmpty();
    }

    public void onComplete() {
        this.queue.offer(NotificationLite.COMPLETE);
        drain();
    }

    public void onError(Throwable th) {
        if (this.errors.tryAddThrowableOrReport(th)) {
            this.set.dispose();
            this.queue.offer(NotificationLite.COMPLETE);
            drain();
        }
    }

    public void onSubscribe(C9997Wja3o2vx62 wja3o2vx62) {
        this.set.HISPj7KHQ7(wja3o2vx62);
    }

    public void onSuccess(T t) {
        this.queue.offer(t);
        drain();
    }

    public T poll() {
        T poll;
        do {
            poll = this.queue.poll();
        } while (poll == NotificationLite.COMPLETE);
        return poll;
    }

    public void request(long j) {
        if (SubscriptionHelper.validate(j)) {
            C3595DxDJysLV5r.OooO0OO(this.requested, j);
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
}
