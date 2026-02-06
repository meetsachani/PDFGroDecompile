package oOOO0O0O.oO00ooOo;

import java.lang.Thread;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.OooOOoo.OooO00o;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;

public final class o0000OO0 implements Executor {
    private final AtomicReference<Thread> drainingThread = new AtomicReference<>();
    private final Queue<Runnable> queue = new ConcurrentLinkedQueue();
    private final Thread.UncaughtExceptionHandler uncaughtExceptionHandler;

    public o0000OO0(Thread.UncaughtExceptionHandler uncaughtExceptionHandler2) {
        this.uncaughtExceptionHandler = uncaughtExceptionHandler2;
    }

    public final void DxDJysLV5r() {
        C5505OooOOO0.OoooOoO(Thread.currentThread() == this.drainingThread.get(), "Not called from the SynchronizationContext");
    }

    public final void HISPj7KHQ7() {
        do {
            AtomicReference<Thread> atomicReference = this.drainingThread;
            Thread currentThread = Thread.currentThread();
            while (!atomicReference.compareAndSet((Object) null, currentThread)) {
                if (atomicReference.get() != null) {
                    return;
                }
            }
            while (true) {
                try {
                    Runnable poll = this.queue.poll();
                    if (poll != null) {
                        poll.run();
                    } else {
                        this.drainingThread.set((Object) null);
                    }
                } catch (Throwable th) {
                    this.drainingThread.set((Object) null);
                    throw th;
                }
            }
        } while (!this.queue.isEmpty());
    }

    public final void Wja3o2vx62(Runnable runnable) {
        Queue<Runnable> queue2 = this.queue;
        C5505OooOOO0.OoooO0O(runnable, "runnable is null");
        queue2.add(runnable);
    }

    public final void execute(Runnable runnable) {
        Wja3o2vx62(runnable);
        HISPj7KHQ7();
    }

    public final o0000O eyd3OXAZgV(Runnable runnable, long j, TimeUnit timeUnit, ScheduledExecutorService scheduledExecutorService) {
        o000OO o000oo = new o000OO(runnable);
        return new o0000O(o000oo, scheduledExecutorService.schedule(new OooO00o(this, o000oo, runnable, false, 5), j, timeUnit));
    }
}
