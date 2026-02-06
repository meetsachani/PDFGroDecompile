package io.reactivex.rxjava3.internal.operators.maybe;

import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0o000O.cWbN6pumKk;
import oOOO0O0O.oO0o0OO.C8099HISPj7KHQ7;
import oOOO0O0O.ooOOoOoo.C9997Wja3o2vx62;

final class MaybeCache$CacheDisposable<T> extends AtomicReference<C8099HISPj7KHQ7> implements C9997Wja3o2vx62 {
    private static final long serialVersionUID = -5791853038359966195L;
    final cWbN6pumKk downstream;

    public MaybeCache$CacheDisposable(cWbN6pumKk cwbn6pumkk, C8099HISPj7KHQ7 hISPj7KHQ7) {
        super(hISPj7KHQ7);
        this.downstream = cwbn6pumkk;
    }

    public void dispose() {
        C2371HISPj7KHQ7.OooOo00(getAndSet((Object) null));
    }

    public boolean isDisposed() {
        return get() == null;
    }
}
