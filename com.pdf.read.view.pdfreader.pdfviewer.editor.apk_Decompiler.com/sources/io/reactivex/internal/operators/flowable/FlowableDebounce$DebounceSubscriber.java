package io.reactivex.internal.operators.flowable;

import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62;
import oOOO0O0O.oO0OOO0.C7800SJowARcXwM;
import oOOO0O0O.oO0OOOO0.Wja3o2vx62;
import oOOO0O0O.oO0OOo0.C7867SJowARcXwM;
import oOOO0O0O.oO0OOoO.C7880Wja3o2vx62;
import oOOO0O0O.oOOOOOoo.DxDJysLV5r;
import oOOO0O0O.oOOOOOoo.eyd3OXAZgV;

final class FlowableDebounce$DebounceSubscriber<T, U> extends AtomicLong implements C7800SJowARcXwM, DxDJysLV5r {
    private static final long serialVersionUID = 6725975399620862591L;
    final C7867SJowARcXwM debounceSelector;
    final AtomicReference<Wja3o2vx62> debouncer = new AtomicReference<>();
    boolean done;
    final eyd3OXAZgV downstream;
    volatile long index;
    DxDJysLV5r upstream;

    public FlowableDebounce$DebounceSubscriber(eyd3OXAZgV eyd3oxazgv, C7867SJowARcXwM sJowARcXwM) {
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
            C4651Wja3o2vx62.OoooO(this, 1);
            return;
        }
        cancel();
        this.downstream.onError(new MissingBackpressureException("Could not deliver value due to lack of requests"));
    }

    public void onComplete() {
        if (!this.done) {
            this.done = true;
            Wja3o2vx62 wja3o2vx62 = this.debouncer.get();
            if (!DisposableHelper.isDisposed(wja3o2vx62)) {
                eyd3OXAZgV eyd3oxazgv = (eyd3OXAZgV) wja3o2vx62;
                if (eyd3oxazgv != null) {
                    eyd3oxazgv.HISPj7KHQ7();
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
            Wja3o2vx62 wja3o2vx62 = this.debouncer.get();
            if (wja3o2vx62 != null) {
                wja3o2vx62.dispose();
            }
            try {
                Object apply = this.debounceSelector.apply(t);
                C7880Wja3o2vx62.Wja3o2vx62(apply, "The publisher supplied is null");
                oOOO0O0O.oOOOOOoo.Wja3o2vx62 wja3o2vx622 = (oOOO0O0O.oOOOOOoo.Wja3o2vx62) apply;
                eyd3OXAZgV eyd3oxazgv = new eyd3OXAZgV(this, j, t);
                AtomicReference<Wja3o2vx62> atomicReference = this.debouncer;
                while (!atomicReference.compareAndSet(wja3o2vx62, eyd3oxazgv)) {
                    if (atomicReference.get() != wja3o2vx62) {
                        return;
                    }
                }
                wja3o2vx622.subscribe(eyd3oxazgv);
            } catch (Throwable th) {
                oOOO0O0O.o0000O0.DxDJysLV5r.OooOoo0(th);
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
            C4651Wja3o2vx62.SJowARcXwM(this, j);
        }
    }
}
