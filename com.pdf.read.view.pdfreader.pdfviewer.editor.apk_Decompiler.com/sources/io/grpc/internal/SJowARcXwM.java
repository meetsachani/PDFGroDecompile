package io.grpc.internal;

import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import oOOO0O0O.o0Ooo0oO.C5386OooOo0o;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;
import oOOO0O0O.oOo0000O.C9654o00000oo;
import oOOO0O0O.oOo0000O.o0000;
import oOOO0O0O.oOo0000O.o0000O00;

public final class SJowARcXwM {
    private static final long MIN_KEEPALIVE_TIMEOUT_NANOS = TimeUnit.MILLISECONDS.toNanos(10);
    private static final long MIN_KEEPALIVE_TIME_NANOS = TimeUnit.SECONDS.toNanos(10);
    private final boolean keepAliveDuringTransportIdle;
    /* access modifiers changed from: private */
    public final o0000 keepAlivePinger;
    /* access modifiers changed from: private */
    public final long keepAliveTimeInNanos;
    /* access modifiers changed from: private */
    public final long keepAliveTimeoutInNanos;
    /* access modifiers changed from: private */
    public ScheduledFuture<?> pingFuture;
    /* access modifiers changed from: private */
    public final ScheduledExecutorService scheduler;
    /* access modifiers changed from: private */
    public final Runnable sendPing = new o0000O00(new cWbN6pumKk(this, 1));
    /* access modifiers changed from: private */
    public final Runnable shutdown = new o0000O00(new cWbN6pumKk(this, 0));
    /* access modifiers changed from: private */
    public ScheduledFuture<?> shutdownFuture;
    /* access modifiers changed from: private */
    public KeepAliveManager$State state = KeepAliveManager$State.IDLE;
    /* access modifiers changed from: private */
    public final C5386OooOo0o stopwatch;

