package io.reactivex.internal.schedulers;

import io.reactivex.internal.disposables.EmptyDisposable;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import oOOO0O0O.o0000O0.DxDJysLV5r;
import oOOO0O0O.oO0OOO0.C7794OooOOO0;
import oOOO0O0O.oO0OOOO0.Wja3o2vx62;
import oOOO0O0O.oO0OOo.C7861HISPj7KHQ7;
import oOOO0O0O.oO0OOoO.C7880Wja3o2vx62;
import oOOO0O0O.oO0Ooo0.C7987BsUTWEAMAI;
import oOOO0O0O.oO0Ooo0.C7992OooO0O0;

public class HISPj7KHQ7 extends C7794OooOOO0 {
    private final ScheduledExecutorService executor;
    public volatile boolean o0000OO0;

    public HISPj7KHQ7(ThreadFactory threadFactory) {
        boolean z = C7992OooO0O0.HISPj7KHQ7;
        ScheduledExecutorService newScheduledThreadPool = Executors.newScheduledThreadPool(1, threadFactory);
        if (C7992OooO0O0.HISPj7KHQ7 && (newScheduledThreadPool instanceof ScheduledThreadPoolExecutor)) {
            C7992OooO0O0.DxDJysLV5r.put((ScheduledThreadPoolExecutor) newScheduledThreadPool, newScheduledThreadPool);
        }
        this.executor = newScheduledThreadPool;
    }

    public final Wja3o2vx62 BsUTWEAMAI(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        Future future;
        C7880Wja3o2vx62.Wja3o2vx62(runnable, "run is null");
        if (j2 <= 0) {
            C7987BsUTWEAMAI bsUTWEAMAI = new C7987BsUTWEAMAI(runnable, this.executor);
            if (j <= 0) {
                try {
                    future = this.executor.submit(bsUTWEAMAI);
                } catch (RejectedExecutionException e) {
                    DxDJysLV5r.OooOOo(e);
                    return EmptyDisposable.INSTANCE;
                }
            } else {
                future = this.executor.schedule(bsUTWEAMAI, j, timeUnit);
            }
            bsUTWEAMAI.HISPj7KHQ7(future);
            return bsUTWEAMAI;
        }
        ScheduledDirectPeriodicTask scheduledDirectPeriodicTask = new ScheduledDirectPeriodicTask(runnable);
        try {
            scheduledDirectPeriodicTask.setFuture(this.executor.scheduleAtFixedRate(scheduledDirectPeriodicTask, j, j2, timeUnit));
            return scheduledDirectPeriodicTask;
        } catch (RejectedExecutionException e2) {
            DxDJysLV5r.OooOOo(e2);
            return EmptyDisposable.INSTANCE;
        }
    }

    public final Wja3o2vx62 DxDJysLV5r(Runnable runnable, long j, TimeUnit timeUnit) {
        Future future;
        C7880Wja3o2vx62.Wja3o2vx62(runnable, "run is null");
        ScheduledDirectTask scheduledDirectTask = new ScheduledDirectTask(runnable);
        if (j <= 0) {
            try {
                future = this.executor.submit(scheduledDirectTask);
            } catch (RejectedExecutionException e) {
                DxDJysLV5r.OooOOo(e);
                return EmptyDisposable.INSTANCE;
            }
        } else {
            future = this.executor.schedule(scheduledDirectTask, j, timeUnit);
        }
        scheduledDirectTask.setFuture(future);
        return scheduledDirectTask;
    }

    public final Wja3o2vx62 HISPj7KHQ7(Runnable runnable) {
        return Wja3o2vx62(runnable, 0, (TimeUnit) null);
    }

    public final void R7N8DF4OVS() {
        if (!this.o0000OO0) {
            this.o0000OO0 = true;
            this.executor.shutdown();
        }
    }

    public final Wja3o2vx62 Wja3o2vx62(Runnable runnable, long j, TimeUnit timeUnit) {
        return this.o0000OO0 ? EmptyDisposable.INSTANCE : eyd3OXAZgV(runnable, j, timeUnit, (C7861HISPj7KHQ7) null);
    }

    public final void dispose() {
        if (!this.o0000OO0) {
            this.o0000OO0 = true;
            this.executor.shutdownNow();
        }
    }

    public final ScheduledRunnable eyd3OXAZgV(Runnable runnable, long j, TimeUnit timeUnit, C7861HISPj7KHQ7 hISPj7KHQ7) {
        Future future;
        C7880Wja3o2vx62.Wja3o2vx62(runnable, "run is null");
        ScheduledRunnable scheduledRunnable = new ScheduledRunnable(runnable, hISPj7KHQ7);
        if (hISPj7KHQ7 != null && !hISPj7KHQ7.Wja3o2vx62(scheduledRunnable)) {
            return scheduledRunnable;
        }
        if (j <= 0) {
            try {
                future = this.executor.submit(scheduledRunnable);
            } catch (RejectedExecutionException e) {
                if (hISPj7KHQ7 != null) {
                    hISPj7KHQ7.HISPj7KHQ7(scheduledRunnable);
                }
                DxDJysLV5r.OooOOo(e);
            }
        } else {
            future = this.executor.schedule(scheduledRunnable, j, timeUnit);
        }
        scheduledRunnable.setFuture(future);
        return scheduledRunnable;
    }

    public final boolean isDisposed() {
        return this.o0000OO0;
    }
}
