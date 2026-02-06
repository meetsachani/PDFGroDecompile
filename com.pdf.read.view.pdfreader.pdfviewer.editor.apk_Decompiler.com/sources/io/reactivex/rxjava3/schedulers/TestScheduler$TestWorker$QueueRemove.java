package io.reactivex.rxjava3.schedulers;

import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0o0oO0.C8153HISPj7KHQ7;
import oOOO0O0O.oO0o0oO0.C8154Wja3o2vx62;
import oOOO0O0O.ooOOoOoo.C9997Wja3o2vx62;

final class TestScheduler$TestWorker$QueueRemove extends AtomicReference<C8154Wja3o2vx62> implements C9997Wja3o2vx62 {
    private static final long serialVersionUID = -7874968252110604360L;
    final /* synthetic */ C8153HISPj7KHQ7 this$1;

    public TestScheduler$TestWorker$QueueRemove(C8153HISPj7KHQ7 hISPj7KHQ7, C8154Wja3o2vx62 wja3o2vx62) {
        lazySet(wja3o2vx62);
    }

    public void dispose() {
        C2371HISPj7KHQ7.OooOo00(getAndSet((Object) null));
    }

    public boolean isDisposed() {
        return get() == null;
    }
}
