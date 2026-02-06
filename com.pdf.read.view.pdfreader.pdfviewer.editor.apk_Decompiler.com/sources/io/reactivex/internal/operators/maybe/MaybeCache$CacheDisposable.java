package io.reactivex.internal.operators.maybe;

import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0OOO0.C7783OooO0O0;
import oOOO0O0O.oO0OOOO0.Wja3o2vx62;
import oOOO0O0O.oO0Oo0o.C7922Wja3o2vx62;

final class MaybeCache$CacheDisposable<T> extends AtomicReference<C7922Wja3o2vx62> implements Wja3o2vx62 {
    private static final long serialVersionUID = -5791853038359966195L;
    final C7783OooO0O0 downstream;

    public MaybeCache$CacheDisposable(C7783OooO0O0 oooO0O0, C7922Wja3o2vx62 wja3o2vx62) {
        super(wja3o2vx62);
        this.downstream = oooO0O0;
    }

    public void dispose() {
        C2371HISPj7KHQ7.OooOo00(getAndSet((Object) null));
    }

    public boolean isDisposed() {
        return get() == null;
    }
}
