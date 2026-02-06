package io.reactivex.internal.operators.flowable;

import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.subscriptions.BasicIntQueueSubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicLong;
import oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62;
import oOOO0O0O.oO0OOO0.C7800SJowARcXwM;
import oOOO0O0O.oO0OOo0.C7864HISPj7KHQ7;
import oOOO0O0O.oO0Oo00.C7897R7N8DF4OVS;
import oOOO0O0O.oO0OoOO.C7960HISPj7KHQ7;
import oOOO0O0O.oOOOOOoo.DxDJysLV5r;
import oOOO0O0O.oOOOOOoo.eyd3OXAZgV;

final class FlowableOnBackpressureBuffer$BackpressureBufferSubscriber<T> extends BasicIntQueueSubscription<T> implements C7800SJowARcXwM {
    private static final long serialVersionUID = -2514538129242366402L;
    volatile boolean cancelled;
    final boolean delayError;
    volatile boolean done;
    final eyd3OXAZgV downstream;
    Throwable error;
    final C7864HISPj7KHQ7 onOverflow;
    boolean outputFused;
    final C7897R7N8DF4OVS queue;
    final AtomicLong requested = new AtomicLong();
    DxDJysLV5r upstream;

    public FlowableOnBackpressureBuffer$BackpressureBufferSubscriber(eyd3OXAZgV eyd3oxazgv, int i, boolean z, boolean z2, C7864HISPj7KHQ7 hISPj7KHQ7) {
        this.downstream = eyd3oxazgv;
        this.onOverflow = hISPj7KHQ7;
        this.delayError = z2;
        this.queue = z ? new C7960HISPj7KHQ7(i) : new SpscArrayQueue(i);
    }

    public void cancel() {
        if (!this.cancelled) {
            this.cancelled = true;
            this.upstream.cancel();
            if (!this.outputFused && getAndIncrement() == 0) {
                this.queue.clear();
            }
        }
    }

    public boolean checkTerminated(boolean z, boolean z2, eyd3OXAZgV eyd3oxazgv) {
        if (this.cancelled) {
            this.queue.clear();
            return true;
        } else if (!z) {
            return false;
        } else {
            if (!this.delayError) {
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
        this.queue.clear();
    }

    public void drain() {
        int i;
        if (getAndIncrement() == 0) {
            C7897R7N8DF4OVS r7n8df4ovs = this.queue;
            eyd3OXAZgV eyd3oxazgv = this.downstream;
            int i2 = 1;
            while (!checkTerminated(this.done, r7n8df4ovs.isEmpty(), eyd3oxazgv)) {
                long j = this.requested.get();
                long j2 = 0;
                while (true) {
                    i = (j2 > j ? 1 : (j2 == j ? 0 : -1));
                    if (i == 0) {
                        break;
                    }
                    boolean z = this.done;
                    Object poll = r7n8df4ovs.poll();
                    boolean z2 = poll == null;
                    if (!checkTerminated(z, z2, eyd3oxazgv)) {
                        if (z2) {
                            break;
                        }
                        eyd3oxazgv.onNext(poll);
                        j2++;
                    } else {
                        return;
                    }
                }
                if (i != 0 || !checkTerminated(this.done, r7n8df4ovs.isEmpty(), eyd3oxazgv)) {
                    if (!(j2 == 0 || j == Long.MAX_VALUE)) {
                        this.requested.addAndGet(-j2);
                    }
                    i2 = addAndGet(-i2);
                    if (i2 == 0) {
                        return;
                    }
                } else {
                    return;
                }
            }
        }
    }

    public boolean isEmpty() {
        return this.queue.isEmpty();
    }

    public void onComplete() {
        this.done = true;
        if (this.outputFused) {
            this.downstream.onComplete();
        } else {
            drain();
        }
    }

    public void onError(Throwable th) {
        this.error = th;
        this.done = true;
        if (this.outputFused) {
            this.downstream.onError(th);
        } else {
            drain();
        }
    }

    public void onNext(T t) {
        if (!this.queue.offer(t)) {
            this.upstream.cancel();
            MissingBackpressureException missingBackpressureException = new MissingBackpressureException("Buffer is full");
            try {
                this.onOverflow.run();
            } catch (Throwable th) {
                oOOO0O0O.o0000O0.DxDJysLV5r.OooOoo0(th);
                missingBackpressureException.initCause(th);
            }
            onError(missingBackpressureException);
        } else if (this.outputFused) {
            this.downstream.onNext((Object) null);
        } else {
            drain();
        }
    }

    public void onSubscribe(DxDJysLV5r dxDJysLV5r) {
        if (SubscriptionHelper.validate(this.upstream, dxDJysLV5r)) {
            this.upstream = dxDJysLV5r;
            this.downstream.onSubscribe(this);
            dxDJysLV5r.request(Long.MAX_VALUE);
        }
    }

    public T poll() throws Exception {
        return this.queue.poll();
    }

    public void request(long j) {
        if (!this.outputFused && SubscriptionHelper.validate(j)) {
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
