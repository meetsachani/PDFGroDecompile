package io.reactivex.rxjava3.internal.schedulers;

import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.oO0o000O.C8080HISPj7KHQ7;
import oOOO0O0O.oO0o000O.C8082OooO0o0;
import oOOO0O0O.oO0o0OoO.C8130HISPj7KHQ7;
import oOOO0O0O.oO0o0OoO.C8131Wja3o2vx62;
import oOOO0O0O.ooOOoOoo.C9997Wja3o2vx62;

abstract class SchedulerWhen$ScheduledAction extends AtomicReference<C9997Wja3o2vx62> implements C9997Wja3o2vx62 {
    public SchedulerWhen$ScheduledAction() {
        super(C8131Wja3o2vx62.o0000OO0);
    }

    public void call(C8082OooO0o0 oooO0o0, C8080HISPj7KHQ7 hISPj7KHQ7) {
        C8130HISPj7KHQ7 hISPj7KHQ72;
        C9997Wja3o2vx62 wja3o2vx62 = (C9997Wja3o2vx62) get();
        if (wja3o2vx62 != C8131Wja3o2vx62.o0000OO && wja3o2vx62 == (hISPj7KHQ72 = C8131Wja3o2vx62.o0000OO0)) {
            C9997Wja3o2vx62 callActual = callActual(oooO0o0, hISPj7KHQ7);
            if (!compareAndSet(hISPj7KHQ72, callActual)) {
                callActual.dispose();
            }
        }
    }

    public abstract C9997Wja3o2vx62 callActual(C8082OooO0o0 oooO0o0, C8080HISPj7KHQ7 hISPj7KHQ7);

    public void dispose() {
        ((C9997Wja3o2vx62) getAndSet(C8131Wja3o2vx62.o0000OO)).dispose();
    }

    public boolean isDisposed() {
        return ((C9997Wja3o2vx62) get()).isDisposed();
    }
}
