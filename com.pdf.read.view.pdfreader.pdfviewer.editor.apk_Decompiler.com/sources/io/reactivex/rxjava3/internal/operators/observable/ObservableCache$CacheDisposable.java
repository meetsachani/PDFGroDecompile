package io.reactivex.rxjava3.internal.operators.observable;

import java.util.concurrent.atomic.AtomicInteger;
import oOOO0O0O.oO0o000O.C8081OooO0Oo;
import oOOO0O0O.oO0o0OOo.C8126Wja3o2vx62;
import oOOO0O0O.oO0o0OOo.C8128eyd3OXAZgV;
import oOOO0O0O.ooOOoOoo.C9997Wja3o2vx62;

final class ObservableCache$CacheDisposable<T> extends AtomicInteger implements C9997Wja3o2vx62 {
    private static final long serialVersionUID = 6770240836423125754L;
    volatile boolean disposed;
    final C8081OooO0Oo downstream;
    long index;
    C8126Wja3o2vx62 node;
    int offset;
    final C8128eyd3OXAZgV parent;

    public ObservableCache$CacheDisposable(C8081OooO0Oo oooO0Oo, C8128eyd3OXAZgV eyd3oxazgv) {
        this.downstream = oooO0Oo;
        throw null;
    }

    public void dispose() {
        if (!this.disposed) {
            this.disposed = true;
            throw null;
        }
    }

    public boolean isDisposed() {
        return this.disposed;
    }
}
