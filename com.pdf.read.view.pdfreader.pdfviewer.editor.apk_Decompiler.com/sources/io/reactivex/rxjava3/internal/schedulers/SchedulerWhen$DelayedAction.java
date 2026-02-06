package io.reactivex.rxjava3.internal.schedulers;

import java.util.concurrent.TimeUnit;
import oOOO0O0O.oO0o000O.C8080HISPj7KHQ7;
import oOOO0O0O.oO0o000O.C8082OooO0o0;
import oOOO0O0O.ooOOoOoo.C9997Wja3o2vx62;

class SchedulerWhen$DelayedAction extends SchedulerWhen$ScheduledAction {
    private final Runnable action;
    private final long delayTime;
    private final TimeUnit unit;

    public SchedulerWhen$DelayedAction(Runnable runnable, long j, TimeUnit timeUnit) {
        this.action = runnable;
        this.delayTime = j;
        this.unit = timeUnit;
    }

    public C9997Wja3o2vx62 callActual(C8082OooO0o0 oooO0o0, C8080HISPj7KHQ7 hISPj7KHQ7) {
        throw null;
    }
}
