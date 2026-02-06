package oOOO0O0O.oO0Ooo0;

import io.reactivex.disposables.HISPj7KHQ7;
import io.reactivex.internal.disposables.EmptyDisposable;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import oOOO0O0O.o0oO0Ooo.C4815DxDJysLV5r;
import oOOO0O0O.oO0OOO0.C7793OooOOO;
import oOOO0O0O.oO0OOO0.C7794OooOOO0;
import oOOO0O0O.oO0OOOO0.Wja3o2vx62;

/* renamed from: oOOO0O0O.oO0Ooo0.OooO0oo  reason: case insensitive filesystem */
public final class C7998OooO0oo extends C7794OooOOO0 {
    public final AtomicInteger o0000OO = new AtomicInteger();
    public final PriorityBlockingQueue o0000OO0 = new PriorityBlockingQueue();
    public volatile boolean o0000OOO;
    private final AtomicInteger wip = new AtomicInteger();

    public final Wja3o2vx62 HISPj7KHQ7(Runnable runnable) {
        return eyd3OXAZgV(runnable, C7793OooOOO.HISPj7KHQ7(TimeUnit.MILLISECONDS));
    }

    public final Wja3o2vx62 Wja3o2vx62(Runnable runnable, long j, TimeUnit timeUnit) {
        long millis = timeUnit.toMillis(j) + C7793OooOOO.HISPj7KHQ7(TimeUnit.MILLISECONDS);
        return eyd3OXAZgV(new C7995OooO0o(runnable, this, millis), millis);
    }

    public final void dispose() {
        this.o0000OOO = true;
    }

    public final Wja3o2vx62 eyd3OXAZgV(Runnable runnable, long j) {
        if (this.o0000OOO) {
            return EmptyDisposable.INSTANCE;
        }
        C7997OooO0oO oooO0oO = new C7997OooO0oO(runnable, Long.valueOf(j), this.o0000OO.incrementAndGet());
        this.o0000OO0.add(oooO0oO);
        if (this.wip.getAndIncrement() != 0) {
            return HISPj7KHQ7.HISPj7KHQ7(new C4815DxDJysLV5r(7, this, oooO0oO));
        }
        int i = 1;
        while (!this.o0000OOO) {
            C7997OooO0oO oooO0oO2 = (C7997OooO0oO) this.o0000OO0.poll();
            if (oooO0oO2 == null) {
                i = this.wip.addAndGet(-i);
                if (i == 0) {
                    return EmptyDisposable.INSTANCE;
                }
            } else if (!oooO0oO2.o0000OOo) {
                oooO0oO2.o0000OO0.run();
            }
        }
        this.o0000OO0.clear();
        return EmptyDisposable.INSTANCE;
    }

    public final boolean isDisposed() {
        return this.o0000OOO;
    }
}
