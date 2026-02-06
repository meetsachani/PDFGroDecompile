package io.reactivex.internal.operators.flowable;

import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.subscriptions.SubscriptionArbiter;
import oOOO0O0O.o0000O0.DxDJysLV5r;
import oOOO0O0O.oO0OOO0.C7800SJowARcXwM;
import oOOO0O0O.oO0OOo0.C7867SJowARcXwM;
import oOOO0O0O.oO0OOoO.C7880Wja3o2vx62;
import oOOO0O0O.oOOOOOoo.Wja3o2vx62;
import oOOO0O0O.oOOOOOoo.eyd3OXAZgV;

final class FlowableOnErrorNext$OnErrorNextSubscriber<T> extends SubscriptionArbiter implements C7800SJowARcXwM {
    private static final long serialVersionUID = 4063763155303814625L;
    final boolean allowFatal;
    boolean done;
    final eyd3OXAZgV downstream;
    final C7867SJowARcXwM nextSupplier;
    boolean once;
    long produced;

    public FlowableOnErrorNext$OnErrorNextSubscriber(eyd3OXAZgV eyd3oxazgv, C7867SJowARcXwM sJowARcXwM, boolean z) {
        super(false);
        this.downstream = eyd3oxazgv;
        this.nextSupplier = sJowARcXwM;
        this.allowFatal = z;
    }

    public void onComplete() {
        if (!this.done) {
            this.done = true;
            this.once = true;
            this.downstream.onComplete();
        }
    }

    public void onError(Throwable th) {
        if (!this.once) {
            this.once = true;
            if (!this.allowFatal || (th instanceof Exception)) {
                try {
                    Object apply = this.nextSupplier.apply(th);
                    C7880Wja3o2vx62.Wja3o2vx62(apply, "The nextSupplier returned a null Publisher");
                    Wja3o2vx62 wja3o2vx62 = (Wja3o2vx62) apply;
                    long j = this.produced;
                    if (j != 0) {
                        produced(j);
                    }
                    wja3o2vx62.subscribe(this);
                } catch (Throwable th2) {
                    DxDJysLV5r.OooOoo0(th2);
                    this.downstream.onError(new CompositeException(th, th2));
                }
            } else {
                this.downstream.onError(th);
            }
        } else if (this.done) {
            DxDJysLV5r.OooOOo(th);
        } else {
            this.downstream.onError(th);
        }
    }

    public void onNext(T t) {
        if (!this.done) {
            if (!this.once) {
                this.produced++;
            }
            this.downstream.onNext(t);
        }
    }

    public void onSubscribe(oOOO0O0O.oOOOOOoo.DxDJysLV5r dxDJysLV5r) {
        setSubscription(dxDJysLV5r);
    }
}
