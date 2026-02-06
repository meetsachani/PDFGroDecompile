package io.reactivex.rxjava3.internal.operators.flowable;

import oOOO0O0O.oO0o000O.R7N8DF4OVS;
import oOOO0O0O.oOOOOOoo.DxDJysLV5r;

public final class BsUTWEAMAI implements R7N8DF4OVS {
    public final FlowableSamplePublisher$SamplePublisherSubscriber o0000OO0;

    public BsUTWEAMAI(FlowableSamplePublisher$SamplePublisherSubscriber flowableSamplePublisher$SamplePublisherSubscriber) {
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
