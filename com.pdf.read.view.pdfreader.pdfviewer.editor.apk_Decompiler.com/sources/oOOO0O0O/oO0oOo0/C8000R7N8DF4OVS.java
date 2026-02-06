package oOOO0O0O.oO0Ooo0;

import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import oOOO0O0O.oO0OOOO0.HISPj7KHQ7;

/* renamed from: oOOO0O0O.oO0Ooo0.R7N8DF4OVS  reason: case insensitive filesystem */
public final class C8000R7N8DF4OVS implements Runnable {
    private final ScheduledExecutorService evictorService;
    private final Future<?> evictorTask;
    private final ConcurrentLinkedQueue<C8001SJowARcXwM> expiringWorkerQueue;
    private final long keepAliveTime;
    public final HISPj7KHQ7 o0000OO0;
    private final ThreadFactory threadFactory;

    /* JADX WARNING: type inference failed for: r8v4, types: [oOOO0O0O.oO0OOOO0.HISPj7KHQ7, java.lang.Object] */
    public C8000R7N8DF4OVS(long j, TimeUnit timeUnit, ThreadFactory threadFactory2) {
        ScheduledFuture<?> scheduledFuture;
        ScheduledExecutorService scheduledExecutorService;
        long nanos = timeUnit != null ? timeUnit.toNanos(j) : 0;
        this.keepAliveTime = nanos;
        this.expiringWorkerQueue = new ConcurrentLinkedQueue<>();
        this.o0000OO0 = new Object();
        this.threadFactory = threadFactory2;
        if (timeUnit != null) {
            scheduledExecutorService = Executors.newScheduledThreadPool(1, C7999OyIbF7L6XB.o0000Oo0);
            scheduledFuture = scheduledExecutorService.scheduleWithFixedDelay(this, nanos, nanos, TimeUnit.NANOSECONDS);
        } else {
            scheduledExecutorService = null;
            scheduledFuture = null;
        }
        this.evictorService = scheduledExecutorService;
        this.evictorTask = scheduledFuture;
    }

    public final C8001SJowARcXwM HISPj7KHQ7() {
        if (this.o0000OO0.o0000OO) {
            return C7999OyIbF7L6XB.o0000Oo;
        }
        while (!this.expiringWorkerQueue.isEmpty()) {
            C8001SJowARcXwM poll = this.expiringWorkerQueue.poll();
            if (poll != null) {
                return poll;
            }
        }
        C8001SJowARcXwM sJowARcXwM = new C8001SJowARcXwM(this.threadFactory);
        this.o0000OO0.Wja3o2vx62(sJowARcXwM);
        return sJowARcXwM;
    }

    public final void Wja3o2vx62(C8001SJowARcXwM sJowARcXwM) {
        sJowARcXwM.SJowARcXwM(System.nanoTime() + this.keepAliveTime);
        this.expiringWorkerQueue.offer(sJowARcXwM);
    }

    public final void eyd3OXAZgV() {
        this.o0000OO0.dispose();
        Future<?> future = this.evictorTask;
        if (future != null) {
            future.cancel(true);
        }
        ScheduledExecutorService scheduledExecutorService = this.evictorService;
        if (scheduledExecutorService != null) {
            scheduledExecutorService.shutdownNow();
        }
    }

    public final void run() {
        if (!this.expiringWorkerQueue.isEmpty()) {
            long nanoTime = System.nanoTime();
            Iterator<C8001SJowARcXwM> it2 = this.expiringWorkerQueue.iterator();
            while (it2.hasNext()) {
                C8001SJowARcXwM next = it2.next();
                if (next.cWbN6pumKk() > nanoTime) {
                    return;
                }
                if (this.expiringWorkerQueue.remove(next)) {
                    this.o0000OO0.HISPj7KHQ7(next);
                }
            }
        }
    }
}
