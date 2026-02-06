package io.reactivex.rxjava3.internal.operators.flowable;

import oOOO0O0O.oO0o0o0o.C8149eyd3OXAZgV;
import oOOO0O0O.oOOOOOoo.DxDJysLV5r;
import oOOO0O0O.oOOOOOoo.eyd3OXAZgV;

final class FlowableRetryWhen$RetryWhenSubscriber<T> extends FlowableRepeatWhen$WhenSourceSubscriber<T, Throwable> {
    private static final long serialVersionUID = -2680129890138081029L;

    public FlowableRetryWhen$RetryWhenSubscriber(eyd3OXAZgV eyd3oxazgv, C8149eyd3OXAZgV eyd3oxazgv2, DxDJysLV5r dxDJysLV5r) {
        super(eyd3oxazgv, eyd3oxazgv2, dxDJysLV5r);
    }

    public void onComplete() {
        this.receiver.cancel();
        this.downstream.onComplete();
    }

    public void onError(Throwable th) {
        again(th);
    }
}
