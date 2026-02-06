package io.reactivex.rxjava3.internal.operators.flowable;

import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import io.reactivex.rxjava3.processors.HISPj7KHQ7;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.oO0o000O.DxDJysLV5r;
import oOOO0O0O.oO0o000O.R7N8DF4OVS;
import oOOO0O0O.oO0oOO0O.C8252OooO0OO;
import oOOO0O0O.oOOOOOoo.eyd3OXAZgV;
import oOOO0O0O.ooOOoOoo.C9997Wja3o2vx62;

public final class cWbN6pumKk extends DxDJysLV5r implements R7N8DF4OVS, C9997Wja3o2vx62 {
    public final FlowableWindowBoundarySelector$WindowBoundaryMainSubscriber o0000OO;
    public final HISPj7KHQ7 o0000OOO;
    public final AtomicReference o0000OOo = new AtomicReference();
    public final AtomicBoolean o0000Oo0 = new AtomicBoolean();

    public cWbN6pumKk(FlowableWindowBoundarySelector$WindowBoundaryMainSubscriber flowableWindowBoundarySelector$WindowBoundaryMainSubscriber, HISPj7KHQ7 hISPj7KHQ7) {
        this.o0000OO = flowableWindowBoundarySelector$WindowBoundaryMainSubscriber;
        this.o0000OOO = hISPj7KHQ7;
    }

    public final void Wja3o2vx62(eyd3OXAZgV eyd3oxazgv) {
        this.o0000OOO.subscribe(eyd3oxazgv);
        this.o0000Oo0.set(true);
    }

    public final void dispose() {
        SubscriptionHelper.cancel(this.o0000OOo);
    }

    public final boolean isDisposed() {
        return this.o0000OOo.get() == SubscriptionHelper.CANCELLED;
    }

    public final void onComplete() {
        this.o0000OO.close(this);
    }

    public final void onError(Throwable th) {
        if (isDisposed()) {
            C8252OooO0OO.OooOo00(th);
        } else {
            this.o0000OO.closeError(th);
        }
    }

    public final void onNext(Object obj) {
        if (SubscriptionHelper.cancel(this.o0000OOo)) {
            this.o0000OO.close(this);
        }
    }

    public final void onSubscribe(oOOO0O0O.oOOOOOoo.DxDJysLV5r dxDJysLV5r) {
        if (SubscriptionHelper.setOnce(this.o0000OOo, dxDJysLV5r)) {
            dxDJysLV5r.request(Long.MAX_VALUE);
        }
    }
}
