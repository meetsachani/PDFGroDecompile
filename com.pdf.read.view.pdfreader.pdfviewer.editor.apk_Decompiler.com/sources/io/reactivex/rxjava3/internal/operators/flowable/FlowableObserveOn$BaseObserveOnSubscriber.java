package io.reactivex.rxjava3.internal.operators.flowable;

import io.reactivex.rxjava3.exceptions.MissingBackpressureException;
import io.reactivex.rxjava3.internal.subscriptions.BasicIntQueueSubscription;
import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicLong;
import oOOO0O0O.o0O000oo.C3595DxDJysLV5r;
import oOOO0O0O.oO0o000O.C8082OooO0o0;
import oOOO0O0O.oO0o000O.R7N8DF4OVS;
import oOOO0O0O.oO0o0o0.C8138R7N8DF4OVS;
import oOOO0O0O.oO0oOO0O.C8252OooO0OO;
import oOOO0O0O.oOOOOOoo.DxDJysLV5r;
import oOOO0O0O.oOOOOOoo.eyd3OXAZgV;

abstract class FlowableObserveOn$BaseObserveOnSubscriber<T> extends BasicIntQueueSubscription<T> implements R7N8DF4OVS, Runnable {
    private static final long serialVersionUID = -8241002408341274697L;
    volatile boolean cancelled;
    final boolean delayError;
    volatile boolean done;
    Throwable error;
    final int limit;
    boolean outputFused;
    final int prefetch;
    long produced;
    C8138R7N8DF4OVS queue;
    final AtomicLong requested = new AtomicLong();
    int sourceMode;
    DxDJysLV5r upstream;
    final C8082OooO0o0 worker;

    public FlowableObserveOn$BaseObserveOnSubscriber(C8082OooO0o0 oooO0o0, boolean z, int i) {
        this.delayError = z;
        this.prefetch = i;
        this.limit = i - (i >> 2);
    }

    public final void cancel() {
        if (!this.cancelled) {
            this.cancelled = true;
            this.upstream.cancel();
            throw null;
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
                    throw null;
                } else if (!z2) {
                    return false;
                } else {
                    this.cancelled = true;
                    eyd3oxazgv.onComplete();
                    throw null;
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
                throw null;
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
            C8252OooO0OO.OooOo00(th);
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

    public abstract /* synthetic */ Object poll() throws Throwable;

    public final void request(long j) {
        if (SubscriptionHelper.validate(j)) {
            C3595DxDJysLV5r.OooO0OO(this.requested, j);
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
            throw null;
        }
    }
}
