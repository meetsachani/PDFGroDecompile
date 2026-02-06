package oOOO0O0O.oO0o0OO0;

import io.reactivex.rxjava3.internal.subscriptions.SubscriptionArbiter;
import oOOO0O0O.oO0o000O.R7N8DF4OVS;
import oOOO0O0O.oOOOOOoo.DxDJysLV5r;
import oOOO0O0O.oOOOOOoo.eyd3OXAZgV;

/* renamed from: oOOO0O0O.oO0o0OO0.OooO00o  reason: case insensitive filesystem */
public final class C8104OooO00o implements R7N8DF4OVS {
    public final SubscriptionArbiter o0000OO;
    public final eyd3OXAZgV o0000OO0;

    public C8104OooO00o(eyd3OXAZgV eyd3oxazgv, SubscriptionArbiter subscriptionArbiter) {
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
