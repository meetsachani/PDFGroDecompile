package io.reactivex.internal.operators.maybe;

import io.reactivex.internal.subscriptions.BasicIntQueueSubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.NotificationLite;
import java.util.concurrent.atomic.AtomicLong;
import oOOO0O0O.o0000O0.DxDJysLV5r;
import oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62;
import oOOO0O0O.oO0OOO0.C7783OooO0O0;
import oOOO0O0O.oO0OOOO0.HISPj7KHQ7;
import oOOO0O0O.oO0OOOO0.Wja3o2vx62;
import oOOO0O0O.oO0Oo0o.C7918OooO0o0;
import oOOO0O0O.oOOOOOoo.eyd3OXAZgV;

final class MaybeMergeArray$MergeMaybeObserver<T> extends BasicIntQueueSubscription<T> implements C7783OooO0O0 {
    private static final long serialVersionUID = -660395290758764731L;
    volatile boolean cancelled;
    long consumed;
    final eyd3OXAZgV downstream;
    final AtomicThrowable error = new AtomicThrowable();
    boolean outputFused;
    final C7918OooO0o0 queue;
    final AtomicLong requested = new AtomicLong();
    final HISPj7KHQ7 set = new Object();
    final int sourceCount;

    /* JADX WARNING: type inference failed for: r1v1, types: [oOOO0O0O.oO0OOOO0.HISPj7KHQ7, java.lang.Object] */
    public MaybeMergeArray$MergeMaybeObserver(eyd3OXAZgV eyd3oxazgv, int i, C7918OooO0o0 oooO0o0) {
        this.downstream = eyd3oxazgv;
        this.sourceCount = i;
        this.queue = oooO0o0;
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
        C7918OooO0o0 oooO0o0 = this.queue;
        int i = 1;
        while (!this.cancelled) {
            Throwable th = (Throwable) this.error.get();
            if (th != null) {
                oooO0o0.clear();
                eyd3oxazgv.onError(th);
                return;
            }
            boolean z = oooO0o0.producerIndex() == this.sourceCount;
            if (!oooO0o0.isEmpty()) {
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
        oooO0o0.clear();
    }

    public void drainNormal() {
        int i;
        eyd3OXAZgV eyd3oxazgv = this.downstream;
        C7918OooO0o0 oooO0o0 = this.queue;
        long j = this.consumed;
        int i2 = 1;
        do {
            long j2 = this.requested.get();
            while (true) {
                i = (j > j2 ? 1 : (j == j2 ? 0 : -1));
                if (i == 0) {
                    break;
                } else if (this.cancelled) {
                    oooO0o0.clear();
                    return;
                } else if (((Throwable) this.error.get()) != null) {
                    oooO0o0.clear();
                    eyd3oxazgv.onError(this.error.terminate());
                    return;
                } else if (oooO0o0.consumerIndex() == this.sourceCount) {
                    eyd3oxazgv.onComplete();
                    return;
                } else {
                    Object poll = oooO0o0.poll();
                    if (poll == null) {
                        break;
                    } else if (poll != NotificationLite.COMPLETE) {
                        eyd3oxazgv.onNext(poll);
                        j++;
                    }
                }
            }
            if (i == 0) {
                if (((Throwable) this.error.get()) != null) {
                    oooO0o0.clear();
                    eyd3oxazgv.onError(this.error.terminate());
                    return;
                }
                while (oooO0o0.peek() == NotificationLite.COMPLETE) {
                    oooO0o0.drop();
                }
                if (oooO0o0.consumerIndex() == this.sourceCount) {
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
        if (this.error.addThrowable(th)) {
            this.set.dispose();
            this.queue.offer(NotificationLite.COMPLETE);
            drain();
            return;
        }
        DxDJysLV5r.OooOOo(th);
    }

    public void onSubscribe(Wja3o2vx62 wja3o2vx62) {
        this.set.Wja3o2vx62(wja3o2vx62);
    }

    public void onSuccess(T t) {
        this.queue.offer(t);
        drain();
    }

    public T poll() throws Exception {
        T poll;
        do {
            poll = this.queue.poll();
        } while (poll == NotificationLite.COMPLETE);
        return poll;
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
}
