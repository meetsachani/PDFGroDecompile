package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicLong;
import oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62;
import oOOO0O0O.oO0OOO0.C7800SJowARcXwM;
import oOOO0O0O.oO0OOo0.C7869cWbN6pumKk;
import oOOO0O0O.oOOOOOoo.DxDJysLV5r;
import oOOO0O0O.oOOOOOoo.eyd3OXAZgV;

final class FlowableOnBackpressureDrop$BackpressureDropSubscriber<T> extends AtomicLong implements C7800SJowARcXwM, DxDJysLV5r {
    private static final long serialVersionUID = -6246093802440953054L;
    boolean done;
    final eyd3OXAZgV downstream;
    final C7869cWbN6pumKk onDrop;
    DxDJysLV5r upstream;

    public FlowableOnBackpressureDrop$BackpressureDropSubscriber(eyd3OXAZgV eyd3oxazgv, C7869cWbN6pumKk cwbn6pumkk) {
        this.downstream = eyd3oxazgv;
        this.onDrop = cwbn6pumkk;
    }

    public void cancel() {
        this.upstream.cancel();
    }

    public void onComplete() {
        if (!this.done) {
            this.done = true;
            this.downstream.onComplete();
        }
    }

    public void onError(Throwable th) {
        if (this.done) {
            oOOO0O0O.o0000O0.DxDJysLV5r.OooOOo(th);
            return;
        }
        this.done = true;
        this.downstream.onError(th);
    }

    public void onNext(T t) {
        if (!this.done) {
            if (get() != 0) {
                this.downstream.onNext(t);
                C4651Wja3o2vx62.OoooO(this, 1);
                return;
            }
            try {
                this.onDrop.accept(t);
            } catch (Throwable th) {
                oOOO0O0O.o0000O0.DxDJysLV5r.OooOoo0(th);
                cancel();
                onError(th);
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