    public SJowARcXwM(C9654o00000oo o00000oo, ScheduledExecutorService scheduledExecutorService, long j, long j2, boolean z) {
        C5386OooOo0o oooOo0o = new C5386OooOo0o();
        this.keepAlivePinger = o00000oo;
        C5505OooOOO0.OoooO0O(scheduledExecutorService, "scheduler");
        this.scheduler = scheduledExecutorService;
        this.stopwatch = oooOo0o;
        this.keepAliveTimeInNanos = j;
        this.keepAliveTimeoutInNanos = j2;
        this.keepAliveDuringTransportIdle = z;
        oooOo0o.Wja3o2vx62();
        oooOo0o.eyd3OXAZgV();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:25:0x004d, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized void OooO0OO() {
        /*
            r5 = this;
            monitor-enter(r5)
            oOOO0O0O.o0Ooo0oO.OooOo0o r0 = r5.stopwatch     // Catch:{ all -> 0x0014 }
            r0.Wja3o2vx62()     // Catch:{ all -> 0x0014 }
            r0.eyd3OXAZgV()     // Catch:{ all -> 0x0014 }
            io.grpc.internal.KeepAliveManager$State r0 = r5.state     // Catch:{ all -> 0x0014 }
            io.grpc.internal.KeepAliveManager$State r1 = io.grpc.internal.KeepAliveManager$State.PING_SCHEDULED     // Catch:{ all -> 0x0014 }
            if (r0 != r1) goto L_0x0016
            io.grpc.internal.KeepAliveManager$State r0 = io.grpc.internal.KeepAliveManager$State.PING_DELAYED     // Catch:{ all -> 0x0014 }
            r5.state = r0     // Catch:{ all -> 0x0014 }
            goto L_0x004c
        L_0x0014:
            r0 = move-exception
            goto L_0x004e
        L_0x0016:
            io.grpc.internal.KeepAliveManager$State r2 = io.grpc.internal.KeepAliveManager$State.PING_SENT     // Catch:{ all -> 0x0014 }
            if (r0 == r2) goto L_0x001e
            io.grpc.internal.KeepAliveManager$State r2 = io.grpc.internal.KeepAliveManager$State.IDLE_AND_PING_SENT     // Catch:{ all -> 0x0014 }
            if (r0 != r2) goto L_0x004c
        L_0x001e:
            java.util.concurrent.ScheduledFuture<?> r0 = r5.shutdownFuture     // Catch:{ all -> 0x0014 }
            r2 = 0
            if (r0 == 0) goto L_0x0026
            r0.cancel(r2)     // Catch:{ all -> 0x0014 }
        L_0x0026:
            io.grpc.internal.KeepAliveManager$State r0 = r5.state     // Catch:{ all -> 0x0014 }
            io.grpc.internal.KeepAliveManager$State r3 = io.grpc.internal.KeepAliveManager$State.IDLE_AND_PING_SENT     // Catch:{ all -> 0x0014 }
            if (r0 != r3) goto L_0x0032
            io.grpc.internal.KeepAliveManager$State r0 = io.grpc.internal.KeepAliveManager$State.IDLE     // Catch:{ all -> 0x0014 }
            r5.state = r0     // Catch:{ all -> 0x0014 }
            monitor-exit(r5)
            return
        L_0x0032:
            r5.state = r1     // Catch:{ all -> 0x0014 }
            java.util.concurrent.ScheduledFuture<?> r0 = r5.pingFuture     // Catch:{ all -> 0x0014 }
            if (r0 != 0) goto L_0x0039
            r2 = 1
        L_0x0039:
            java.lang.String r0 = "There should be no outstanding pingFuture"
            oOOO0O0O.o0OoooOo.C5505OooOOO0.OoooOoO(r2, r0)     // Catch:{ all -> 0x0014 }
            java.util.concurrent.ScheduledExecutorService r0 = r5.scheduler     // Catch:{ all -> 0x0014 }
            java.lang.Runnable r1 = r5.sendPing     // Catch:{ all -> 0x0014 }
            long r2 = r5.keepAliveTimeInNanos     // Catch:{ all -> 0x0014 }
            java.util.concurrent.TimeUnit r4 = java.util.concurrent.TimeUnit.NANOSECONDS     // Catch:{ all -> 0x0014 }
            java.util.concurrent.ScheduledFuture r0 = r0.schedule(r1, r2, r4)     // Catch:{ all -> 0x0014 }
            r5.pingFuture = r0     // Catch:{ all -> 0x0014 }
        L_0x004c:
            monitor-exit(r5)
            return
        L_0x004e:
            monitor-exit(r5)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.grpc.internal.SJowARcXwM.OooO0OO():void");
    }

    public final synchronized void OooO0Oo() {
        try {
            KeepAliveManager$State keepAliveManager$State = this.state;
            if (keepAliveManager$State == KeepAliveManager$State.IDLE) {
                this.state = KeepAliveManager$State.PING_SCHEDULED;
                if (this.pingFuture == null) {
                    ScheduledExecutorService scheduledExecutorService = this.scheduler;
                    Runnable runnable = this.sendPing;
                    long j = this.keepAliveTimeInNanos;
                    C5386OooOo0o oooOo0o = this.stopwatch;
                    TimeUnit timeUnit = TimeUnit.NANOSECONDS;
                    this.pingFuture = scheduledExecutorService.schedule(runnable, j - oooOo0o.HISPj7KHQ7(timeUnit), timeUnit);
                }
            } else if (keepAliveManager$State == KeepAliveManager$State.IDLE_AND_PING_SENT) {
                this.state = KeepAliveManager$State.PING_SENT;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void OooO0o() {
        if (this.keepAliveDuringTransportIdle) {
            OooO0Oo();
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0023, code lost:
        return;
     */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x001e A[Catch:{ all -> 0x0012 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized void OooO0o0() {
        /*
            r2 = this;
            monitor-enter(r2)
            boolean r0 = r2.keepAliveDuringTransportIdle     // Catch:{ all -> 0x0012 }
            if (r0 == 0) goto L_0x0007
            monitor-exit(r2)
            return
        L_0x0007:
            io.grpc.internal.KeepAliveManager$State r0 = r2.state     // Catch:{ all -> 0x0012 }
            io.grpc.internal.KeepAliveManager$State r1 = io.grpc.internal.KeepAliveManager$State.PING_SCHEDULED     // Catch:{ all -> 0x0012 }
            if (r0 == r1) goto L_0x0014
            io.grpc.internal.KeepAliveManager$State r1 = io.grpc.internal.KeepAliveManager$State.PING_DELAYED     // Catch:{ all -> 0x0012 }
            if (r0 != r1) goto L_0x0018
            goto L_0x0014
        L_0x0012:
            r0 = move-exception
            goto L_0x0024
        L_0x0014:
            io.grpc.internal.KeepAliveManager$State r0 = io.grpc.internal.KeepAliveManager$State.IDLE     // Catch:{ all -> 0x0012 }
            r2.state = r0     // Catch:{ all -> 0x0012 }
        L_0x0018:
            io.grpc.internal.KeepAliveManager$State r0 = r2.state     // Catch:{ all -> 0x0012 }
            io.grpc.internal.KeepAliveManager$State r1 = io.grpc.internal.KeepAliveManager$State.PING_SENT     // Catch:{ all -> 0x0012 }
            if (r0 != r1) goto L_0x0022
            io.grpc.internal.KeepAliveManager$State r0 = io.grpc.internal.KeepAliveManager$State.IDLE_AND_PING_SENT     // Catch:{ all -> 0x0012 }
            r2.state = r0     // Catch:{ all -> 0x0012 }
        L_0x0022:
            monitor-exit(r2)
            return
        L_0x0024:
            monitor-exit(r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.grpc.internal.SJowARcXwM.OooO0o0():void");
    }

    public final synchronized void OooO0oO() {
        try {
            KeepAliveManager$State keepAliveManager$State = this.state;
            KeepAliveManager$State keepAliveManager$State2 = KeepAliveManager$State.DISCONNECTED;
            if (keepAliveManager$State != keepAliveManager$State2) {
                this.state = keepAliveManager$State2;
                ScheduledFuture<?> scheduledFuture = this.shutdownFuture;
                if (scheduledFuture != null) {
                    scheduledFuture.cancel(false);
                }
                ScheduledFuture<?> scheduledFuture2 = this.pingFuture;
                if (scheduledFuture2 != null) {
                    scheduledFuture2.cancel(false);
                    this.pingFuture = null;
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
