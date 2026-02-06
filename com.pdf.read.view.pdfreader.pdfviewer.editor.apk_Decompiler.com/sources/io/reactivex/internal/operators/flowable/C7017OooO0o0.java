package io.reactivex.internal.operators.flowable;

import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.oOOOOOoo.Wja3o2vx62;
import oOOO0O0O.oOOOOOoo.eyd3OXAZgV;

/* renamed from: io.reactivex.internal.operators.flowable.OooO0o0  reason: case insensitive filesystem */
public final class C7017OooO0o0 implements Wja3o2vx62 {
    private final int bufferSize;
    private final AtomicReference<FlowablePublish$PublishSubscriber<Object>> curr;

    public C7017OooO0o0(AtomicReference atomicReference, int i) {
        this.curr = atomicReference;
        this.bufferSize = i;
    }

    public final void subscribe(eyd3OXAZgV eyd3oxazgv) {
        FlowablePublish$PublishSubscriber<T> flowablePublish$PublishSubscriber;
        FlowablePublish$InnerSubscriber flowablePublish$InnerSubscriber = new FlowablePublish$InnerSubscriber(eyd3oxazgv);
        eyd3oxazgv.onSubscribe(flowablePublish$InnerSubscriber);
        while (true) {
            flowablePublish$PublishSubscriber = this.curr.get();
            if (flowablePublish$PublishSubscriber == null || flowablePublish$PublishSubscriber.isDisposed()) {
                FlowablePublish$PublishSubscriber<T> flowablePublish$PublishSubscriber2 = new FlowablePublish$PublishSubscriber<>(this.curr, this.bufferSize);
                AtomicReference<FlowablePublish$PublishSubscriber<Object>> atomicReference = this.curr;
                while (true) {
                    if (!atomicReference.compareAndSet(flowablePublish$PublishSubscriber, flowablePublish$PublishSubscriber2)) {
                        if (atomicReference.get() != flowablePublish$PublishSubscriber) {
                            break;
                        }
                    } else {
                        flowablePublish$PublishSubscriber = flowablePublish$PublishSubscriber2;
                        break;
                    }
                }
            }
            if (flowablePublish$PublishSubscriber.add(flowablePublish$InnerSubscriber)) {
                break;
            }
        }
        if (flowablePublish$InnerSubscriber.get() == Long.MIN_VALUE) {
            flowablePublish$PublishSubscriber.remove(flowablePublish$InnerSubscriber);
        } else {
            flowablePublish$InnerSubscriber.parent = flowablePublish$PublishSubscriber;
        }
        flowablePublish$PublishSubscriber.dispatch();
    }
}
