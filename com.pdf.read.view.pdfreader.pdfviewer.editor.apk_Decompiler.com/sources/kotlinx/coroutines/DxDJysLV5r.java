package kotlinx.coroutines;

import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import oOOO0O0O.oO0oOoO0.C8376Oooo;
import oOOO0O0O.oO0oOoO0.C8378Oooo000;
import oOOO0O0O.oO0oOoO0.C8383Oooo0o;
import oOOO0O0O.oO0oOoO0.C8384Oooo0o0;
import oOOO0O0O.oO0oOoO0.C8413o00o0O;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import org.jetbrains.annotations.Nullable;

public final class DxDJysLV5r extends R7N8DF4OVS implements Runnable {
    private static final int ACTIVE = 1;
    private static final long DEFAULT_KEEP_ALIVE_MS = 1000;
    private static final int FRESH = 0;
    private static final long KEEP_ALIVE_NANOS;
    private static final int SHUTDOWN = 4;
    private static final int SHUTDOWN_ACK = 3;
    private static final int SHUTDOWN_REQ = 2;
    @Nullable
    private static volatile Thread _thread;
    private static volatile int debugStatus;
    public static final DxDJysLV5r o0000OOO;

    /* JADX WARNING: type inference failed for: r0v0, types: [kotlinx.coroutines.R7N8DF4OVS, kotlinx.coroutines.DxDJysLV5r, oOOO0O0O.oO0oOoO0.Oooo0O0] */
    static {
        Long l;
        ? r7n8df4ovs = new R7N8DF4OVS();
        o0000OOO = r7n8df4ovs;
        r7n8df4ovs.OoooO00(false);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        try {
            l = Long.getLong("kotlinx.coroutines.DefaultExecutor.keepAlive", 1000);
        } catch (SecurityException unused) {
            l = 1000L;
        }
        KEEP_ALIVE_NANOS = timeUnit.toNanos(l.longValue());
    }

    public final C8378Oooo000 DxDJysLV5r(long j, Runnable runnable, C9869SJowARcXwM sJowARcXwM) {
        long eyd3OXAZgV = C8376Oooo.eyd3OXAZgV(j);
        if (eyd3OXAZgV >= 4611686018427387903L) {
            return C8413o00o0O.o0000OO0;
        }
        long nanoTime = System.nanoTime();
        C8384Oooo0o0 oooo0o0 = new C8384Oooo0o0(runnable, eyd3OXAZgV + nanoTime);
        o0000OO(nanoTime, oooo0o0);
        return oooo0o0;
    }

    public final Thread o000000() {
        Thread thread = _thread;
        if (thread == null) {
            synchronized (this) {
                thread = _thread;
                if (thread == null) {
                    thread = new Thread(this, "kotlinx.coroutines.DefaultExecutor");
                    _thread = thread;
                    thread.setContextClassLoader(DxDJysLV5r.class.getClassLoader());
                    thread.setDaemon(true);
                    thread.start();
                }
            }
        }
        return thread;
    }

    public final void o0000O0(Runnable runnable) {
        if (debugStatus != 4) {
            super.o0000O0(runnable);
            return;
        }
        throw new RejectedExecutionException("DefaultExecutor was shut down. This error indicates that Dispatchers.shutdown() was invoked prior to completion of exiting coroutines, leaving coroutines in incomplete state. Please refer to Dispatchers.shutdown documentation for more details");
    }

    public final synchronized void o0000OOO() {
        int i = debugStatus;
        if (i == 2 || i == 3) {
            debugStatus = 3;
            o0000OO0();
            notifyAll();
        }
    }

