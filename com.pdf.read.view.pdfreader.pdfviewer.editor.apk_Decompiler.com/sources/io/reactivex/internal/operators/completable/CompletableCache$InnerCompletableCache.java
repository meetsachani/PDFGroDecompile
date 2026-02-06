package io.reactivex.internal.operators.completable;

import java.util.concurrent.atomic.AtomicBoolean;
import oOOO0O0O.oO0OOO0.C7801Wja3o2vx62;
import oOOO0O0O.oO0OOOO0.Wja3o2vx62;
import oOOO0O0O.oO0Oo0O.C7903HISPj7KHQ7;

final class CompletableCache$InnerCompletableCache extends AtomicBoolean implements Wja3o2vx62 {
    private static final long serialVersionUID = 8943152917179642732L;
    final C7801Wja3o2vx62 downstream;
    final /* synthetic */ C7903HISPj7KHQ7 this$0;

    public CompletableCache$InnerCompletableCache(C7903HISPj7KHQ7 hISPj7KHQ7, C7801Wja3o2vx62 wja3o2vx62) {
        this.downstream = wja3o2vx62;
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
