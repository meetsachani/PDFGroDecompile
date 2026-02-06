package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.util.HISPj7KHQ7;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.o0000O0.DxDJysLV5r;
import oOOO0O0O.oO0O00o.C7678HISPj7KHQ7;
import oOOO0O0O.oO0OOO0.C7778BsUTWEAMAI;
import oOOO0O0O.oO0OOOo.C7812HISPj7KHQ7;
import oOOO0O0O.oOOOOOoo.Wja3o2vx62;
import oOOO0O0O.oOOOOOoo.eyd3OXAZgV;

public final class OooO0o extends C7812HISPj7KHQ7 {
    public final C7778BsUTWEAMAI o0000OO;
    public final AtomicReference o0000OOO;
    public final int o0000OOo;
    public final Wja3o2vx62 o0000Oo0;

    public OooO0o(C7017OooO0o0 oooO0o0, C7778BsUTWEAMAI bsUTWEAMAI, AtomicReference atomicReference, int i) {
        this.o0000Oo0 = oooO0o0;
        this.o0000OO = bsUTWEAMAI;
        this.o0000OOO = atomicReference;
        this.o0000OOo = i;
    }

    public final void BsUTWEAMAI(C7678HISPj7KHQ7 hISPj7KHQ7) {
        FlowablePublish$PublishSubscriber flowablePublish$PublishSubscriber;
        loop0:
        while (true) {
            AtomicReference atomicReference = this.o0000OOO;
            flowablePublish$PublishSubscriber = (FlowablePublish$PublishSubscriber) atomicReference.get();
            if (flowablePublish$PublishSubscriber != null && !flowablePublish$PublishSubscriber.isDisposed()) {
                break;
            }
            FlowablePublish$PublishSubscriber flowablePublish$PublishSubscriber2 = new FlowablePublish$PublishSubscriber(atomicReference, this.o0000OOo);
            while (true) {
                if (atomicReference.compareAndSet(flowablePublish$PublishSubscriber, flowablePublish$PublishSubscriber2)) {
                    flowablePublish$PublishSubscriber = flowablePublish$PublishSubscriber2;
                    break loop0;
                } else if (atomicReference.get() != flowablePublish$PublishSubscriber) {
                }
            }
        }
        boolean z = false;
        if (!flowablePublish$PublishSubscriber.shouldConnect.get() && flowablePublish$PublishSubscriber.shouldConnect.compareAndSet(false, true)) {
            z = true;
        }
        try {
            hISPj7KHQ7.getClass();
            if (z) {
                this.o0000OO.eyd3OXAZgV(flowablePublish$PublishSubscriber);
            }
        } catch (Throwable th) {
            DxDJysLV5r.OooOoo0(th);
            throw HISPj7KHQ7.DxDJysLV5r(th);
        }
    }

    public final void DxDJysLV5r(eyd3OXAZgV eyd3oxazgv) {
        this.o0000Oo0.subscribe(eyd3oxazgv);
    }
}
