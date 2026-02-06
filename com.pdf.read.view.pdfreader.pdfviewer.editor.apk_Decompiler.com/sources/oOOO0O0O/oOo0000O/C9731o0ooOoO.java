package oOOO0O0O.oOo0000O;

import io.grpc.StatusException;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.logging.Level;
import java.util.logging.Logger;
import oOOO0O0O.o0Ooo0oO.C5386OooOo0o;

/* renamed from: oOOO0O0O.oOo0000O.o0ooOoO  reason: case insensitive filesystem */
public final class C9731o0ooOoO {
    private static final Logger log = Logger.getLogger(C9731o0ooOoO.class.getName());
    private Map<C9653o00000oO, Executor> callbacks = new LinkedHashMap();
    private boolean completed;
    private final long data;
    private Throwable failureCause;
    private long roundTripTimeNanos;
    private final C5386OooOo0o stopwatch;

    public C9731o0ooOoO(long j, C5386OooOo0o oooOo0o) {
        this.data = j;
        this.stopwatch = oooOo0o;
    }

    public static void DxDJysLV5r(C9653o00000oO o00000oo, Executor executor, StatusException statusException) {
        try {
            executor.execute(new o0ooOOo(o00000oo, (Throwable) statusException));
        } catch (Throwable th) {
            log.log(Level.SEVERE, "Failed to execute PingCallback", th);
        }
    }

