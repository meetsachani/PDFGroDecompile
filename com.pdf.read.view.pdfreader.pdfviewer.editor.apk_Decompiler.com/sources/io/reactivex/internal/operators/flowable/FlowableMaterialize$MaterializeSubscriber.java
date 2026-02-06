package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.subscribers.SinglePostCompleteSubscriber;
import io.reactivex.internal.util.NotificationLite;
import oOOO0O0O.o0000O0.DxDJysLV5r;
import oOOO0O0O.oO0OOO0.C7785OooO0Oo;
import oOOO0O0O.oO0OOoO.C7880Wja3o2vx62;
import oOOO0O0O.oOOOOOoo.eyd3OXAZgV;

final class FlowableMaterialize$MaterializeSubscriber<T> extends SinglePostCompleteSubscriber<T, C7785OooO0Oo> {
    private static final long serialVersionUID = -3740826063558713822L;

    public FlowableMaterialize$MaterializeSubscriber(eyd3OXAZgV eyd3oxazgv) {
        super(eyd3oxazgv);
    }

    public void onComplete() {
        complete(C7785OooO0Oo.Wja3o2vx62);
    }

    public void onError(Throwable th) {
        C7880Wja3o2vx62.Wja3o2vx62(th, "error is null");
        complete(new C7785OooO0Oo(NotificationLite.error(th)));
    }

    public void onNext(T t) {
        this.produced++;
        eyd3OXAZgV eyd3oxazgv = this.downstream;
        C7880Wja3o2vx62.Wja3o2vx62(t, "value is null");
        eyd3oxazgv.onNext(new C7785OooO0Oo(t));
    }

    public void onDrop(C7785OooO0Oo oooO0Oo) {
        if (NotificationLite.isError(oooO0Oo.HISPj7KHQ7)) {
            Object obj = oooO0Oo.HISPj7KHQ7;
            DxDJysLV5r.OooOOo(NotificationLite.isError(obj) ? NotificationLite.getError(obj) : null);
        }
    }
}
