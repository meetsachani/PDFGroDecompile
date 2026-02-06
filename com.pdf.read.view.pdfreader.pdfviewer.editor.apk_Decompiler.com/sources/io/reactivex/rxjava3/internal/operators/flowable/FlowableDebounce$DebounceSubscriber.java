package io.reactivex.rxjava3.internal.operators.flowable;

import io.reactivex.rxjava3.exceptions.MissingBackpressureException;
import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.o0O000oo.C3595DxDJysLV5r;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.oO0o000O.R7N8DF4OVS;
import oOOO0O0O.oO0o0O00.SJowARcXwM;
import oOOO0O0O.oOOOOOoo.DxDJysLV5r;
import oOOO0O0O.oOOOOOoo.Wja3o2vx62;
import oOOO0O0O.oOOOOOoo.eyd3OXAZgV;
import oOOO0O0O.ooOOoOoo.C9997Wja3o2vx62;

final class FlowableDebounce$DebounceSubscriber<T, U> extends AtomicLong implements R7N8DF4OVS, DxDJysLV5r {
    private static final long serialVersionUID = 6725975399620862591L;
    final SJowARcXwM debounceSelector;
    final AtomicReference<C9997Wja3o2vx62> debouncer = new AtomicReference<>();
    boolean done;
    final eyd3OXAZgV downstream;
    volatile long index;
    DxDJysLV5r upstream;

    public FlowableDebounce$DebounceSubscriber(eyd3OXAZgV eyd3oxazgv, SJowARcXwM sJowARcXwM) {
        this.downstream = eyd3oxazgv;
        this.debounceSelector = sJowARcXwM;
    }

    public void cancel() {
        this.upstream.cancel();
        DisposableHelper.dispose(this.debouncer);
    }

    public void emit(long j, T t) {
        if (j != this.index) {
            return;
        }
        if (get() != 0) {
            this.downstream.onNext(t);
            C3595DxDJysLV5r.Oooo0o(this, 1);
            return;
        }
        cancel();
        this.downstream.onError(new MissingBackpressureException("Could not deliver value due to lack of requests"));
    }

    public void onComplete() {
        if (!this.done) {
            this.done = true;
            C9997Wja3o2vx62 wja3o2vx62 = this.debouncer.get();
            if (!DisposableHelper.isDisposed(wja3o2vx62)) {
                HISPj7KHQ7 hISPj7KHQ7 = (HISPj7KHQ7) wja3o2vx62;
                if (hISPj7KHQ7 != null) {
                    hISPj7KHQ7.HISPj7KHQ7();
                }
                DisposableHelper.dispose(this.debouncer);
                this.downstream.onComplete();
            }
        }
    }

    public void onError(Throwable th) {
        DisposableHelper.dispose(this.debouncer);
        this.downstream.onError(th);
    }

    public void onNext(T t) {
        if (!this.done) {
            long j = this.index + 1;
            this.index = j;
            C9997Wja3o2vx62 wja3o2vx62 = this.debouncer.get();
            if (wja3o2vx62 != null) {
                wja3o2vx62.dispose();
            }
            try {
                Object apply = this.debounceSelector.apply(t);
                Objects.requireNonNull(apply, "The publisher supplied is null");
                Wja3o2vx62 wja3o2vx622 = (Wja3o2vx62) apply;
                HISPj7KHQ7 hISPj7KHQ7 = new HISPj7KHQ7(this, j, t);
                AtomicReference<C9997Wja3o2vx62> atomicReference = this.debouncer;
                while (!atomicReference.compareAndSet(wja3o2vx62, hISPj7KHQ7)) {
                    if (atomicReference.get() != wja3o2vx62) {
                        return;
                    }
                }
                wja3o2vx622.subscribe(hISPj7KHQ7);
            } catch (Throwable th) {
                C3607eyd3OXAZgV.Oooo0OO(th);
                cancel();
                this.downstream.onError(th);
            }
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