    public final void o0000oO(long j, C8383Oooo0o oooo0o) {
        throw new RejectedExecutionException("DefaultExecutor was shut down. This error indicates that Dispatchers.shutdown() was invoked prior to completion of exiting coroutines, leaving coroutines in incomplete state. Please refer to Dispatchers.shutdown documentation for more details");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0015, code lost:
        r6 = Long.MAX_VALUE;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x001b, code lost:
        java.lang.Thread.interrupted();
        r8 = o0OOO0o();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0026, code lost:
        if (r8 != Long.MAX_VALUE) goto L_0x0050;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0028, code lost:
        r12 = java.lang.System.nanoTime();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x002e, code lost:
        if (r6 != Long.MAX_VALUE) goto L_0x0036;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0032, code lost:
        r6 = KEEP_ALIVE_NANOS + r12;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0036, code lost:
        r12 = r6 - r12;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x003a, code lost:
        if (r12 > 0) goto L_0x004b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x003c, code lost:
        _thread = null;
        o0000OOO();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0045, code lost:
        if (o0000O() != false) goto L_?;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x0047, code lost:
        o000000();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:?, code lost:
        r8 = oOOO0O0O.o0ooO00o.C6676OooO0o.Oooo0oO(r8, r12);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x0050, code lost:
        r6 = Long.MAX_VALUE;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x0053, code lost:
        if (r8 <= 0) goto L_0x001b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x0055, code lost:
        r1 = debugStatus;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x0057, code lost:
        if (r1 == 2) goto L_0x0060;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x0059, code lost:
        if (r1 != 3) goto L_0x005c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:34:0x005c, code lost:
        java.util.concurrent.locks.LockSupport.parkNanos(r14, r8);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:35:0x0060, code lost:
        _thread = null;
        o0000OOO();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:0x0069, code lost:
        if (o0000O() != false) goto L_?;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:37:0x006b, code lost:
        o000000();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:41:0x0072, code lost:
        _thread = null;
        o0000OOO();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:42:0x007b, code lost:
        if (o0000O() != false) goto L_?;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:43:0x007d, code lost:
        o000000();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:57:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:58:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:59:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:60:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:61:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:62:?, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void run() {
        /*
            r14 = this;
            oOOO0O0O.oO0oOoO0.o0Oo0oo.DxDJysLV5r(r14)
            r0 = 0
            monitor-enter(r14)     // Catch:{ all -> 0x0034 }
            int r1 = debugStatus     // Catch:{ all -> 0x006f }
            r2 = 2
            if (r1 == r2) goto L_0x0071
            r3 = 3
            if (r1 != r3) goto L_0x000e
            goto L_0x0071
        L_0x000e:
            r1 = 1
            debugStatus = r1     // Catch:{ all -> 0x006f }
            r14.notifyAll()     // Catch:{ all -> 0x006f }
            monitor-exit(r14)     // Catch:{ all -> 0x0034 }
            r4 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            r6 = r4
        L_0x001b:
            java.lang.Thread.interrupted()     // Catch:{ all -> 0x0034 }
            long r8 = r14.o0OOO0o()     // Catch:{ all -> 0x0034 }
            int r1 = (r8 > r4 ? 1 : (r8 == r4 ? 0 : -1))
            r10 = 0
            if (r1 != 0) goto L_0x0050
            long r12 = java.lang.System.nanoTime()     // Catch:{ all -> 0x0034 }
            int r1 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r1 != 0) goto L_0x0036
            long r6 = KEEP_ALIVE_NANOS     // Catch:{ all -> 0x0034 }
            long r6 = r6 + r12
            goto L_0x0036
        L_0x0034:
            r1 = move-exception
            goto L_0x0083
        L_0x0036:
            long r12 = r6 - r12
            int r1 = (r12 > r10 ? 1 : (r12 == r10 ? 0 : -1))
            if (r1 > 0) goto L_0x004b
            _thread = r0
            r14.o0000OOO()
            boolean r0 = r14.o0000O()
            if (r0 != 0) goto L_0x004a
            r14.o000000()
        L_0x004a:
            return
        L_0x004b:
            long r8 = oOOO0O0O.o0ooO00o.C6676OooO0o.Oooo0oO(r8, r12)     // Catch:{ all -> 0x0034 }
            goto L_0x0051
        L_0x0050:
            r6 = r4
        L_0x0051:
            int r1 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r1 <= 0) goto L_0x001b
            int r1 = debugStatus     // Catch:{ all -> 0x0034 }
            if (r1 == r2) goto L_0x0060
            if (r1 != r3) goto L_0x005c
            goto L_0x0060
        L_0x005c:
            java.util.concurrent.locks.LockSupport.parkNanos(r14, r8)     // Catch:{ all -> 0x0034 }
            goto L_0x001b
        L_0x0060:
            _thread = r0
            r14.o0000OOO()
            boolean r0 = r14.o0000O()
            if (r0 != 0) goto L_0x006e
            r14.o000000()
        L_0x006e:
            return
        L_0x006f:
            r1 = move-exception
            goto L_0x0081
        L_0x0071:
            monitor-exit(r14)     // Catch:{ all -> 0x0034 }
            _thread = r0
            r14.o0000OOO()
            boolean r0 = r14.o0000O()
            if (r0 != 0) goto L_0x0080
            r14.o000000()
        L_0x0080:
            return
        L_0x0081:
            monitor-exit(r14)     // Catch:{ all -> 0x0034 }
            throw r1     // Catch:{ all -> 0x0034 }
        L_0x0083:
            _thread = r0
            r14.o0000OOO()
            boolean r0 = r14.o0000O()
            if (r0 != 0) goto L_0x0091
            r14.o000000()
        L_0x0091:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.DxDJysLV5r.run():void");
    }

    public final void shutdown() {
        debugStatus = 4;
        super.shutdown();
    }
}
