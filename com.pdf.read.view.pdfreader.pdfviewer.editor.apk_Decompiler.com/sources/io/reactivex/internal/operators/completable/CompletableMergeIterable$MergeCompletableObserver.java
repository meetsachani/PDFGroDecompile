package io.reactivex.internal.operators.completable;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import oOOO0O0O.o0000O0.DxDJysLV5r;
import oOOO0O0O.oO0OOO0.C7801Wja3o2vx62;
import oOOO0O0O.oO0OOOO0.HISPj7KHQ7;
import oOOO0O0O.oO0OOOO0.Wja3o2vx62;

final class CompletableMergeIterable$MergeCompletableObserver extends AtomicBoolean implements C7801Wja3o2vx62 {
    private static final long serialVersionUID = -7730517613164279224L;
    final C7801Wja3o2vx62 downstream;
    final HISPj7KHQ7 set;
    final AtomicInteger wip;

    public CompletableMergeIterable$MergeCompletableObserver(C7801Wja3o2vx62 wja3o2vx62, HISPj7KHQ7 hISPj7KHQ7, AtomicInteger atomicInteger) {
        this.downstream = wja3o2vx62;
        this.set = hISPj7KHQ7;
        this.wip = atomicInteger;
    }

    public void onComplete() {
        if (this.wip.decrementAndGet() == 0 && compareAndSet(false, true)) {
            this.downstream.onComplete();
        }
    }

    public void onError(Throwable th) {
        this.set.dispose();
        if (compareAndSet(false, true)) {
            this.downstream.onError(th);
        } else {
            DxDJysLV5r.OooOOo(th);
        }
    }

    public void onSubscribe(Wja3o2vx62 wja3o2vx62) {
        this.set.Wja3o2vx62(wja3o2vx62);
    }
}
