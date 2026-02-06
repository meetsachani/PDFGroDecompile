package io.reactivex.internal.operators.completable;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import oOOO0O0O.o0000O0.DxDJysLV5r;
import oOOO0O0O.oO0OOO0.C7801Wja3o2vx62;
import oOOO0O0O.oO0OOOO0.HISPj7KHQ7;
import oOOO0O0O.oO0OOOO0.Wja3o2vx62;

final class CompletableMergeArray$InnerCompletableObserver extends AtomicInteger implements C7801Wja3o2vx62 {
    private static final long serialVersionUID = -8360547806504310570L;
    final C7801Wja3o2vx62 downstream;
    final AtomicBoolean once;
    final HISPj7KHQ7 set;

    public CompletableMergeArray$InnerCompletableObserver(C7801Wja3o2vx62 wja3o2vx62, AtomicBoolean atomicBoolean, HISPj7KHQ7 hISPj7KHQ7, int i) {
        this.downstream = wja3o2vx62;
        this.once = atomicBoolean;
        this.set = hISPj7KHQ7;
        lazySet(i);
    }

    public void onComplete() {
        if (decrementAndGet() == 0 && this.once.compareAndSet(false, true)) {
            this.downstream.onComplete();
        }
    }

    public void onError(Throwable th) {
        this.set.dispose();
        if (this.once.compareAndSet(false, true)) {
            this.downstream.onError(th);
        } else {
            DxDJysLV5r.OooOOo(th);
        }
    }

    public void onSubscribe(Wja3o2vx62 wja3o2vx62) {
        this.set.Wja3o2vx62(wja3o2vx62);
    }
}
