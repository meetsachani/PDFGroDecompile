package oOOO0O0O.oOo0000O;

import androidx.core.app.NotificationCompat;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.logging.Logger;
import oOOO0O0O.OooOOoo.OooO00o;
import oOOO0O0O.o0O000oo.C3595DxDJysLV5r;
import oOOO0O0O.o0Ooo0oO.C5376OooOOO0;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;
import oOOO0O0O.o0oO0Ooo.C4815DxDJysLV5r;
import oOOO0O0O.oO00ooOo.C7556OooO0Oo;
import oOOO0O0O.oO00ooOo.C7558OooO0o0;
import oOOO0O0O.oO00ooOo.C7573OooOo00;
import oOOO0O0O.oO00ooOo.C7575OooOo0o;
import oOOO0O0O.oO00ooOo.C7622o0000oO;
import oOOO0O0O.oO00ooOo.o0OO00O;

/* renamed from: oOOO0O0O.oOo0000O.OoooO  reason: case insensitive filesystem */
public abstract class C9630OoooO extends C7558OooO0o0 {
    private static final C7558OooO0o0 NOOP_CALL = new C9632OoooO00(0);
    private static final Logger logger = Logger.getLogger(C9630OoooO.class.getName());
    private final Executor callExecutor;
    /* access modifiers changed from: private */
    public final C7573OooOo00 context;
    private C9633OoooO0O delayedListener;
    private C7622o0000oO error;
    private final ScheduledFuture<?> initialDeadlineMonitor;
    private C7556OooO0Oo listener;
    private volatile boolean passThrough;
    private List<Runnable> pendingRunnables = new ArrayList();
    /* access modifiers changed from: private */
    public C7558OooO0o0 realCall;

    public C9630OoooO(Executor executor, C9662o0000o0O o0000o0o, C7575OooOo0o oooOo0o) {
        ScheduledFuture<?> scheduledFuture;
        C5505OooOOO0.OoooO0O(executor, "callExecutor");
        this.callExecutor = executor;
        C5505OooOOO0.OoooO0O(o0000o0o, "scheduler");
        C7573OooOo00 Wja3o2vx62 = C7573OooOo00.Wja3o2vx62();
        this.context = Wja3o2vx62;
        Wja3o2vx62.getClass();
        if (oooOo0o == null) {
            scheduledFuture = null;
        } else {
            TimeUnit timeUnit = TimeUnit.NANOSECONDS;
            long R7N8DF4OVS = oooOo0o.R7N8DF4OVS(timeUnit);
            long abs = Math.abs(R7N8DF4OVS);
            TimeUnit timeUnit2 = TimeUnit.SECONDS;
            long nanos = abs / timeUnit2.toNanos(1);
            long abs2 = Math.abs(R7N8DF4OVS) % timeUnit2.toNanos(1);
            StringBuilder sb = new StringBuilder();
            if (R7N8DF4OVS < 0) {
                sb.append("ClientCall started after CallOptions deadline was exceeded. Deadline has been exceeded for ");
            } else {
                sb.append("Deadline CallOptions will be exceeded in ");
            }
            sb.append(nanos);
            sb.append(String.format(Locale.US, ".%09d", new Object[]{Long.valueOf(abs2)}));
            sb.append("s. ");
            scheduledFuture = o0000o0o.o0000OO0.schedule(new C4815DxDJysLV5r(16, this, sb), R7N8DF4OVS, timeUnit);
        }
        this.initialDeadlineMonitor = scheduledFuture;
    }

