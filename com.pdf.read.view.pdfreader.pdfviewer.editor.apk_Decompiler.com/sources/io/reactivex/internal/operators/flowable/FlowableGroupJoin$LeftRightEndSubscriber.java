package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.oO0OOO0.C7800SJowARcXwM;
import oOOO0O0O.oO0OOOO0.Wja3o2vx62;
import oOOO0O0O.oOOOOOoo.DxDJysLV5r;

final class FlowableGroupJoin$LeftRightEndSubscriber extends AtomicReference<DxDJysLV5r> implements C7800SJowARcXwM, Wja3o2vx62 {
    private static final long serialVersionUID = 1883890389173668373L;
    final int index;
    final boolean isLeft;
    final OooO00o parent;

    public FlowableGroupJoin$LeftRightEndSubscriber(OooO00o oooO00o, boolean z, int i) {
        this.parent = oooO00o;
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
