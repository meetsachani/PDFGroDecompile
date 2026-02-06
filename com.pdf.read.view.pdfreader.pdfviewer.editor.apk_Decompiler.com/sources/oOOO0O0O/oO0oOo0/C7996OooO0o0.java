package oOOO0O0O.oO0Ooo0;

import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.schedulers.ScheduledRunnable;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import oOOO0O0O.o0000O0.DxDJysLV5r;
import oOOO0O0O.oO0OOO0.C7794OooOOO0;
import oOOO0O0O.oO0OOOO0.HISPj7KHQ7;
import oOOO0O0O.oO0OOOO0.Wja3o2vx62;
import oOOO0O0O.oO0OOoO.C7880Wja3o2vx62;

/* renamed from: oOOO0O0O.oO0Ooo0.OooO0o0  reason: case insensitive filesystem */
public final class C7996OooO0o0 extends C7794OooOOO0 {
    public final HISPj7KHQ7 o0000OO = new Object();
    public final ScheduledExecutorService o0000OO0;
    public volatile boolean o0000OOO;

    /* JADX WARNING: type inference failed for: r1v1, types: [oOOO0O0O.oO0OOOO0.HISPj7KHQ7, java.lang.Object] */
    public C7996OooO0o0(ScheduledExecutorService scheduledExecutorService) {
        this.o0000OO0 = scheduledExecutorService;
    }

    public final Wja3o2vx62 Wja3o2vx62(Runnable runnable, long j, TimeUnit timeUnit) {
        Future future;
        if (this.o0000OOO) {
            return EmptyDisposable.INSTANCE;
        }
        C7880Wja3o2vx62.Wja3o2vx62(runnable, "run is null");
        ScheduledRunnable scheduledRunnable = new ScheduledRunnable(runnable, this.o0000OO);
        this.o0000OO.Wja3o2vx62(scheduledRunnable);
        if (j <= 0) {
            try {
                future = this.o0000OO0.submit(scheduledRunnable);
            } catch (RejectedExecutionException e) {
                dispose();
                DxDJysLV5r.OooOOo(e);
                return EmptyDisposable.INSTANCE;
            }
        } else {
            future = this.o0000OO0.schedule(scheduledRunnable, j, timeUnit);
        }
        scheduledRunnable.setFuture(future);
        return scheduledRunnable;
    }

    public final void dispose() {
        if (!this.o0000OOO) {
            this.o0000OOO = true;
            this.o0000OO.dispose();
        }
    }

    public final boolean isDisposed() {
        return this.o0000OOO;
    }
}
