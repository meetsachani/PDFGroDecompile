package io.reactivex.internal.schedulers;

import java.util.concurrent.TimeUnit;
import oOOO0O0O.o0oO0Ooo.C4815DxDJysLV5r;
import oOOO0O0O.oO0OOO0.C7794OooOOO0;
import oOOO0O0O.oO0OOO0.C7801Wja3o2vx62;
import oOOO0O0O.oO0OOOO0.Wja3o2vx62;

class SchedulerWhen$DelayedAction extends SchedulerWhen$ScheduledAction {
    private final Runnable action;
    private final long delayTime;
    private final TimeUnit unit;

    public SchedulerWhen$DelayedAction(Runnable runnable, long j, TimeUnit timeUnit) {
        this.action = runnable;
        this.delayTime = j;
        this.unit = timeUnit;
    }

    public Wja3o2vx62 callActual(C7794OooOOO0 oooOOO0, C7801Wja3o2vx62 wja3o2vx62) {
        return oooOOO0.Wja3o2vx62(new C4815DxDJysLV5r(this.action, 6, wja3o2vx62, false), this.delayTime, this.unit);
    }
}
