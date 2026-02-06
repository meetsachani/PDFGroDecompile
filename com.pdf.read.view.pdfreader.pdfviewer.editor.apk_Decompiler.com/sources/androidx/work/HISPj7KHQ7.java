package androidx.work;

import androidx.work.impl.utils.futures.Wja3o2vx62;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import oOOO0O0O.o00o0oOo.C2943HISPj7KHQ7;
import oOOO0O0O.o0Ooooo0.C5537OooOoOO;
import oOOO0O0O.oO0oOoO0.C8395OoooOoO;
import oOOO0O0O.oO0oOoO0.C8397Ooooo00;

public final class HISPj7KHQ7 implements C5537OooOoOO {
    private final C8395OoooOoO job;
    /* access modifiers changed from: private */
    public final Wja3o2vx62 underlying;

    /* JADX WARNING: type inference failed for: r0v0, types: [androidx.work.impl.utils.futures.Wja3o2vx62, java.lang.Object] */
    public HISPj7KHQ7(C8397Ooooo00 ooooo00) {
        ? obj = new Object();
        this.job = ooooo00;
        this.underlying = obj;
        ooooo00.Oooo000(new JobListenableFuture$1(this));
    }

    public final void addListener(Runnable runnable, Executor executor) {
        this.underlying.addListener(runnable, executor);
    }

    public final boolean cancel(boolean z) {
        return this.underlying.cancel(z);
    }

    public final void eyd3OXAZgV(Object obj) {
        this.underlying.OooO00o(obj);
    }

    public final Object get() {
        return this.underlying.get();
    }

    public final boolean isCancelled() {
        return this.underlying.o0000OO0 instanceof C2943HISPj7KHQ7;
    }

    public final boolean isDone() {
        return this.underlying.isDone();
    }

    public final Object get(long j, TimeUnit timeUnit) {
        return this.underlying.get(j, timeUnit);
    }
}
