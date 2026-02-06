package io.reactivex.internal.schedulers;

import io.reactivex.internal.disposables.EmptyDisposable;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.oO0OOO0.C7794OooOOO0;
import oOOO0O0O.oO0OOO0.C7801Wja3o2vx62;
import oOOO0O0O.oO0OOOO0.Wja3o2vx62;
import oOOO0O0O.oO0Ooo0.C7993OooO0OO;
import oOOO0O0O.oO0Ooo0.C7994OooO0Oo;

abstract class SchedulerWhen$ScheduledAction extends AtomicReference<Wja3o2vx62> implements Wja3o2vx62 {
    public SchedulerWhen$ScheduledAction() {
        super(C7994OooO0Oo.o0000OOO);
    }

    public void call(C7794OooOOO0 oooOOO0, C7801Wja3o2vx62 wja3o2vx62) {
        C7993OooO0OO oooO0OO;
        Wja3o2vx62 wja3o2vx622 = (Wja3o2vx62) get();
        if (wja3o2vx622 != C7994OooO0Oo.o0000OOo && wja3o2vx622 == (oooO0OO = C7994OooO0Oo.o0000OOO)) {
            Wja3o2vx62 callActual = callActual(oooOOO0, wja3o2vx62);
            if (!compareAndSet(oooO0OO, callActual)) {
                callActual.dispose();
            }
        }
    }

    public abstract Wja3o2vx62 callActual(C7794OooOOO0 oooOOO0, C7801Wja3o2vx62 wja3o2vx62);

    public void dispose() {
        Wja3o2vx62 wja3o2vx62;
        EmptyDisposable emptyDisposable = C7994OooO0Oo.o0000OOo;
        do {
            wja3o2vx62 = (Wja3o2vx62) get();
            if (wja3o2vx62 == C7994OooO0Oo.o0000OOo) {
                return;
            }
        } while (!compareAndSet(wja3o2vx62, emptyDisposable));
        if (wja3o2vx62 != C7994OooO0Oo.o0000OOO) {
            wja3o2vx62.dispose();
        }
    }

    public boolean isDisposed() {
        return ((Wja3o2vx62) get()).isDisposed();
    }
}
