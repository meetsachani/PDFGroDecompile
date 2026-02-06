package oOOO0O0O.oOo0000O;

import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import oOOO0O0O.o0OOO0O0.Wja3o2vx62;
import oOOO0O0O.o0Ooo0oO.C5386OooOo0o;
import oOOO0O0O.oO00ooOo.o0000OO0;

/* renamed from: oOOO0O0O.oOo0000O.o000o0Oo  reason: case insensitive filesystem */
public final class C9695o000o0Oo {
    /* access modifiers changed from: private */
    public boolean enabled;
    /* access modifiers changed from: private */
    public long runAtNanos;
    /* access modifiers changed from: private */
    public final Runnable runnable;
    /* access modifiers changed from: private */
    public final ScheduledExecutorService scheduler;
    /* access modifiers changed from: private */
    public final Executor serializingExecutor;
    private final C5386OooOo0o stopwatch;
    /* access modifiers changed from: private */
    public ScheduledFuture<?> wakeUp;

    public C9695o000o0Oo(Wja3o2vx62 wja3o2vx62, o0000OO0 o0000oo0, ScheduledExecutorService scheduledExecutorService, C5386OooOo0o oooOo0o) {
        this.runnable = wja3o2vx62;
        this.serializingExecutor = o0000oo0;
        this.scheduler = scheduledExecutorService;
        this.stopwatch = oooOo0o;
        oooOo0o.eyd3OXAZgV();
    }

    public final void OooO00o(long j, TimeUnit timeUnit) {
        long nanos = timeUnit.toNanos(j);
        long OyIbF7L6XB = OyIbF7L6XB() + nanos;
        this.enabled = true;
        if (OyIbF7L6XB - this.runAtNanos < 0 || this.wakeUp == null) {
            ScheduledFuture<?> scheduledFuture = this.wakeUp;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(false);
            }
            this.wakeUp = this.scheduler.schedule(new C9694o000o0OO(this, 1), nanos, TimeUnit.NANOSECONDS);
        }
        this.runAtNanos = OyIbF7L6XB;
    }

    public final long OyIbF7L6XB() {
        return this.stopwatch.HISPj7KHQ7(TimeUnit.NANOSECONDS);
    }

    public final void SJowARcXwM(boolean z) {
        ScheduledFuture<?> scheduledFuture;
        this.enabled = false;
        if (z && (scheduledFuture = this.wakeUp) != null) {
            scheduledFuture.cancel(false);
            this.wakeUp = null;
        }
    }
}
