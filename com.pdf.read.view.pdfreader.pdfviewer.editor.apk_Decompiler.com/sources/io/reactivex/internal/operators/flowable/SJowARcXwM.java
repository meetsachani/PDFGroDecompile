package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.subscriptions.EmptySubscription;
import java.util.Iterator;
import oOOO0O0O.o0000O0.DxDJysLV5r;
import oOOO0O0O.oO0OOO0.C7778BsUTWEAMAI;
import oOOO0O0O.oO0Oo00.C7896HISPj7KHQ7;
import oOOO0O0O.oOOOOOoo.eyd3OXAZgV;

public final class SJowARcXwM extends C7778BsUTWEAMAI {
    public final /* synthetic */ int o0000OO;
    public final Object o0000OOO;

    public /* synthetic */ SJowARcXwM(Object obj, int i) {
        this.o0000OO = i;
        this.o0000OOO = obj;
    }

    public static void BsUTWEAMAI(eyd3OXAZgV eyd3oxazgv, Iterator it2) {
        try {
            if (!it2.hasNext()) {
                EmptySubscription.complete(eyd3oxazgv);
            } else if (eyd3oxazgv instanceof C7896HISPj7KHQ7) {
                eyd3oxazgv.onSubscribe(new FlowableFromIterable$IteratorConditionalSubscription((C7896HISPj7KHQ7) eyd3oxazgv, it2));
            } else {
                eyd3oxazgv.onSubscribe(new FlowableFromIterable$IteratorSubscription(eyd3oxazgv, it2));
            }
        } catch (Throwable th) {
            DxDJysLV5r.OooOoo0(th);
            EmptySubscription.error(th, eyd3oxazgv);
        }
    }

    public final void DxDJysLV5r(eyd3OXAZgV eyd3oxazgv) {
        switch (this.o0000OO) {
            case 0:
                boolean z = eyd3oxazgv instanceof C7896HISPj7KHQ7;
                Object[] objArr = (Object[]) this.o0000OOO;
                if (z) {
                    eyd3oxazgv.onSubscribe(new FlowableFromArray$ArrayConditionalSubscription((C7896HISPj7KHQ7) eyd3oxazgv, objArr));
                    return;
                } else {
                    eyd3oxazgv.onSubscribe(new FlowableFromArray$ArraySubscription(eyd3oxazgv, objArr));
                    return;
                }
            default:
                try {
                    BsUTWEAMAI(eyd3oxazgv, ((Iterable) this.o0000OOO).iterator());
                    return;
                } catch (Throwable th) {
                    DxDJysLV5r.OooOoo0(th);
                    EmptySubscription.error(th, eyd3oxazgv);
                    return;
                }
        }
    }
}