    public final long BsUTWEAMAI() {
        return this.data;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:15:?, code lost:
        r5.execute(r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0025, code lost:
        r4 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0026, code lost:
        log.log(java.util.logging.Level.SEVERE, "Failed to execute PingCallback", r4);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:?, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void HISPj7KHQ7(oOOO0O0O.oOo0000O.C9653o00000oO r4, java.util.concurrent.Executor r5) {
        /*
            r3 = this;
            monitor-enter(r3)
            boolean r0 = r3.completed     // Catch:{ all -> 0x000c }
            if (r0 != 0) goto L_0x000e
            java.util.Map<oOOO0O0O.oOo0000O.o00000oO, java.util.concurrent.Executor> r0 = r3.callbacks     // Catch:{ all -> 0x000c }
            r0.put(r4, r5)     // Catch:{ all -> 0x000c }
            monitor-exit(r3)     // Catch:{ all -> 0x000c }
            return
        L_0x000c:
            r4 = move-exception
            goto L_0x0030
        L_0x000e:
            java.lang.Throwable r0 = r3.failureCause     // Catch:{ all -> 0x000c }
            if (r0 == 0) goto L_0x0018
            oOOO0O0O.oOo0000O.o0ooOOo r1 = new oOOO0O0O.oOo0000O.o0ooOOo     // Catch:{ all -> 0x000c }
            r1.<init>((oOOO0O0O.oOo0000O.C9653o00000oO) r4, (java.lang.Throwable) r0)     // Catch:{ all -> 0x000c }
            goto L_0x0020
        L_0x0018:
            long r0 = r3.roundTripTimeNanos     // Catch:{ all -> 0x000c }
            oOOO0O0O.oOo0000O.o0ooOOo r2 = new oOOO0O0O.oOo0000O.o0ooOOo     // Catch:{ all -> 0x000c }
            r2.<init>((oOOO0O0O.oOo0000O.C9653o00000oO) r4, (long) r0)     // Catch:{ all -> 0x000c }
            r1 = r2
        L_0x0020:
            monitor-exit(r3)     // Catch:{ all -> 0x000c }
            r5.execute(r1)     // Catch:{ all -> 0x0025 }
            goto L_0x002f
        L_0x0025:
            r4 = move-exception
            java.util.logging.Logger r5 = log
            java.util.logging.Level r0 = java.util.logging.Level.SEVERE
            java.lang.String r1 = "Failed to execute PingCallback"
            r5.log(r0, r1, r4)
        L_0x002f:
            return
        L_0x0030:
            monitor-exit(r3)     // Catch:{ all -> 0x000c }
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oOo0000O.C9731o0ooOoO.HISPj7KHQ7(oOOO0O0O.oOo0000O.o00000oO, java.util.concurrent.Executor):void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x001c, code lost:
        r2 = r2.entrySet().iterator();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0028, code lost:
        if (r2.hasNext() == false) goto L_0x0050;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x002a, code lost:
        r3 = r2.next();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:?, code lost:
        ((java.util.concurrent.Executor) r3.getValue()).execute(new oOOO0O0O.oOo0000O.o0ooOOo((oOOO0O0O.oOo0000O.C9653o00000oO) r3.getKey(), r0));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0045, code lost:
        r3 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0046, code lost:
        log.log(java.util.logging.Level.SEVERE, "Failed to execute PingCallback", r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0050, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void Wja3o2vx62() {
        /*
            r7 = this;
            monitor-enter(r7)
            boolean r0 = r7.completed     // Catch:{ all -> 0x0007 }
            if (r0 == 0) goto L_0x0009
            monitor-exit(r7)     // Catch:{ all -> 0x0007 }
            return
        L_0x0007:
            r0 = move-exception
            goto L_0x0051
        L_0x0009:
            r0 = 1
            r7.completed = r0     // Catch:{ all -> 0x0007 }
            oOOO0O0O.o0Ooo0oO.OooOo0o r0 = r7.stopwatch     // Catch:{ all -> 0x0007 }
            java.util.concurrent.TimeUnit r1 = java.util.concurrent.TimeUnit.NANOSECONDS     // Catch:{ all -> 0x0007 }
            long r0 = r0.HISPj7KHQ7(r1)     // Catch:{ all -> 0x0007 }
            r7.roundTripTimeNanos = r0     // Catch:{ all -> 0x0007 }
            java.util.Map<oOOO0O0O.oOo0000O.o00000oO, java.util.concurrent.Executor> r2 = r7.callbacks     // Catch:{ all -> 0x0007 }
            r3 = 0
            r7.callbacks = r3     // Catch:{ all -> 0x0007 }
            monitor-exit(r7)     // Catch:{ all -> 0x0007 }
            java.util.Set r2 = r2.entrySet()
            java.util.Iterator r2 = r2.iterator()
        L_0x0024:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L_0x0050
            java.lang.Object r3 = r2.next()
            java.util.Map$Entry r3 = (java.util.Map.Entry) r3
            java.lang.Object r4 = r3.getValue()
            java.util.concurrent.Executor r4 = (java.util.concurrent.Executor) r4
            java.lang.Object r3 = r3.getKey()
            oOOO0O0O.oOo0000O.o00000oO r3 = (oOOO0O0O.oOo0000O.C9653o00000oO) r3
            oOOO0O0O.oOo0000O.o0ooOOo r5 = new oOOO0O0O.oOo0000O.o0ooOOo
            r5.<init>((oOOO0O0O.oOo0000O.C9653o00000oO) r3, (long) r0)
            r4.execute(r5)     // Catch:{ all -> 0x0045 }
            goto L_0x0024
        L_0x0045:
            r3 = move-exception
            java.util.logging.Logger r4 = log
            java.util.logging.Level r5 = java.util.logging.Level.SEVERE
            java.lang.String r6 = "Failed to execute PingCallback"
            r4.log(r5, r6, r3)
            goto L_0x0024
        L_0x0050:
            return
        L_0x0051:
            monitor-exit(r7)     // Catch:{ all -> 0x0007 }
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oOo0000O.C9731o0ooOoO.Wja3o2vx62():void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0014, code lost:
        r0 = r0.entrySet().iterator();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0020, code lost:
        if (r0.hasNext() == false) goto L_0x0048;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0022, code lost:
        r1 = r0.next();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:?, code lost:
        ((java.util.concurrent.Executor) r1.getValue()).execute(new oOOO0O0O.oOo0000O.o0ooOOo((oOOO0O0O.oOo0000O.C9653o00000oO) r1.getKey(), (java.lang.Throwable) r6));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x003d, code lost:
        r1 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x003e, code lost:
        log.log(java.util.logging.Level.SEVERE, "Failed to execute PingCallback", r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0048, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void eyd3OXAZgV(io.grpc.StatusException r6) {
        /*
            r5 = this;
            monitor-enter(r5)
            boolean r0 = r5.completed     // Catch:{ all -> 0x0007 }
            if (r0 == 0) goto L_0x0009
            monitor-exit(r5)     // Catch:{ all -> 0x0007 }
            return
        L_0x0007:
            r6 = move-exception
            goto L_0x0049
        L_0x0009:
            r0 = 1
            r5.completed = r0     // Catch:{ all -> 0x0007 }
            r5.failureCause = r6     // Catch:{ all -> 0x0007 }
            java.util.Map<oOOO0O0O.oOo0000O.o00000oO, java.util.concurrent.Executor> r0 = r5.callbacks     // Catch:{ all -> 0x0007 }
            r1 = 0
            r5.callbacks = r1     // Catch:{ all -> 0x0007 }
            monitor-exit(r5)     // Catch:{ all -> 0x0007 }
            java.util.Set r0 = r0.entrySet()
            java.util.Iterator r0 = r0.iterator()
        L_0x001c:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L_0x0048
            java.lang.Object r1 = r0.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r2 = r1.getKey()
            oOOO0O0O.oOo0000O.o00000oO r2 = (oOOO0O0O.oOo0000O.C9653o00000oO) r2
            java.lang.Object r1 = r1.getValue()
            java.util.concurrent.Executor r1 = (java.util.concurrent.Executor) r1
            oOOO0O0O.oOo0000O.o0ooOOo r3 = new oOOO0O0O.oOo0000O.o0ooOOo
            r3.<init>((oOOO0O0O.oOo0000O.C9653o00000oO) r2, (java.lang.Throwable) r6)
            r1.execute(r3)     // Catch:{ all -> 0x003d }
            goto L_0x001c
        L_0x003d:
            r1 = move-exception
            java.util.logging.Logger r2 = log
            java.util.logging.Level r3 = java.util.logging.Level.SEVERE
            java.lang.String r4 = "Failed to execute PingCallback"
            r2.log(r3, r4, r1)
            goto L_0x001c
        L_0x0048:
            return
        L_0x0049:
            monitor-exit(r5)     // Catch:{ all -> 0x0007 }
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oOo0000O.C9731o0ooOoO.eyd3OXAZgV(io.grpc.StatusException):void");
    }
}
