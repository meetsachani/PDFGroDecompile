package io.reactivex.rxjava3.internal.operators.flowable;

import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.oO0o000O.R7N8DF4OVS;
import oOOO0O0O.oOOOOOoo.DxDJysLV5r;
import oOOO0O0O.ooOOoOoo.C9997Wja3o2vx62;

final class FlowableGroupJoin$LeftRightEndSubscriber extends AtomicReference<DxDJysLV5r> implements R7N8DF4OVS, C9997Wja3o2vx62 {
    private static final long serialVersionUID = 1883890389173668373L;
    final int index;
    final boolean isLeft;
    final eyd3OXAZgV parent;

    public FlowableGroupJoin$LeftRightEndSubscriber(eyd3OXAZgV eyd3oxazgv, boolean z, int i) {
        this.parent = eyd3oxazgv;
        this.isLeft = z;
        this.index = i;
    }

    public void dispose() {
        SubscriptionHelper.cancel(this);
    }

    public boolean isDisposed() {
        return get() == SubscriptionHelper.CANCELLED;
    }

    public void onComplete() {
        this.parent.innerClose(this.isLeft, this);
    }

    public void onError(Throwable th) {
        this.parent.innerCloseError(th);
    }

    public void onNext(Object obj) {
        if (SubscriptionHelper.cancel(this)) {
            this.parent.innerClose(this.isLeft, this);
        }
    }

    public void onSubscribe(DxDJysLV5r dxDJysLV5r) {
        SubscriptionHelper.setOnce(this, dxDJysLV5r, Long.MAX_VALUE);
    }
}
