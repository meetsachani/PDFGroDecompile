package io.reactivex.rxjava3.internal.operators.completable;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import oOOO0O0O.oO0o000O.C8080HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8252OooO0OO;
import oOOO0O0O.ooOOoOoo.C9996HISPj7KHQ7;
import oOOO0O0O.ooOOoOoo.C9997Wja3o2vx62;

final class CompletableMergeArray$InnerCompletableObserver extends AtomicInteger implements C8080HISPj7KHQ7, C9997Wja3o2vx62 {
    private static final long serialVersionUID = -8360547806504310570L;
    final C8080HISPj7KHQ7 downstream;
    final AtomicBoolean once;
    final C9996HISPj7KHQ7 set;

    public CompletableMergeArray$InnerCompletableObserver(C8080HISPj7KHQ7 hISPj7KHQ7, AtomicBoolean atomicBoolean, C9996HISPj7KHQ7 hISPj7KHQ72, int i) {
        this.downstream = hISPj7KHQ7;
        this.once = atomicBoolean;
        this.set = hISPj7KHQ72;
        lazySet(i);
    }

    public void dispose() {
        this.set.dispose();
        this.once.set(true);
    }

    public boolean isDisposed() {
        return this.set.o0000OO;
    }

    public void onComplete() {
        if (decrementAndGet() == 0) {
            this.downstream.onComplete();
        }
    }

    public void onError(Throwable th) {
        this.set.dispose();
        if (this.once.compareAndSet(false, true)) {
            this.downstream.onError(th);
        } else {
            C8252OooO0OO.OooOo00(th);
        }
    }

    public void onSubscribe(C9997Wja3o2vx62 wja3o2vx62) {
        this.set.HISPj7KHQ7(wja3o2vx62);
    }
}
