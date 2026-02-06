package io.reactivex.rxjava3.internal.operators.flowable;

import io.reactivex.rxjava3.internal.subscribers.SinglePostCompleteSubscriber;
import io.reactivex.rxjava3.internal.util.NotificationLite;
import java.util.Objects;
import oOOO0O0O.oO0o000O.OyIbF7L6XB;
import oOOO0O0O.oO0oOO0O.C8252OooO0OO;
import oOOO0O0O.oOOOOOoo.eyd3OXAZgV;

final class FlowableMaterialize$MaterializeSubscriber<T> extends SinglePostCompleteSubscriber<T, OyIbF7L6XB> {
    private static final long serialVersionUID = -3740826063558713822L;

    public FlowableMaterialize$MaterializeSubscriber(eyd3OXAZgV eyd3oxazgv) {
        super(eyd3oxazgv);
    }

    public void onComplete() {
        complete(OyIbF7L6XB.Wja3o2vx62);
    }

    public void onError(Throwable th) {
        Objects.requireNonNull(th, "error is null");
        complete(new OyIbF7L6XB(NotificationLite.error(th)));
    }

    public void onNext(T t) {
        this.produced++;
        eyd3OXAZgV eyd3oxazgv = this.downstream;
        Objects.requireNonNull(t, "value is null");
        eyd3oxazgv.onNext(new OyIbF7L6XB(t));
    }

    public void onDrop(OyIbF7L6XB oyIbF7L6XB) {
        if (NotificationLite.isError(oyIbF7L6XB.HISPj7KHQ7)) {
            Object obj = oyIbF7L6XB.HISPj7KHQ7;
            C8252OooO0OO.OooOo00(NotificationLite.isError(obj) ? NotificationLite.getError(obj) : null);
        }
    }
}
