package io.reactivex.rxjava3.internal.operators.single;

import java.util.concurrent.atomic.AtomicBoolean;
import oOOO0O0O.oO0o000O.C8083OooO0oO;
import oOOO0O0O.oO0o0Oo.C8129HISPj7KHQ7;
import oOOO0O0O.ooOOoOoo.C9997Wja3o2vx62;

final class SingleCache$CacheDisposable<T> extends AtomicBoolean implements C9997Wja3o2vx62 {
    private static final long serialVersionUID = 7514387411091976596L;
    final C8083OooO0oO downstream;
    final C8129HISPj7KHQ7 parent;

    public SingleCache$CacheDisposable(C8083OooO0oO oooO0oO, C8129HISPj7KHQ7 hISPj7KHQ7) {
        this.downstream = oooO0oO;
    }

    public void dispose() {
        if (compareAndSet(false, true)) {
            throw null;
        }
    }

    public boolean isDisposed() {
        return get();
    }
}
