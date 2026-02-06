package io.reactivex.internal.operators.flowable;

public final class OooO implements Runnable {
    public final /* synthetic */ FlowableUnsubscribeOn$UnsubscribeSubscriber o0000OO0;

    public OooO(FlowableUnsubscribeOn$UnsubscribeSubscriber flowableUnsubscribeOn$UnsubscribeSubscriber) {
        this.o0000OO0 = flowableUnsubscribeOn$UnsubscribeSubscriber;
    }

    public final void run() {
        this.o0000OO0.upstream.cancel();
    }
}
