package oOOO0O0O.o00o0oOO;

import java.util.ArrayDeque;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import oOOO0O0O.OooOO0o.R7N8DF4OVS;

/* renamed from: oOOO0O0O.o00o0oOO.OooO0oO  reason: case insensitive filesystem */
public final class C2925OooO0oO implements Executor {
    private Runnable mActive;
    private final Executor mExecutor;
    private final ArrayDeque<R7N8DF4OVS> mTasks = new ArrayDeque<>();
    public final Object o0000OO0 = new Object();

    public C2925OooO0oO(ExecutorService executorService) {
        this.mExecutor = executorService;
    }

    public final boolean HISPj7KHQ7() {
        boolean z;
        synchronized (this.o0000OO0) {
            z = !this.mTasks.isEmpty();
        }
        return z;
    }

    public final void Wja3o2vx62() {
        Runnable poll = this.mTasks.poll();
        this.mActive = poll;
        if (poll != null) {
            this.mExecutor.execute(poll);
        }
    }

    public final void execute(Runnable runnable) {
        synchronized (this.o0000OO0) {
            try {
                this.mTasks.add(new R7N8DF4OVS(11, (Object) this, (Object) runnable));
                if (this.mActive == null) {
                    Wja3o2vx62();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
