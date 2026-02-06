package oOOO0O0O.oO00OOoo;

import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import java.util.logging.Level;
import java.util.logging.Logger;

/* renamed from: oOOO0O0O.oO00OOoo.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C7334eyd3OXAZgV {
    public static final Logger HISPj7KHQ7 = Logger.getLogger(C7334eyd3OXAZgV.class.getName());
    private boolean executed;
    private C7332Wja3o2vx62 runnables;

    public static void eyd3OXAZgV(Runnable runnable, C7325OooO0OO oooO0OO) {
        try {
            oooO0OO.execute(runnable);
        } catch (RuntimeException e) {
            Level level = Level.SEVERE;
            HISPj7KHQ7.log(level, "RuntimeException while executing runnable " + runnable + " with executor " + oooO0OO, e);
        }
    }

    public final void HISPj7KHQ7(Runnable runnable, C7325OooO0OO oooO0OO) {
        C6887OooO0oo.OooOOO(oooO0OO, "Executor was null.");
        synchronized (this) {
            try {
                if (!this.executed) {
                    this.runnables = new C7332Wja3o2vx62(runnable, oooO0OO, this.runnables);
                } else {
                    eyd3OXAZgV(runnable, oooO0OO);
                }
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0012, code lost:
        if (r0 == null) goto L_0x001b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0014, code lost:
        r2 = r0.Wja3o2vx62;
        r0.Wja3o2vx62 = r1;
        r1 = r0;
        r0 = r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:12:0x001b, code lost:
        if (r1 == null) goto L_0x0029;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x001d, code lost:
        eyd3OXAZgV(r1.eyd3OXAZgV, (oOOO0O0O.oO00OOoo.C7325OooO0OO) r1.HISPj7KHQ7);
        r1 = r1.Wja3o2vx62;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0029, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void Wja3o2vx62() {
        /*
            r3 = this;
            monitor-enter(r3)
            boolean r0 = r3.executed     // Catch:{ all -> 0x0007 }
            if (r0 == 0) goto L_0x0009
            monitor-exit(r3)     // Catch:{ all -> 0x0007 }
            return
        L_0x0007:
            r0 = move-exception
            goto L_0x002a
        L_0x0009:
            r0 = 1
            r3.executed = r0     // Catch:{ all -> 0x0007 }
            oOOO0O0O.oO00OOoo.Wja3o2vx62 r0 = r3.runnables     // Catch:{ all -> 0x0007 }
            r1 = 0
            r3.runnables = r1     // Catch:{ all -> 0x0007 }
            monitor-exit(r3)     // Catch:{ all -> 0x0007 }
        L_0x0012:
            if (r0 == 0) goto L_0x001b
            oOOO0O0O.oO00OOoo.Wja3o2vx62 r2 = r0.Wja3o2vx62
            r0.Wja3o2vx62 = r1
            r1 = r0
            r0 = r2
            goto L_0x0012
        L_0x001b:
            if (r1 == 0) goto L_0x0029
            java.lang.Runnable r0 = r1.eyd3OXAZgV
            java.util.concurrent.Executor r2 = r1.HISPj7KHQ7
            oOOO0O0O.oO00OOoo.OooO0OO r2 = (oOOO0O0O.oO00OOoo.C7325OooO0OO) r2
            eyd3OXAZgV(r0, r2)
            oOOO0O0O.oO00OOoo.Wja3o2vx62 r1 = r1.Wja3o2vx62
            goto L_0x001b
        L_0x0029:
            return
        L_0x002a:
            monitor-exit(r3)     // Catch:{ all -> 0x0007 }
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oO00OOoo.C7334eyd3OXAZgV.Wja3o2vx62():void");
    }
}
