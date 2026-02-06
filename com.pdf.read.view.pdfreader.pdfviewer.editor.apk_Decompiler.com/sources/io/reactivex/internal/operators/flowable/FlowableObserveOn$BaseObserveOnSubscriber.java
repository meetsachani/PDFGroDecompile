package io.reactivex.internal.operators.flowable;

import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.subscriptions.BasicIntQueueSubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicLong;
import oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62;
import oOOO0O0O.oO0OOO0.C7794OooOOO0;
import oOOO0O0O.oO0OOO0.C7800SJowARcXwM;
import oOOO0O0O.oO0Oo00.cWbN6pumKk;
import oOOO0O0O.oOOOOOoo.DxDJysLV5r;
import oOOO0O0O.oOOOOOoo.eyd3OXAZgV;

abstract class FlowableObserveOn$BaseObserveOnSubscriber<T> extends BasicIntQueueSubscription<T> implements C7800SJowARcXwM, Runnable {
    private static final long serialVersionUID = -8241002408341274697L;
    volatile boolean cancelled;
    final boolean delayError;
    volatile boolean done;
    Throwable error;
    final int limit;
    boolean outputFused;
    final int prefetch;
    long produced;
    cWbN6pumKk queue;
    final AtomicLong requested = new AtomicLong();
    int sourceMode;
    DxDJysLV5r upstream;
    final C7794OooOOO0 worker;

    public FlowableObserveOn$BaseObserveOnSubscriber(C7794OooOOO0 oooOOO0, boolean z, int i) {
        this.worker = oooOOO0;
        this.delayError = z;
        this.prefetch = i;
        this.limit = i - (i >> 2);
    }

    public final void cancel() {
        if (!this.cancelled) {
            this.cancelled = true;
            this.upstream.cancel();
            this.worker.dispose();
            if (!this.outputFused && getAndIncrement() == 0) {
                this.queue.clear();
            }
        }
    }

    public final boolean checkTerminated(boolean z, boolean z2, eyd3OXAZgV eyd3oxazgv) {
        if (this.cancelled) {
            clear();
            return true;
        } else if (!z) {
            return false;
        } else {
            if (!this.delayError) {
                Throwable th = this.error;
                if (th != null) {
                    this.cancelled = true;
                    clear();
                    eyd3oxazgv.onError(th);
                    this.worker.dispose();
                    return true;
                } else if (!z2) {
                    return false;
                } else {
                    this.cancelled = true;
                    eyd3oxazgv.onComplete();
                    this.worker.dispose();
                    return true;
                }
            } else if (!z2) {
                return false;
            } else {
                this.cancelled = true;
                Throwable th2 = this.error;
                if (th2 != null) {
                    eyd3oxazgv.onError(th2);
                } else {
                    eyd3oxazgv.onComplete();
                }
                this.worker.dispose();
                return true;
            }
        }
    }

    public final void clear() {
        this.queue.clear();
    }

    public final boolean isEmpty() {
        return this.queue.isEmpty();
    }

    public final void onComplete() {
        if (!this.done) {
            this.done = true;
            trySchedule();
        }
    }

    public final void onError(Throwable th) {
        if (this.done) {
            oOOO0O0O.o0000O0.DxDJysLV5r.OooOOo(th);
            return;
        }
        this.error = th;
        this.done = true;
        trySchedule();
    }

    public final void onNext(T t) {
        if (!this.done) {
            if (this.sourceMode == 2) {
                trySchedule();
                return;
            }
            if (!this.queue.offer(t)) {
                this.upstream.cancel();
                this.error = new MissingBackpressureException("Queue is full?!");
                this.done = true;
            }
            trySchedule();
        }
    }

    public abstract /* synthetic */ void onSubscribe(DxDJysLV5r dxDJysLV5r);

    public abstract /* synthetic */ Object poll() throws Exception;

    public final void request(long j) {
        if (SubscriptionHelper.validate(j)) {
            C4651Wja3o2vx62.SJowARcXwM(this.requested, j);
            trySchedule();
        }
    }

    public final int requestFusion(int i) {
        if ((i & 2) == 0) {
            return 0;
        }
        this.outputFused = true;
        return 2;
    }

    public final void run() {
        if (this.outputFused) {
            runBackfused();
        } else if (this.sourceMode == 1) {
            runSync();
        } else {
            runAsync();
        }
    }

    public abstract void runAsync();

    public abstract void runBackfused();

    public abstract void runSync();

    public final void trySchedule() {
        if (getAndIncrement() == 0) {
            this.worker.HISPj7KHQ7(this);
        }
    }
}
