package io.reactivex.rxjava3.internal.operators.parallel;

import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicLongArray;
import oOOO0O0O.o0O000oo.C3595DxDJysLV5r;
import oOOO0O0O.oOOOOOoo.DxDJysLV5r;

public final class HISPj7KHQ7 implements DxDJysLV5r {
    public final int o0000OO;
    public final int o0000OO0;
    public final /* synthetic */ ParallelFromPublisher$ParallelDispatcher o0000OOO;

    public HISPj7KHQ7(ParallelFromPublisher$ParallelDispatcher parallelFromPublisher$ParallelDispatcher, int i, int i2) {
        this.o0000OOO = parallelFromPublisher$ParallelDispatcher;
        this.o0000OO0 = i;
        this.o0000OO = i2;
    }

    public final void cancel() {
        ParallelFromPublisher$ParallelDispatcher parallelFromPublisher$ParallelDispatcher = this.o0000OOO;
        AtomicLongArray atomicLongArray = parallelFromPublisher$ParallelDispatcher.requests;
        int i = this.o0000OO0;
        int i2 = this.o0000OO;
        if (atomicLongArray.compareAndSet(i + i2, 0, 1)) {
            parallelFromPublisher$ParallelDispatcher.cancel(i2 + i2);
        }
    }

    public final void request(long j) {
        long j2;
        if (SubscriptionHelper.validate(j)) {
            ParallelFromPublisher$ParallelDispatcher parallelFromPublisher$ParallelDispatcher = this.o0000OOO;
            AtomicLongArray atomicLongArray = parallelFromPublisher$ParallelDispatcher.requests;
            do {
                j2 = atomicLongArray.get(this.o0000OO0);
                if (j2 != Long.MAX_VALUE) {
                } else {
                    return;
                }
            } while (!atomicLongArray.compareAndSet(this.o0000OO0, j2, C3595DxDJysLV5r.OooO0o0(j2, j)));
            if (parallelFromPublisher$ParallelDispatcher.subscriberCount.get() == this.o0000OO) {
                parallelFromPublisher$ParallelDispatcher.drain();
            }
        }
    }
}
