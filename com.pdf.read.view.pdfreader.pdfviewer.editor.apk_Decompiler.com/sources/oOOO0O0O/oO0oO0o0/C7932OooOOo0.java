package oOOO0O0O.oO0Oo0o0;

import io.reactivex.internal.subscriptions.SubscriptionArbiter;
import oOOO0O0O.oO0OOO0.C7800SJowARcXwM;
import oOOO0O0O.oOOOOOoo.DxDJysLV5r;
import oOOO0O0O.oOOOOOoo.eyd3OXAZgV;

/* renamed from: oOOO0O0O.oO0Oo0o0.OooOOo0  reason: case insensitive filesystem */
public final class C7932OooOOo0 implements C7800SJowARcXwM {
    public final SubscriptionArbiter o0000OO;
    public final eyd3OXAZgV o0000OO0;

    public C7932OooOOo0(eyd3OXAZgV eyd3oxazgv, SubscriptionArbiter subscriptionArbiter) {
        this.o0000OO0 = eyd3oxazgv;
        this.o0000OO = subscriptionArbiter;
    }

    public final void onComplete() {
        this.o0000OO0.onComplete();
    }

    public final void onError(Throwable th) {
        this.o0000OO0.onError(th);
    }

    public final void onNext(Object obj) {
        this.o0000OO0.onNext(obj);
    }

    public final void onSubscribe(DxDJysLV5r dxDJysLV5r) {
        this.o0000OO.setSubscription(dxDJysLV5r);
    }
}
