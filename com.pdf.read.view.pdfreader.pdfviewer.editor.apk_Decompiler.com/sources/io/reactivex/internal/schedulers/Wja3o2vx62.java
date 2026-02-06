package io.reactivex.internal.schedulers;

import io.reactivex.internal.disposables.EmptyDisposable;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.o0000O0.DxDJysLV5r;
import oOOO0O0O.oO0OOO0.C7793OooOOO;
import oOOO0O0O.oO0OOO0.C7794OooOOO0;
import oOOO0O0O.oO0OOoO.C7880Wja3o2vx62;
import oOOO0O0O.oO0Ooo0.C7987BsUTWEAMAI;
import oOOO0O0O.oO0Ooo0.C7992OooO0O0;
import oOOO0O0O.oO0Ooo0.C7996OooO0o0;

public final class Wja3o2vx62 extends C7793OooOOO {
    private static final String KEY_SINGLE_PRIORITY = "rx2.single-priority";
    private static final String THREAD_NAME_PREFIX = "RxSingleScheduler";
    public static final RxThreadFactory o0000OOo = new RxThreadFactory(THREAD_NAME_PREFIX, Math.max(1, Math.min(10, Integer.getInteger(KEY_SINGLE_PRIORITY, 5).intValue())), true);
    public static final ScheduledExecutorService o0000Oo0;
    public final AtomicReference o0000OOO;

    static {
        ScheduledExecutorService newScheduledThreadPool = Executors.newScheduledThreadPool(0);
        o0000Oo0 = newScheduledThreadPool;
        newScheduledThreadPool.shutdown();
    }

    public Wja3o2vx62() {
        AtomicReference atomicReference = new AtomicReference();
        this.o0000OOO = atomicReference;
        boolean z = C7992OooO0O0.HISPj7KHQ7;
        ScheduledExecutorService newScheduledThreadPool = Executors.newScheduledThreadPool(1, o0000OOo);
        if (C7992OooO0O0.HISPj7KHQ7 && (newScheduledThreadPool instanceof ScheduledThreadPoolExecutor)) {
            C7992OooO0O0.DxDJysLV5r.put((ScheduledThreadPoolExecutor) newScheduledThreadPool, newScheduledThreadPool);
        }
        atomicReference.lazySet(newScheduledThreadPool);
    }

    public final oOOO0O0O.oO0OOOO0.Wja3o2vx62 BsUTWEAMAI(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        Future future;
        C7880Wja3o2vx62.Wja3o2vx62(runnable, "run is null");
        int i = (j2 > 0 ? 1 : (j2 == 0 ? 0 : -1));
        AtomicReference atomicReference = this.o0000OOO;
        if (i <= 0) {
            ScheduledExecutorService scheduledExecutorService = (ScheduledExecutorService) atomicReference.get();
            C7987BsUTWEAMAI bsUTWEAMAI = new C7987BsUTWEAMAI(runnable, scheduledExecutorService);
            if (j <= 0) {
                try {
                    future = scheduledExecutorService.submit(bsUTWEAMAI);
                } catch (RejectedExecutionException e) {
                    DxDJysLV5r.OooOOo(e);
                    return EmptyDisposable.INSTANCE;
                }
            } else {
                future = scheduledExecutorService.schedule(bsUTWEAMAI, j, timeUnit);
            }
            bsUTWEAMAI.HISPj7KHQ7(future);
            return bsUTWEAMAI;
        }
        ScheduledDirectPeriodicTask scheduledDirectPeriodicTask = new ScheduledDirectPeriodicTask(runnable);
        try {
            scheduledDirectPeriodicTask.setFuture(((ScheduledExecutorService) atomicReference.get()).scheduleAtFixedRate(scheduledDirectPeriodicTask, j, j2, timeUnit));
            return scheduledDirectPeriodicTask;
        } catch (RejectedExecutionException e2) {
            DxDJysLV5r.OooOOo(e2);
            return EmptyDisposable.INSTANCE;
        }
    }

    public final oOOO0O0O.oO0OOOO0.Wja3o2vx62 DxDJysLV5r(Runnable runnable, long j, TimeUnit timeUnit) {
        Future future;
        C7880Wja3o2vx62.Wja3o2vx62(runnable, "run is null");
        ScheduledDirectTask scheduledDirectTask = new ScheduledDirectTask(runnable);
        int i = (j > 0 ? 1 : (j == 0 ? 0 : -1));
        AtomicReference atomicReference = this.o0000OOO;
        if (i <= 0) {
            try {
                future = ((ScheduledExecutorService) atomicReference.get()).submit(scheduledDirectTask);
            } catch (RejectedExecutionException e) {
                DxDJysLV5r.OooOOo(e);
                return EmptyDisposable.INSTANCE;
            }
        } else {
            future = ((ScheduledExecutorService) atomicReference.get()).schedule(scheduledDirectTask, j, timeUnit);
        }
        scheduledDirectTask.setFuture(future);
        return scheduledDirectTask;
    }

    public final C7794OooOOO0 Wja3o2vx62() {
        return new C7996OooO0o0((ScheduledExecutorService) this.o0000OOO.get());
    }
}
