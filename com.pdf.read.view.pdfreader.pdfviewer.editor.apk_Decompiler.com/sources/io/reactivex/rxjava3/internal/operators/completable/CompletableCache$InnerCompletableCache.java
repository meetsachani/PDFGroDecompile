package io.reactivex.rxjava3.internal.operators.completable;

import java.util.concurrent.atomic.AtomicBoolean;
import oOOO0O0O.oO0o000O.C8080HISPj7KHQ7;
import oOOO0O0O.oO0o0O.C8088HISPj7KHQ7;
import oOOO0O0O.ooOOoOoo.C9997Wja3o2vx62;

final class CompletableCache$InnerCompletableCache extends AtomicBoolean implements C9997Wja3o2vx62 {
    private static final long serialVersionUID = 8943152917179642732L;
    final C8080HISPj7KHQ7 downstream;
    final /* synthetic */ C8088HISPj7KHQ7 this$0;

    public CompletableCache$InnerCompletableCache(C8088HISPj7KHQ7 hISPj7KHQ7, C8080HISPj7KHQ7 hISPj7KHQ72) {
        this.downstream = hISPj7KHQ72;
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
