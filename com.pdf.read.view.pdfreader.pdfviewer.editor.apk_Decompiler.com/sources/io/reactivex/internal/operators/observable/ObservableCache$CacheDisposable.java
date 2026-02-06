package io.reactivex.internal.operators.observable;

import java.util.concurrent.atomic.AtomicInteger;
import oOOO0O0O.oO0OOO0.C7781OooO;
import oOOO0O0O.oO0OOOO0.Wja3o2vx62;
import oOOO0O0O.oO0OoO0.C7942BsUTWEAMAI;
import oOOO0O0O.oO0OoO0.C7943DxDJysLV5r;

final class ObservableCache$CacheDisposable<T> extends AtomicInteger implements Wja3o2vx62 {
    private static final long serialVersionUID = 6770240836423125754L;
    volatile boolean disposed;
    final C7781OooO downstream;
    long index;
    C7943DxDJysLV5r node;
    int offset;
    final C7942BsUTWEAMAI parent;

    public ObservableCache$CacheDisposable(C7781OooO oooO, C7942BsUTWEAMAI bsUTWEAMAI) {
        this.downstream = oooO;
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
