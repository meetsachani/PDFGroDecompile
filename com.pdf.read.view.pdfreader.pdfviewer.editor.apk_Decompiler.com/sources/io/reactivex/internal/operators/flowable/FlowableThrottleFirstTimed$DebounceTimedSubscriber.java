package io.reactivex.internal.operators.flowable;

import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.disposables.SequentialDisposable;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62;
import oOOO0O0O.oO0OOO0.C7794OooOOO0;
import oOOO0O0O.oO0OOO0.C7800SJowARcXwM;
import oOOO0O0O.oO0OOOO0.Wja3o2vx62;
import oOOO0O0O.oOOOOOoo.DxDJysLV5r;
import oOOO0O0O.oOOOOOoo.eyd3OXAZgV;

final class FlowableThrottleFirstTimed$DebounceTimedSubscriber<T> extends AtomicLong implements C7800SJowARcXwM, DxDJysLV5r, Runnable {
    private static final long serialVersionUID = -9102637559663639004L;
    boolean done;
    final eyd3OXAZgV downstream;
    volatile boolean gate;
    final long timeout;
    final SequentialDisposable timer = new SequentialDisposable();
    final TimeUnit unit;
    DxDJysLV5r upstream;
    final C7794OooOOO0 worker;

    public FlowableThrottleFirstTimed$DebounceTimedSubscriber(eyd3OXAZgV eyd3oxazgv, long j, TimeUnit timeUnit, C7794OooOOO0 oooOOO0) {
        this.downstream = eyd3oxazgv;
        this.timeout = j;
        this.unit = timeUnit;
        this.worker = oooOOO0;
    }

    public void cancel() {
        this.upstream.cancel();
        this.worker.dispose();
    }

    public void onComplete() {
        if (!this.done) {
            this.done = true;
            this.downstream.onComplete();
            this.worker.dispose();
        }
    }

    public void onError(Throwable th) {
        if (this.done) {
            oOOO0O0O.o0000O0.DxDJysLV5r.OooOOo(th);
            return;
        }
        this.done = true;
        this.downstream.onError(th);
        this.worker.dispose();
    }

    public void onNext(T t) {
        if (!this.done && !this.gate) {
            this.gate = true;
            if (get() != 0) {
                this.downstream.onNext(t);
                C4651Wja3o2vx62.OoooO(this, 1);
                Wja3o2vx62 wja3o2vx62 = (Wja3o2vx62) this.timer.get();
                if (wja3o2vx62 != null) {
                    wja3o2vx62.dispose();
                }
                this.timer.replace(this.worker.Wja3o2vx62(this, this.timeout, this.unit));
                return;
            }
            this.done = true;
            cancel();
            this.downstream.onError(new MissingBackpressureException("Could not deliver value due to lack of requests"));
        }
    }

    public void onSubscribe(DxDJysLV5r dxDJysLV5r) {
        if (SubscriptionHelper.validate(this.upstream, dxDJysLV5r)) {
            this.upstream = dxDJysLV5r;
            this.downstream.onSubscribe(this);
            dxDJysLV5r.request(Long.MAX_VALUE);
        }
    }

    public void request(long j) {
        if (SubscriptionHelper.validate(j)) {
            C4651Wja3o2vx62.SJowARcXwM(this, j);
        }
    }

    public void run() {
        this.gate = false;
    }
}
