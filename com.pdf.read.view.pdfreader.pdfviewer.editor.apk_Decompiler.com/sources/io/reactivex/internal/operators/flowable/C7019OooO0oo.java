package io.reactivex.internal.operators.flowable;

import oOOO0O0O.oO0OOO0.C7800SJowARcXwM;
import oOOO0O0O.oOOOOOoo.DxDJysLV5r;

/* renamed from: io.reactivex.internal.operators.flowable.OooO0oo  reason: case insensitive filesystem */
public final class C7019OooO0oo implements C7800SJowARcXwM {
    public final FlowableSamplePublisher$SamplePublisherSubscriber o0000OO0;

    public C7019OooO0oo(FlowableSamplePublisher$SamplePublisherSubscriber flowableSamplePublisher$SamplePublisherSubscriber) {
        this.o0000OO0 = flowableSamplePublisher$SamplePublisherSubscriber;
    }

    public final void onComplete() {
        this.o0000OO0.complete();
    }

    public final void onError(Throwable th) {
        this.o0000OO0.error(th);
    }

    public final void onNext(Object obj) {
        this.o0000OO0.run();
    }

    public final void onSubscribe(DxDJysLV5r dxDJysLV5r) {
        this.o0000OO0.setOther(dxDJysLV5r);
    }
}
