package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.subscriptions.EmptySubscription;
import java.util.concurrent.Callable;
import oOOO0O0O.o0000O0.DxDJysLV5r;
import oOOO0O0O.oO0O00o.C7678HISPj7KHQ7;
import oOOO0O0O.oO0OOO0.C7778BsUTWEAMAI;
import oOOO0O0O.oO0OOo0.C7867SJowARcXwM;
import oOOO0O0O.oO0OOoO.C7880Wja3o2vx62;
import oOOO0O0O.oO0Oo0o0.C7927OooO0oO;
import oOOO0O0O.oO0Oo0o0.HISPj7KHQ7;
import oOOO0O0O.oOOOOOoo.eyd3OXAZgV;

public final class cWbN6pumKk extends HISPj7KHQ7 {
    public final C7867SJowARcXwM o0000OOO;
    public final int o0000OOo;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public cWbN6pumKk(C7927OooO0oO oooO0oO, int i) {
        super(oooO0oO);
        C7678HISPj7KHQ7 hISPj7KHQ7 = C7880Wja3o2vx62.HISPj7KHQ7;
        this.o0000OOO = hISPj7KHQ7;
        this.o0000OOo = i;
    }

    public final void DxDJysLV5r(eyd3OXAZgV eyd3oxazgv) {
        C7778BsUTWEAMAI bsUTWEAMAI = this.o0000OO;
        boolean z = bsUTWEAMAI instanceof Callable;
        C7867SJowARcXwM sJowARcXwM = this.o0000OOO;
        if (z) {
            try {
                Object call = ((Callable) bsUTWEAMAI).call();
                if (call == null) {
                    EmptySubscription.complete(eyd3oxazgv);
                    return;
                }
                try {
                    SJowARcXwM.BsUTWEAMAI(eyd3oxazgv, ((Iterable) sJowARcXwM.apply(call)).iterator());
                } catch (Throwable th) {
                    DxDJysLV5r.OooOoo0(th);
                    EmptySubscription.error(th, eyd3oxazgv);
                }
            } catch (Throwable th2) {
                DxDJysLV5r.OooOoo0(th2);
                EmptySubscription.error(th2, eyd3oxazgv);
            }
        } else {
            bsUTWEAMAI.eyd3OXAZgV(new FlowableFlattenIterable$FlattenIterableSubscriber(eyd3oxazgv, sJowARcXwM, this.o0000OOo));
        }
    }
}
