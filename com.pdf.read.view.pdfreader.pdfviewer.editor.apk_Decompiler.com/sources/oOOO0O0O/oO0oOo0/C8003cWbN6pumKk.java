package oOOO0O0O.oO0Ooo0;

import io.reactivex.internal.disposables.EmptyDisposable;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import oOOO0O0O.oO0OOO0.C7794OooOOO0;
import oOOO0O0O.oO0OOOO0.HISPj7KHQ7;
import oOOO0O0O.oO0OOOO0.Wja3o2vx62;
import oOOO0O0O.oO0OOo.C7861HISPj7KHQ7;

/* renamed from: oOOO0O0O.oO0Ooo0.cWbN6pumKk  reason: case insensitive filesystem */
public final class C8003cWbN6pumKk extends C7794OooOOO0 implements Runnable {
    public final AtomicBoolean o0000OO0 = new AtomicBoolean();
    private final C8000R7N8DF4OVS pool;
    private final HISPj7KHQ7 tasks;
    private final C8001SJowARcXwM threadWorker;

    /* JADX WARNING: type inference failed for: r0v1, types: [oOOO0O0O.oO0OOOO0.HISPj7KHQ7, java.lang.Object] */
    public C8003cWbN6pumKk(C8000R7N8DF4OVS r7n8df4ovs) {
        this.pool = r7n8df4ovs;
        this.tasks = new Object();
        this.threadWorker = r7n8df4ovs.HISPj7KHQ7();
    }

    public final Wja3o2vx62 Wja3o2vx62(Runnable runnable, long j, TimeUnit timeUnit) {
        if (this.tasks.o0000OO) {
            return EmptyDisposable.INSTANCE;
        }
        return this.threadWorker.eyd3OXAZgV(runnable, j, timeUnit, this.tasks);
    }

    public final void dispose() {
        if (this.o0000OO0.compareAndSet(false, true)) {
            this.tasks.dispose();
            if (C7999OyIbF7L6XB.o0000OoO) {
                this.threadWorker.eyd3OXAZgV(this, 0, TimeUnit.NANOSECONDS, (C7861HISPj7KHQ7) null);
                return;
            }
            this.pool.Wja3o2vx62(this.threadWorker);
        }
    }

    public final boolean isDisposed() {
        return this.o0000OO0.get();
    }

    public final void run() {
        this.pool.Wja3o2vx62(this.threadWorker);
    }
}