    public final void BsUTWEAMAI(C7556OooO0Oo oooO0Oo, o0OO00O o0oo00o) {
        C7622o0000oO o0000oo;
        boolean z;
        C9633OoooO0O ooooO0O;
        C5505OooOOO0.OoooOoO(this.listener == null, "already started");
        synchronized (this) {
            try {
                this.listener = oooO0Oo;
                o0000oo = this.error;
                z = this.passThrough;
                if (!z) {
                    C9633OoooO0O ooooO0O2 = new C9633OoooO0O(oooO0Oo);
                    this.delayedListener = ooooO0O2;
                    ooooO0O = ooooO0O2;
                } else {
                    ooooO0O = oooO0Oo;
                }
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
        if (o0000oo != null) {
            this.callExecutor.execute(new C9631OoooO0(this, ooooO0O, o0000oo));
        } else if (z) {
            this.realCall.BsUTWEAMAI(ooooO0O, o0oo00o);
        } else {
            OyIbF7L6XB(new OooO00o(this, ooooO0O, o0oo00o, false, 9));
        }
    }

    public final void DxDJysLV5r(Object obj) {
        if (this.passThrough) {
            this.realCall.DxDJysLV5r(obj);
        } else {
            OyIbF7L6XB(new C4815DxDJysLV5r(18, this, obj));
        }
    }

    public final void HISPj7KHQ7(String str, Throwable th) {
        C7622o0000oO o0000oo = C7622o0000oO.Wja3o2vx62;
        C7622o0000oO OooO0OO = str != null ? o0000oo.OooO0OO(str) : o0000oo.OooO0OO("Call cancelled without message");
        if (th != null) {
            OooO0OO = OooO0OO.OooO0O0(th);
        }
        SJowARcXwM(OooO0OO, false);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:13:0x002b, code lost:
        r0 = r1.iterator();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0033, code lost:
        if (r0.hasNext() == false) goto L_0x003f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0035, code lost:
        ((java.lang.Runnable) r0.next()).run();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:7:0x0017, code lost:
        if (r0 == null) goto L_?;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0019, code lost:
        r3.callExecutor.execute(new oOOO0O0O.oOo0000O.OooOo(r3, r0));
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void OooO00o() {
        /*
            r3 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
        L_0x0005:
            monitor-enter(r3)
            java.util.List<java.lang.Runnable> r1 = r3.pendingRunnables     // Catch:{ all -> 0x0024 }
            boolean r1 = r1.isEmpty()     // Catch:{ all -> 0x0024 }
            if (r1 == 0) goto L_0x0026
            r0 = 0
            r3.pendingRunnables = r0     // Catch:{ all -> 0x0024 }
            r0 = 1
            r3.passThrough = r0     // Catch:{ all -> 0x0024 }
            oOOO0O0O.oOo0000O.OoooO0O r0 = r3.delayedListener     // Catch:{ all -> 0x0024 }
            monitor-exit(r3)     // Catch:{ all -> 0x0024 }
            if (r0 == 0) goto L_0x0023
            java.util.concurrent.Executor r1 = r3.callExecutor
            oOOO0O0O.oOo0000O.OooOo r2 = new oOOO0O0O.oOo0000O.OooOo
            r2.<init>((oOOO0O0O.oOo0000O.C9630OoooO) r3, (oOOO0O0O.oOo0000O.C9633OoooO0O) r0)
            r1.execute(r2)
        L_0x0023:
            return
        L_0x0024:
            r0 = move-exception
            goto L_0x0044
        L_0x0026:
            java.util.List<java.lang.Runnable> r1 = r3.pendingRunnables     // Catch:{ all -> 0x0024 }
            r3.pendingRunnables = r0     // Catch:{ all -> 0x0024 }
            monitor-exit(r3)     // Catch:{ all -> 0x0024 }
            java.util.Iterator r0 = r1.iterator()
        L_0x002f:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L_0x003f
            java.lang.Object r2 = r0.next()
            java.lang.Runnable r2 = (java.lang.Runnable) r2
            r2.run()
            goto L_0x002f
        L_0x003f:
            r1.clear()
            r0 = r1
            goto L_0x0005
        L_0x0044:
            monitor-exit(r3)     // Catch:{ all -> 0x0024 }
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oOo0000O.C9630OoooO.OooO00o():void");
    }

    public final OooOo OooO0O0(C7558OooO0o0 oooO0o0) {
        synchronized (this) {
            try {
                if (this.realCall != null) {
                    return null;
                }
                C5505OooOOO0.OoooO0O(oooO0o0, NotificationCompat.CATEGORY_CALL);
                C7558OooO0o0 oooO0o02 = this.realCall;
                C5505OooOOO0.OoooOOo(oooO0o02, "realCall already set to %s", oooO0o02 == null);
                ScheduledFuture<?> scheduledFuture = this.initialDeadlineMonitor;
                if (scheduledFuture != null) {
                    scheduledFuture.cancel(false);
                }
                this.realCall = oooO0o0;
                return new OooOo((C9658o0000OoO) this, this.context);
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
    }

    public final void OyIbF7L6XB(Runnable runnable) {
        synchronized (this) {
            try {
                if (!this.passThrough) {
                    this.pendingRunnables.add(runnable);
                } else {
                    runnable.run();
                }
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0029, code lost:
        if (r1 == false) goto L_0x0036;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x002b, code lost:
        OyIbF7L6XB(new oOOO0O0O.o0oO0Ooo.C4815DxDJysLV5r(17, r4, r5));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0036, code lost:
        if (r6 == null) goto L_0x0042;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0038, code lost:
        r4.callExecutor.execute(new oOOO0O0O.oOo0000O.C9631OoooO0(r4, r6, r5));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0042, code lost:
        OooO00o();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x0045, code lost:
        r5 = (oOOO0O0O.oOo0000O.C9658o0000OoO) r4;
        r5.DxDJysLV5r.HISPj7KHQ7.HISPj7KHQ7.execute(new oOOO0O0O.o0OOO0O0.Wja3o2vx62(r5, 21));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x0058, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void SJowARcXwM(oOOO0O0O.oO00ooOo.C7622o0000oO r5, boolean r6) {
        /*
            r4 = this;
            monitor-enter(r4)
            oOOO0O0O.oO00ooOo.OooO0o0 r0 = r4.realCall     // Catch:{ all -> 0x0021 }
            r1 = 1
            if (r0 != 0) goto L_0x0023
            oOOO0O0O.oO00ooOo.OooO0o0 r6 = NOOP_CALL     // Catch:{ all -> 0x0021 }
            r2 = 0
            if (r0 != 0) goto L_0x000c
            goto L_0x000d
        L_0x000c:
            r1 = r2
        L_0x000d:
            java.lang.String r3 = "realCall already set to %s"
            oOOO0O0O.o0OoooOo.C5505OooOOO0.OoooOOo(r0, r3, r1)     // Catch:{ all -> 0x0021 }
            java.util.concurrent.ScheduledFuture<?> r0 = r4.initialDeadlineMonitor     // Catch:{ all -> 0x0021 }
            if (r0 == 0) goto L_0x0019
            r0.cancel(r2)     // Catch:{ all -> 0x0021 }
        L_0x0019:
            r4.realCall = r6     // Catch:{ all -> 0x0021 }
            oOOO0O0O.oO00ooOo.OooO0Oo r6 = r4.listener     // Catch:{ all -> 0x0021 }
            r4.error = r5     // Catch:{ all -> 0x0021 }
            r1 = r2
            goto L_0x0028
        L_0x0021:
            r5 = move-exception
            goto L_0x0059
        L_0x0023:
            if (r6 == 0) goto L_0x0027
            monitor-exit(r4)     // Catch:{ all -> 0x0021 }
            return
        L_0x0027:
            r6 = 0
        L_0x0028:
            monitor-exit(r4)     // Catch:{ all -> 0x0021 }
            if (r1 == 0) goto L_0x0036
            oOOO0O0O.o0oO0Ooo.DxDJysLV5r r6 = new oOOO0O0O.o0oO0Ooo.DxDJysLV5r
            r0 = 17
            r6.<init>(r0, r4, r5)
            r4.OyIbF7L6XB(r6)
            goto L_0x0045
        L_0x0036:
            if (r6 == 0) goto L_0x0042
            java.util.concurrent.Executor r0 = r4.callExecutor
            oOOO0O0O.oOo0000O.OoooO0 r1 = new oOOO0O0O.oOo0000O.OoooO0
            r1.<init>((oOOO0O0O.oOo0000O.C9630OoooO) r4, (oOOO0O0O.oO00ooOo.C7556OooO0Oo) r6, (oOOO0O0O.oO00ooOo.C7622o0000oO) r5)
            r0.execute(r1)
        L_0x0042:
            r4.OooO00o()
        L_0x0045:
            r5 = r4
            oOOO0O0O.oOo0000O.o0000OoO r5 = (oOOO0O0O.oOo0000O.C9658o0000OoO) r5
            oOOO0O0O.oOo0000O.o0000o0 r6 = r5.DxDJysLV5r
            io.grpc.internal.OooO00o r6 = r6.HISPj7KHQ7
            oOOO0O0O.oO00ooOo.o0000OO0 r6 = r6.HISPj7KHQ7
            oOOO0O0O.o0OOO0O0.Wja3o2vx62 r0 = new oOOO0O0O.o0OOO0O0.Wja3o2vx62
            r1 = 21
            r0.<init>(r5, r1)
            r6.execute(r0)
            return
        L_0x0059:
            monitor-exit(r4)     // Catch:{ all -> 0x0021 }
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oOo0000O.C9630OoooO.SJowARcXwM(oOOO0O0O.oO00ooOo.o0000oO, boolean):void");
    }

    public final void Wja3o2vx62() {
        OyIbF7L6XB(new C9621Oooo(this, 1));
    }

    public final void eyd3OXAZgV() {
        if (this.passThrough) {
            this.realCall.eyd3OXAZgV();
        } else {
            OyIbF7L6XB(new C9621Oooo(this, 0));
        }
    }

    public final String toString() {
        C5376OooOOO0 o000oOoO = C3595DxDJysLV5r.o000oOoO(this);
        o000oOoO.eyd3OXAZgV(this.realCall, "realCall");
        return o000oOoO.toString();
    }
}
