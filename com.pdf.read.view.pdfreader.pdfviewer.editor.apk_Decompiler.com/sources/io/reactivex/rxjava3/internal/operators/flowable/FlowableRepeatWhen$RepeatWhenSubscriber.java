package io.reactivex.rxjava3.internal.operators.flowable;

import oOOO0O0O.oO0o0o0o.C8149eyd3OXAZgV;
import oOOO0O0O.oOOOOOoo.DxDJysLV5r;
import oOOO0O0O.oOOOOOoo.eyd3OXAZgV;

final class FlowableRepeatWhen$RepeatWhenSubscriber<T> extends FlowableRepeatWhen$WhenSourceSubscriber<T, Object> {
    private static final long serialVersionUID = -2680129890138081029L;

    public FlowableRepeatWhen$RepeatWhenSubscriber(eyd3OXAZgV eyd3oxazgv, C8149eyd3OXAZgV eyd3oxazgv2, DxDJysLV5r dxDJysLV5r) {
        super(eyd3oxazgv, eyd3oxazgv2, dxDJysLV5r);
    }

    public void onComplete() {
        again(0);
    }

    public void onError(Throwable th) {
        this.receiver.cancel();
        this.downstream.onError(th);
    }
}
