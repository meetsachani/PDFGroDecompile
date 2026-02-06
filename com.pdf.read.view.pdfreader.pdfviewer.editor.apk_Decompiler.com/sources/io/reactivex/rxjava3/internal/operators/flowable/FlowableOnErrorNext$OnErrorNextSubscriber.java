package io.reactivex.rxjava3.internal.operators.flowable;

import io.reactivex.rxjava3.exceptions.CompositeException;
import io.reactivex.rxjava3.internal.subscriptions.SubscriptionArbiter;
import java.util.Objects;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.oO0o000O.R7N8DF4OVS;
import oOOO0O0O.oO0o0O00.SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8252OooO0OO;
import oOOO0O0O.oOOOOOoo.DxDJysLV5r;
import oOOO0O0O.oOOOOOoo.Wja3o2vx62;
import oOOO0O0O.oOOOOOoo.eyd3OXAZgV;

final class FlowableOnErrorNext$OnErrorNextSubscriber<T> extends SubscriptionArbiter implements R7N8DF4OVS {
    private static final long serialVersionUID = 4063763155303814625L;
    boolean done;
    final eyd3OXAZgV downstream;
    final SJowARcXwM nextSupplier;
    boolean once;
    long produced;

    public FlowableOnErrorNext$OnErrorNextSubscriber(eyd3OXAZgV eyd3oxazgv, SJowARcXwM sJowARcXwM) {
        super(false);
        this.downstream = eyd3oxazgv;
        this.nextSupplier = sJowARcXwM;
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
            try {
                Object apply = this.nextSupplier.apply(th);
                Objects.requireNonNull(apply, "The nextSupplier returned a null Publisher");
                Wja3o2vx62 wja3o2vx62 = (Wja3o2vx62) apply;
                long j = this.produced;
                if (j != 0) {
                    produced(j);
                }
                wja3o2vx62.subscribe(this);
            } catch (Throwable th2) {
                C3607eyd3OXAZgV.Oooo0OO(th2);
                this.downstream.onError(new CompositeException(th, th2));
            }
        } else if (this.done) {
            C8252OooO0OO.OooOo00(th);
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

    public void onSubscribe(DxDJysLV5r dxDJysLV5r) {
        setSubscription(dxDJysLV5r);
    }
}
