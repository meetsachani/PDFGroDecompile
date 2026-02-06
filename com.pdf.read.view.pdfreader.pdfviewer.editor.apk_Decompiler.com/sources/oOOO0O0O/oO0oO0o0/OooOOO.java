package oOOO0O0O.oO0Oo0o0;

import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.ScalarSubscription;
import java.util.concurrent.Callable;
import oOOO0O0O.o0000O0.DxDJysLV5r;
import oOOO0O0O.oO0OOO0.C7778BsUTWEAMAI;
import oOOO0O0O.oO0OOo0.C7867SJowARcXwM;
import oOOO0O0O.oO0OOoO.C7880Wja3o2vx62;
import oOOO0O0O.oOOOOOoo.Wja3o2vx62;
import oOOO0O0O.oOOOOOoo.eyd3OXAZgV;

public final class OooOOO extends C7778BsUTWEAMAI {
    public final Object o0000OO;
    public final C7867SJowARcXwM o0000OOO;

    public OooOOO(Object obj, C7867SJowARcXwM sJowARcXwM) {
        this.o0000OO = obj;
        this.o0000OOO = sJowARcXwM;
    }

    public final void DxDJysLV5r(eyd3OXAZgV eyd3oxazgv) {
        try {
            Object apply = this.o0000OOO.apply(this.o0000OO);
            C7880Wja3o2vx62.Wja3o2vx62(apply, "The mapper returned a null Publisher");
            Wja3o2vx62 wja3o2vx62 = (Wja3o2vx62) apply;
            if (wja3o2vx62 instanceof Callable) {
                try {
                    Object call = ((Callable) wja3o2vx62).call();
                    if (call == null) {
                        EmptySubscription.complete(eyd3oxazgv);
                    } else {
                        eyd3oxazgv.onSubscribe(new ScalarSubscription(eyd3oxazgv, call));
                    }
                } catch (Throwable th) {
                    DxDJysLV5r.OooOoo0(th);
                    EmptySubscription.error(th, eyd3oxazgv);
                }
            } else {
                wja3o2vx62.subscribe(eyd3oxazgv);
            }
        } catch (Throwable th2) {
            EmptySubscription.error(th2, eyd3oxazgv);
        }
    }
}
