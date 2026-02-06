package io.grpc.internal;

import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import oOOO0O0O.o0Ooo0oO.C5386OooOo0o;
import oOOO0O0O.oOo0000O.C9654o00000oo;

public final class cWbN6pumKk implements Runnable {
    public final /* synthetic */ SJowARcXwM o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ cWbN6pumKk(SJowARcXwM sJowARcXwM, int i) {
        this.o0000OO0 = i;
        this.o0000OO = sJowARcXwM;
    }

    public final void run() {
        boolean z;
        boolean z2;
        switch (this.o0000OO0) {
            case 0:
                synchronized (this.o0000OO) {
                    try {
                        KeepAliveManager$State HISPj7KHQ7 = this.o0000OO.state;
                        KeepAliveManager$State keepAliveManager$State = KeepAliveManager$State.DISCONNECTED;
                        if (HISPj7KHQ7 != keepAliveManager$State) {
                            this.o0000OO.state = keepAliveManager$State;
                            z = true;
                        } else {
                            z = false;
                        }
                    } catch (Throwable th) {
                        while (true) {
                            throw th;
                            break;
                        }
                    }
                }
                if (z) {
                    ((C9654o00000oo) this.o0000OO.keepAlivePinger).Wja3o2vx62();
                    return;
                }
                return;
            default:
                synchronized (this.o0000OO) {
                    try {
                        this.o0000OO.pingFuture = null;
                        KeepAliveManager$State HISPj7KHQ72 = this.o0000OO.state;
                        KeepAliveManager$State keepAliveManager$State2 = KeepAliveManager$State.PING_SCHEDULED;
                        if (HISPj7KHQ72 == keepAliveManager$State2) {
                            this.o0000OO.state = KeepAliveManager$State.PING_SENT;
                            SJowARcXwM sJowARcXwM = this.o0000OO;
                            sJowARcXwM.shutdownFuture = sJowARcXwM.scheduler.schedule(this.o0000OO.shutdown, this.o0000OO.keepAliveTimeoutInNanos, TimeUnit.NANOSECONDS);
                            z2 = true;
                        } else {
                            if (this.o0000OO.state == KeepAliveManager$State.PING_DELAYED) {
                                SJowARcXwM sJowARcXwM2 = this.o0000OO;
                                ScheduledExecutorService SJowARcXwM = sJowARcXwM2.scheduler;
                                Runnable OyIbF7L6XB = this.o0000OO.sendPing;
                                long OooO00o = this.o0000OO.keepAliveTimeInNanos;
                                C5386OooOo0o OooO0O0 = this.o0000OO.stopwatch;
                                TimeUnit timeUnit = TimeUnit.NANOSECONDS;
                                sJowARcXwM2.pingFuture = SJowARcXwM.schedule(OyIbF7L6XB, OooO00o - OooO0O0.HISPj7KHQ7(timeUnit), timeUnit);
                                this.o0000OO.state = keepAliveManager$State2;
                            }
                            z2 = false;
                        }
                    } catch (Throwable th2) {
                        while (true) {
                            throw th2;
                            break;
                        }
                    }
                }
                if (z2) {
                    ((C9654o00000oo) this.o0000OO.keepAlivePinger).eyd3OXAZgV();
                    return;
                }
                return;
        }
    }
}
