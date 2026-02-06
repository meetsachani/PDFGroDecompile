package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.subscriptions.EmptySubscription;
import java.util.Collection;
import java.util.concurrent.Callable;
import oOOO0O0O.o0000O0.DxDJysLV5r;
import oOOO0O0O.oO0OOO0.C7778BsUTWEAMAI;
import oOOO0O0O.oO0OOo0.C7869cWbN6pumKk;
import oOOO0O0O.oO0OOoO.C7880Wja3o2vx62;
import oOOO0O0O.oO0Oo0o0.HISPj7KHQ7;
import oOOO0O0O.oO0Oo0o0.OooO;
import oOOO0O0O.oOOOOOoo.eyd3OXAZgV;

public final class OooO0OO extends HISPj7KHQ7 implements C7869cWbN6pumKk {
    public final /* synthetic */ int o0000OOO = 1;
    public final Object o0000OOo;

    public OooO0OO(C7778BsUTWEAMAI bsUTWEAMAI, Callable callable) {
        super(bsUTWEAMAI);
        this.o0000OOo = callable;
    }

    public final void DxDJysLV5r(eyd3OXAZgV eyd3oxazgv) {
        switch (this.o0000OOO) {
            case 0:
                this.o0000OO.eyd3OXAZgV(new FlowableOnBackpressureDrop$BackpressureDropSubscriber(eyd3oxazgv, (OooO0OO) this.o0000OOo));
                return;
            default:
                try {
                    Object call = ((Callable) this.o0000OOo).call();
                    C7880Wja3o2vx62.Wja3o2vx62(call, "The collectionSupplier returned a null collection. Null values are generally not allowed in 2.x operators and sources.");
                    this.o0000OO.eyd3OXAZgV(new FlowableToList$ToListSubscriber(eyd3oxazgv, (Collection) call));
                    return;
                } catch (Throwable th) {
                    DxDJysLV5r.OooOoo0(th);
                    EmptySubscription.error(th, eyd3oxazgv);
                    return;
                }
        }
    }

    public void accept(Object obj) {
    }

    public OooO0OO(OooO oooO) {
        super(oooO);
        this.o0000OOo = this;
    }
}
