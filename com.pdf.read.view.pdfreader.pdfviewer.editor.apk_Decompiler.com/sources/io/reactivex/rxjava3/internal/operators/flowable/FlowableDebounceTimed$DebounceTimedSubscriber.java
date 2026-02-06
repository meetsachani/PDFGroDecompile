package io.reactivex.rxjava3.internal.operators.flowable;

import io.reactivex.rxjava3.exceptions.MissingBackpressureException;
import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import oOOO0O0O.o0O000oo.C3595DxDJysLV5r;
import oOOO0O0O.oO0o000O.C8082OooO0o0;
import oOOO0O0O.oO0o000O.R7N8DF4OVS;
import oOOO0O0O.oO0oOO0O.C8252OooO0OO;
import oOOO0O0O.oOOOOOoo.DxDJysLV5r;
import oOOO0O0O.oOOOOOoo.eyd3OXAZgV;
import oOOO0O0O.ooOOoOoo.C9997Wja3o2vx62;

final class FlowableDebounceTimed$DebounceTimedSubscriber<T> extends AtomicLong implements R7N8DF4OVS, DxDJysLV5r {
    private static final long serialVersionUID = -9102637559663639004L;
    boolean done;
    final eyd3OXAZgV downstream;
    volatile long index;
    final long timeout;
    C9997Wja3o2vx62 timer;
    final TimeUnit unit;
    DxDJysLV5r upstream;
    final C8082OooO0o0 worker;

    public FlowableDebounceTimed$DebounceTimedSubscriber(eyd3OXAZgV eyd3oxazgv, long j, TimeUnit timeUnit, C8082OooO0o0 oooO0o0) {
        this.downstream = eyd3oxazgv;
        this.timeout = j;
        this.unit = timeUnit;
    }

    public void cancel() {
        this.upstream.cancel();
        throw null;
    }

    public void emit(long j, T t, FlowableDebounceTimed$DebounceEmitter<T> flowableDebounceTimed$DebounceEmitter) {
        if (j != this.index) {
            return;
        }
        if (get() != 0) {
            this.downstream.onNext(t);
            C3595DxDJysLV5r.Oooo0o(this, 1);
            flowableDebounceTimed$DebounceEmitter.dispose();
            return;
        }
        cancel();
        this.downstream.onError(new MissingBackpressureException("Could not deliver value due to lack of requests"));
    }

    public void onComplete() {
        if (!this.done) {
            this.done = true;
            C9997Wja3o2vx62 wja3o2vx62 = this.timer;
            if (wja3o2vx62 != null) {
                wja3o2vx62.dispose();
            }
            FlowableDebounceTimed$DebounceEmitter flowableDebounceTimed$DebounceEmitter = (FlowableDebounceTimed$DebounceEmitter) wja3o2vx62;
            if (flowableDebounceTimed$DebounceEmitter != null) {
                flowableDebounceTimed$DebounceEmitter.emit();
            }
            this.downstream.onComplete();
            throw null;
        }
    }

    public void onError(Throwable th) {
        if (this.done) {
            C8252OooO0OO.OooOo00(th);
            return;
        }
        this.done = true;
        C9997Wja3o2vx62 wja3o2vx62 = this.timer;
        if (wja3o2vx62 != null) {
            wja3o2vx62.dispose();
        }
        this.downstream.onError(th);
        throw null;
    }

    public void onNext(T t) {
        if (!this.done) {
            long j = this.index + 1;
            this.index = j;
            C9997Wja3o2vx62 wja3o2vx62 = this.timer;
            if (wja3o2vx62 != null) {
                wja3o2vx62.dispose();
            }
            this.timer = new FlowableDebounceTimed$DebounceEmitter(t, j, this);
            throw null;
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
            C3595DxDJysLV5r.OooO0OO(this, j);
        }
    }
}
