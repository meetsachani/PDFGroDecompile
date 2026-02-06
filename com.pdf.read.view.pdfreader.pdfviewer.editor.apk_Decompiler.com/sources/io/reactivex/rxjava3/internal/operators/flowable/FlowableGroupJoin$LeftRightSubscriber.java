package io.reactivex.rxjava3.internal.operators.flowable;

import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.oO0o000O.R7N8DF4OVS;
import oOOO0O0O.oOOOOOoo.DxDJysLV5r;
import oOOO0O0O.ooOOoOoo.C9997Wja3o2vx62;

final class FlowableGroupJoin$LeftRightSubscriber extends AtomicReference<DxDJysLV5r> implements R7N8DF4OVS, C9997Wja3o2vx62 {
    private static final long serialVersionUID = 1883890389173668373L;
    final boolean isLeft;
    final eyd3OXAZgV parent;

    public FlowableGroupJoin$LeftRightSubscriber(eyd3OXAZgV eyd3oxazgv, boolean z) {
        this.parent = eyd3oxazgv;
        this.isLeft = z;
    }

    public void dispose() {
        SubscriptionHelper.cancel(this);
    }

    public boolean isDisposed() {
        return get() == SubscriptionHelper.CANCELLED;
    }

    public void onComplete() {
        this.parent.innerComplete(this);
    }

    public void onError(Throwable th) {
        this.parent.innerError(th);
    }

    public void onNext(Object obj) {
        this.parent.innerValue(this.isLeft, obj);
    }

    public void onSubscribe(DxDJysLV5r dxDJysLV5r) {
        SubscriptionHelper.setOnce(this, dxDJysLV5r, Long.MAX_VALUE);
    }
}
